package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

//public class PlantSupportActionGoal<T extends AbstractPlant & ISupportPlant> extends AbstractActionGoal<T> {
//    public LivingEntity target;
//
//    public PlantSupportActionGoal(T actionPlant) { super(actionPlant); }
//
////    @Override
////    public void tick() {
////        super.tick();
////        target = entity.getSupportTarget();
////        if (target != null) {
////            setLookAtEntity(target);
////        }
////    }
//
////    @Override public boolean requiresUpdateEveryTick() { return entity.getSupportTarget() != null; }
//
////    @Override
////    protected void performAction() {
////        super.performAction();
////    }
//
////    @Override public boolean shouldTickAction() { return isActionPerformed || super.shouldTickAction(); }
//
////    public void setLookAtEntity(LivingEntity entity) { this.entity.getLookControl().setLookAt(entity); }
////    public Level level() { return entity.level(); }
//}