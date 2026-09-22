package nokunami.floral_warfare.common.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaidData;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public class ZSignalEffect extends MobEffect {

    public ZSignalEffect() {
        super(MobEffectCategory.HARMFUL, 9154528);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(@NotNull LivingEntity entity, int amp) {
        if (entity instanceof ServerPlayer serverplayer && !entity.isSpectator()) {
            ServerLevel serverlevel = serverplayer.serverLevel();
            if (serverlevel.getDifficulty() == Difficulty.PEACEFUL) {
                return;
            }

//            if ((((FWServerLevelAccessor) serverlevel).FW$isGarden(entity.blockPosition()))) {
//                ((FWServerLevelAccessor) serverlevel).FW$getGardenRaids().createOrExtendRaid(serverplayer);
//            }
//            var raid = GRUtil(serverlevel);
            var raid = FWRaidData.fwRaidInstance(serverlevel);
            if (raid.isGarden(entity.blockPosition())) {
//                raid.get().createOrExtendRaid(serverplayer);
                raid.createOrExtendRaid(serverplayer);
            }
        }
    }
}
