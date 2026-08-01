package nokunami.floral_warfare.common.entity.actions.attack;

//public class ChompAction<T extends AbstractPlant & IChomper> extends AbstractAction<T> {

//    public ChompAction(T actingMob, String id) { this(actingMob, actionProperties(id, 30, 10, 15)); }
//    public ChompAction(T actingMob, String id) {
//        super(actingMob, id);
//        setProperties(actionProperties(30, 10, 15)
//                .setGoalPredicate(DefaultActionPredicates.chomper));
//    }

//    @Override
//    public void onAnimationStart(ActionInstance instance) {
//        mob().setChompState(1);
//        mob().broadcastAnimEvent(1, false);
//    }
//
//    @Override
//    public ActionInstance onPerformAction(ActionInstance instance) {
//        var damage = mob().getAttackDamage();
//        var living = mob().getTarget();
//        var eat = false;
//        var chewTime = 200;
//        var expdChewTime = 60;
//        if (living != null) {
//            if (MobUtil.isChompable(mob(), living, 1.6, 1.35)) {
//                eat = true;
//                mob().heal(living.getMaxHealth() / 2);
//                MobUtil.customHurt(living, mob().damageSources().mobAttack(mob()), (float) damage);
//                if (!(living instanceof Player)) {
//                    living.die(level().damageSources().mobAttack(mob()));
//                    living.level().broadcastEntityEvent(living, (byte) 60);
//                    living.discard();
//                } else {
//                    living.die(level().damageSources().mobAttack(mob()));
//                    living.setHealth(0);
//                }
//                mob().setDefaultChewingTime(chewTime - (expdChewTime * ((float) mob().getExp() / mob().getMaxLevel())));
//                mob().setChewingTime(mob().getDefaultChewingTime());
//            } else {
//                MobUtil.customHurt(living, mob().damageSources().mobAttack(mob()), (float) damage);
//            }
//            mob().gainExp(eat ? mob().getRandom().nextIntBetweenInclusive(1, 4) : mob().getRandom().nextIntBetweenInclusive(0, 2));
//        }
//        mob().playAttackSound();
//        if (mob().getChewingTime() > 0) mob().setChompState(2);
//        return super.onPerformAction(instance);
//    }
//}