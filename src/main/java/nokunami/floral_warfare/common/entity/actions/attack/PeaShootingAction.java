package nokunami.floral_warfare.common.entity.actions.attack;

//public class PeaShootingAction<T extends AbstractPlant> extends AbstractAction<T> {
//    int type;
//
//    public PeaShootingAction(T actionPlant, String id) { this(actionPlant, 0, id); }
//    public PeaShootingAction(T actionPlant, int i, String id) {
//        super(actionPlant, id);
//        setProperties(actionProperties(27, 5, 8)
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
//        PeaProjectile.defaultPea(mob(), mob().level(), mob().getAttackDamage(), type);
//        mob().playAttackSound();
//        return super.onPerformAction(instance);
//    }
//}
