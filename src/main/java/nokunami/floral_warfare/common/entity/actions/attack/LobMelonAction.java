package nokunami.floral_warfare.common.entity.actions.attack;

//public class LobMelonAction<T extends AbstractPlant> extends AbstractAction<T> {
//    int type;
//
//    public LobMelonAction(T actionPlant, String id) { this(actionPlant, 0, id); }
//    public LobMelonAction(T actionPlant, int i, String id) {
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
//        MelonProjectile melon = MelonProjectile.instance(mob(), mob().level());
//        var target = mob().getTarget();
//        double distance = target != null ? mob().distanceTo(target) : 10;
//        double damage = mob().getAttackDamage();
//
//        melon.setWeight(0.05);
//        melon.shouldSplash(true);
//        melon.setSplashDamage(damage / 4);
//        melon.shouldDespawnWhenDistant(true, mob().getFollowRange() * 2);
//        melon.lobProjectile(mob(), 1, type, damage, distance);
//        mob().level().addFreshEntity(melon);
//        mob().playAttackSound();
//        return super.onPerformAction(instance);
//    }
//}
