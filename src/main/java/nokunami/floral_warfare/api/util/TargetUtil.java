package nokunami.floral_warfare.api.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.common.IPlantLike;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import static nokunami.floral_warfare.api.util.MobUtil.isEntityHurt;
import static nokunami.floral_warfare.api.util.MobUtil.isRequestingSun;

public class TargetUtil {

    public static boolean isSeenAsEnemyByPlant(Entity plant, Entity target) {
        boolean isTarget = MobUtil.isTarget(plant, target);
        boolean isTargeted = MobUtil.isTarget(target, plant);

        if (plant == null) return target instanceof Enemy;
        if (isAlliedAttacked(plant, target)) return true;
        if (MobUtil.hypnotized(target) || MobUtil.allied(plant, target) || MobUtil.isTamed(target)) return false;
        return (isTarget || isTargeted || target instanceof Enemy);
    }

    public static boolean isAlliedAttacked(Entity plant, Entity target) {
        return target instanceof Mob mob && mob.getTarget() != null && plant.isAlliedTo(mob.getTarget());
    }

    public static <T extends LivingEntity & IPlantLike & ISunProducer> boolean isValidSunTarget(T plant, LivingEntity target) {
        boolean player = target instanceof Player;
        boolean injuredPlant = target instanceof AbstractPlant ap && isEntityHurt(target) && ap.isPlantAlive();
        boolean solarPlant = target instanceof ISolarPower && isRequestingSun(target);

        boolean isProducing = plant.isProducingSun();
        boolean pause = plant.pauseSunProduction();

        if (target.isSpectator() || plant.isSleeping()) return false;
        return isProducing ? player || injuredPlant || solarPlant : injuredPlant || solarPlant;
    }

    public static <T extends LivingEntity & IPlantLike & ISunProducer> boolean isValidSwitchSunTarget(T plant, LivingEntity oldTarget, LivingEntity newTarget) {
        boolean oldPlayer = oldTarget instanceof Player;
        boolean newPlayer = newTarget instanceof Player;

        boolean isProducing = plant.isProducingSun();

        if (oldTarget == null || oldTarget.isSpectator() || plant.isSleeping()) return true;
        if (isProducing) return !oldPlayer && newPlayer;
        if (oldTarget instanceof AbstractPlant oldPlant) {
//            if (oldPlant instanceof ISolarPower sp) return !sp.requestForSun();
//            else return !isEntityHurt(oldPlant) && !oldPlant.isPlantAlive();
            if (!(oldPlant instanceof ISolarPower sp)) return !isEntityHurt(oldPlant) && !oldPlant.isPlantAlive();
            else return !sp.requestForSun();
        }
        return false;
    }
}
