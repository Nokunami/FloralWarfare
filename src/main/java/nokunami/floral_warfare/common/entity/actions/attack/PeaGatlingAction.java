package nokunami.floral_warfare.common.entity.actions.attack;

//public class PeaGatlingAction<T extends GatlingPea> extends AbstractAction<T> {
//    int type;
//
//    public PeaGatlingAction(T actionPlant, String id) { this(actionPlant, 0, id); }
//    public PeaGatlingAction(T actionPlant, int i, String id) {
//        super(actionPlant, id);
//        int v = mob().isGatlingMode() ? (int) Math.max(mob().getHealth() / mob().getMaxHealth() * 4, 1) : 5;
//        setProperties(actionProperties(27, v, 8)
//                .setGoalPredicate(DefaultActionPredicates.attackingPlant)
//                .repeat(mob().isGatlingMode() ? 39 : 3)
//                .setTicking(!mob().isGatlingMode() || mob().getTarget() != null)
//                );
//        type = i;
//    }
//
//    @Override public void onAnimationStart(ActionInstance instance) {
//        mob().broadcastSyncedAction(plant -> plant.blink(5));
//        mob().broadcastAnimEvent(1, false);
//    }
//
//    @Override
//    public ActionInstance onPerformAction(ActionInstance instance) {
//        PeaProjectile.defaultPea(mob(), mob().level(), mob().getAttackDamage(), type);
//        if (mob().getRandom().nextIntBetweenInclusive(0, 3) == 2) mob().addGatling(1);
//        if (mob().getGatling() >= 10 && instance.getRepeat() == 0 && !mob().isGatlingMode()) mob().setGatlingMode(true);
//        if (mob().isGatlingMode() && instance.getRepeat() == 0)
//            mob().setGatlingMode(false);
//        mob().playAttackSound();
//        return super.onPerformAction(instance);
//    }
//
//    @Override
//    public boolean shouldTick(ActionInstanceManager cooldownManager, ActionInstance instance) {
//        return super.shouldTick(cooldownManager, instance) || cooldownManager.isOnCooldown(this) && !mob().isGatlingMode();
//    }
//}