package nokunami.floral_warfare.common.registries;

import net.minecraft.world.level.GameRules;

public class FWGameRules {
    public static final GameRules.Key<GameRules.BooleanValue> RULE_DISABLE_GARDEN_INVASIONS = GameRules.register("disable_garden_invasions", GameRules.Category.MOBS, GameRules.BooleanValue.create(false));
}
