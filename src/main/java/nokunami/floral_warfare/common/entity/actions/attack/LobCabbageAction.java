package nokunami.floral_warfare.common.entity.actions.attack;

//public class LobCabbageAction<T extends AbstractPlant> extends AbstractAction<T> {
//    int type;
//
//    public LobCabbageAction(T actionPlant, String id) { this(actionPlant, 0, id); }
//    public LobCabbageAction(T actionPlant, int i, String id) {
//        super(actionPlant, id);
//        setProperties(actionProperties(40, 12, 25)
//                .setGoalPredicate(DefaultActionPredicates.attackingPlant));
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
//        CabbageProjectile cabbage = CabbageProjectile.instance(mob(), level());
//        var target = mob().getTarget();
//        double distance = target != null ? mob().distanceTo(target) : 10;
//        double damage = mob().getAttackDamage();
//
//        cabbage.setWeight(0.05);
//        cabbage.shouldDespawnWhenDistant(true, mob().getFollowRange() * 2);
//        cabbage.lobProjectile(mob(), 1, type, damage, distance);
//        level().addFreshEntity(cabbage);
//
//        mob().playAttackSound();
//        return super.onPerformAction(instance);
//    }
//}
