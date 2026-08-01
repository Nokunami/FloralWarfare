package nokunami.floral_warfare.common.entity.actions.attack;

//public class LobKernelAction<T extends AbstractPlant> extends AbstractAction<T> {
//    int type;
//
//    public LobKernelAction(T actionPlant, String id) { this(actionPlant, 0, id); }
//    public LobKernelAction(T actionPlant, int i, String id) {
//        super(actionPlant, id);
//        setProperties(actionProperties(40, 7, 30)
//                .setGoalPredicate(DefaultActionPredicates.attackingPlant));
//        type = i;
//    }
//
//    @Override public void onAnimationStart(ActionInstance instance) {
//        mob().broadcastSyncedAction(plant -> plant.blink(5));
//        mob().broadcastAnimEvent(1, false);
//        boolean butterChance = mob().getRandom().nextIntBetweenInclusive(1, 5) == 5;
//        if (mob() instanceof KernelPult pult) {
//            if (butterChance) pult.setButterAmount(1);
//            else pult.setButterAmount(0);
//        }
//    }
//
//    @Override
//    public ActionInstance onPerformAction(ActionInstance instance) {
//        KernelProjectile kernel = KernelProjectile.instance(mob(), level());
//        var target = mob().getTarget();
//        double distance = target != null ? mob().distanceTo(target) : 10;
//        double damage = mob().getAttackDamage();
//
//        kernel.setWeight(0.05);
//        if (mob() instanceof KernelPult pult) kernel.setButterAmount(pult.getButterAmount());
//        kernel.shouldDespawnWhenDistant(true, mob().getFollowRange() * 2);
//        kernel.lobProjectile(mob(), 1, mob() instanceof KernelPult pult ? pult.getButterAmount() : 0, damage, distance);
//        level().addFreshEntity(kernel);
//        if (mob() instanceof KernelPult pult) pult.setButterAmount(0);
//
//        mob().playAttackSound();
//        return super.onPerformAction(instance);
//    }
//}
