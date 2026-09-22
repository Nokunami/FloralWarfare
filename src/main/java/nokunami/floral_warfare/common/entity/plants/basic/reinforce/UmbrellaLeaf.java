package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.List;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class UmbrellaLeaf extends BasePlant {

    public UmbrellaLeaf(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
//                .packet(PlantSunCost.umbrella, PacketCooldown.umbrella)
                .setWithConfig(plantInfoConfig().umbrellaLeaf)
                ;
    }

    @Override
    public void tick() {
        List<Entity> list = level().getEntitiesOfClass(Entity.class, new AABB(blockPosition()).inflate(5));
        if (!list.isEmpty() && getActTick() <= 0) {
            for (Entity entity : list) {
                if (entity instanceof Projectile projectile) {
                    projectile.setDeltaMovement(projectile.getDeltaMovement().scale(-1));
                    setActTick(10);
                }
            }
        }
        super.tick();
    }
}