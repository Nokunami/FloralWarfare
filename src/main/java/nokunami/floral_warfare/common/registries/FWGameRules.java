package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;

public class FWGameRules {
    public static GameRules.Key<GameRules.BooleanValue> RULE_DISABLE_GARDEN_RAIDS;
    public static GameRules.Key<GameRules.BooleanValue> RULE_SEED_PACKET_COOLDOWN;

    public static void init() {
        FWGameRules.RULE_DISABLE_GARDEN_RAIDS = GameRules.register("disableGardenRaids", GameRules.Category.MOBS, GameRules.BooleanValue.create(false));
        FWGameRules.RULE_SEED_PACKET_COOLDOWN = GameRules.register("disableSeedPacktCooldown", GameRules.Category.MISC, GameRules.BooleanValue.create(false));
    }

    public static boolean disableGardenRaids(Level level) {
        return !level.isClientSide && level.getGameRules().getBoolean(FWGameRules.RULE_DISABLE_GARDEN_RAIDS);
    }

    public static boolean disableSeedPacketCooldown(Level level) {
        return !level.isClientSide && level.getGameRules().getBoolean(FWGameRules.RULE_SEED_PACKET_COOLDOWN);
    }
}
