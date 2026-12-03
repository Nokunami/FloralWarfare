package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.ICaravanMovement;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.EnumSet;
import java.util.List;

public class FollowCaravanGoal<T extends Mob & ICaravanMovement> extends Goal {
    public final T plant;
    private double speedModifier;
    private final int caravanLimit;
    private int distCheckCounter;
    
    public FollowCaravanGoal(T mob, double speed, int limit) {
        plant = mob;
        speedModifier = speed;
        caravanLimit = limit;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (!plant.isLeashed() && !plant.inCaravan()) {
//            List<EntityInteractIds> list = plant.level().getEntities(plant, plant.getBoundingBox().inflate(9.0D, 4.0D, 9.0D), (entity) -> {
//                EntityType<?> entitytype = entity.getType();
//                return entitytype == EntityType.LLAMA || entitytype == EntityType.TRADER_LLAMA;
//            });
            List<Entity> list = plant.level().getEntities(plant, plant.getBoundingBox().inflate(9.0D, 4.0D, 9.0D), e -> e instanceof AbstractPlant);
            T llama = null;
            double d0 = Double.MAX_VALUE;

            for(Entity entity : list) {
                T llama1 = (T) entity;
                if (llama1.inCaravan() && !llama1.hasCaravanTail()) {
                    double d1 = plant.distanceToSqr(llama1);
                    if (!(d1 > d0)) {
                        d0 = d1;
                        llama = llama1;
                    }
                }
            }

            if (llama == null) {
                for(Entity entity1 : list) {
                    T llama2 = (T) entity1;
                    if (llama2.isLeashed() && !llama2.hasCaravanTail()) {
                        double d2 = plant.distanceToSqr(llama2);
                        if (!(d2 > d0)) {
                            d0 = d2;
                            llama = llama2;
                        }
                    }
                }
            }

            if (llama == null) {
                return false;
            } else if (d0 < 4.0D) {
                return false;
            } /*else if (!llama.isLeashed() && !this.firstIsLeashed(llama, 1)) {
                return false;
            } */else {
                plant.joinCaravan(llama);
                return true;
            }
        } else {
            return false;
        }
    }

    @Override
    public boolean canContinueToUse() {
        if (plant.inCaravan() && plant.getCaravanHead() != null && plant.getCaravanHead().isAlive() /*&& this.firstIsLeashed(plant, 0)*/) {
            double d0 = plant.distanceToSqr(plant.getCaravanHead());
            if (d0 > 676.0D) {
                if (this.speedModifier <= 3.0D) {
                    this.speedModifier *= 1.2D;
                    this.distCheckCounter = reducedTickDelay(40);
                    return true;
                }

                if (this.distCheckCounter == 0) {
                    return false;
                }
            }

            if (this.distCheckCounter > 0) {
                --this.distCheckCounter;
            }

            return true;
        } else {
            return false;
        }
    }

    public void stop() {
        plant.leaveCaravan();
        speedModifier = 2.1D;
    }

    public void tick() {
        if (plant.inCaravan()) {
            T llama = plant.getCaravanHead();
            if (llama != null) {
                double d0 = plant.distanceTo(llama);
                float f = 2.0F;
                Vec3 vec3 = (new Vec3(llama.getX() - plant.getX(), llama.getY() - plant.getY(), llama.getZ() - plant.getZ())).normalize().scale(Math.max(d0 - 2.0D, 0.0D));
                plant.getNavigation().moveTo(plant.getX() + vec3.x, plant.getY() + vec3.y, plant.getZ() + vec3.z, this.speedModifier);
            }
        }
    }
}