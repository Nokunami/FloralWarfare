package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.List;

public class RangeAttackActionGoal<T extends AbstractPlant> extends AbstractActionGoal<T> {
    public boolean postAttackRandomDelay;
    public double verticalOffset;
    public boolean aimAtLocInstead;
    public double minRange;
    public double maxRange;

    public LivingEntity target;

    public RangeAttackActionGoal(T plant) { this(plant, Info.info(plant.getFollowRange())); }
    public RangeAttackActionGoal(T plant, Info info) {
        super(plant);
        postAttackRandomDelay = info.postAttackRandomDelay;
        verticalOffset = info.verticalOffset;
        aimAtLocInstead = info.aimAtLocInstead;
        minRange = info.minRange;
        maxRange = info.maxRange;
        setAggressive(true);
//        setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public void tick() {
        super.tick();
        target = entity.getTarget();
        if (target != null) {
            setLookAtEntity(target);
        } else {
            findTarget();
        }
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

//    @Override
//    protected void performAction() {
//        entity.setAmmoAmount(getAmmoAmount() - 1);
//        super.performAction();
//    }

//    @Override
//    protected void postAction() {
//        super.postAction();
//        if (entity.getActTick() <= 0 && getAmmoAmount() > 0) {
//            isAnimStarted = false;
//            isActionPerformed = false;
//            entity.setActTick((float) entity.getStartAnimDelay());
//            if (entity.repeatActionAnim()) entity.broadcastAnimEvent(1, false);
//        }
//    }

//    @Override public boolean shouldTickAction() { return (target != null && target.distanceTo(entity) < minRange) || isActionPerformed; }
//    @Override public boolean shouldTickAction() { return (target != null && target.distanceTo(entity) < minRange) || isActionPerformed; }
//    @Override public boolean shouldTickAction() { return super.shouldTickAction(); }

    @Override public boolean defaultTickAction() { return (target != null && target.distanceTo(entity) < minRange) || isActionPerformed; }

//    @Override public boolean timeToResetCycle() { return super.timeToResetCycle() && entity.getAmmoAmount() <= 0; }
//    @Override public boolean timeToResetCycle() { return plant.getAmmoAmount() <= 0 ? super.timeToResetCycle() : ; }

//    public int getAmmoAmount() { return entity.getAmmoAmount(); }

    public void setLookAtEntity(LivingEntity entity) {
        double y = aimAtLocInstead ? entity.getY() : entity.onGround() ? entity.getEyeY() : (entity.getBoundingBox().minY + entity.getBoundingBox().maxY) / 2;
        this.entity.getLookControl().setLookAt(entity.getX(), y, entity.getZ(), 180, (float) verticalOffset);
    }

    protected void findTarget() {
        List<Mob> list = entity.level().getEntitiesOfClass(Mob.class, entity.getBoundingBox().deflate(entity.getFollowRange() * 0.25), c -> c.getTarget() == entity);
        list.stream().findFirst().ifPresent(mob -> entity.setTarget(mob));
    }

    public static class Info {
        public boolean postAttackRandomDelay = false;
        public double verticalOffset = 180;
        public boolean aimAtLocInstead = false;
        public double minRange;
        public double maxRange;

        public static Info info(double maximum) {
            return new Info().range(maximum);
        }
        public static Info info(double minimum, double maximum) {
            return new Info().range(minimum, maximum);
        }

        public boolean postAttackRandomDelay() { return postAttackRandomDelay; }
        public double verticalOffset() { return verticalOffset; }
        public boolean aimAtLocInstead() { return aimAtLocInstead; }
        public double minRange() { return minRange; }
        public double maxRange() { return maxRange; }

        public Info postAttackRandomDelay(boolean b) { postAttackRandomDelay = b; return this; }
        public Info verticalOffset(double offset) { verticalOffset = offset; return this; }
        public Info aimAtLocInstead(boolean b) { aimAtLocInstead = b; return this; }
        public Info range(double maximum) { return range(maximum, maximum); }
        public Info range(double minimum, double maximum) { minRange = minimum; maxRange = maximum; return this; }
    }
}