package nokunami.floral_warfare.config.common;

import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import me.fzzyhmstrs.fzzy_config.util.Translatable;
import me.fzzyhmstrs.fzzy_config.validation.ValidatedField;
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedBoolean;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;
import net.minecraft.network.chat.Component;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class PlantInfoWalkable extends ConfigSection {
    @Translatable.Desc("Test")
    @ValidatedInt.Restrict(min = 0)
    public ValidatedInt sunCost = new ValidatedInt();
    @ValidatedInt.Restrict(min = 0)
    public ValidatedInt packetCooldown = new ValidatedInt();
    @ValidatedInt.Restrict(min = 0)
    public ValidatedInt maxLevel = new ValidatedInt();
    public ValidatedBoolean canMove = new ValidatedBoolean();
    public ValidatedBoolean canSprint = new ValidatedBoolean();
    @ValidatedInt.Restrict(min = 0)
    public ValidatedInt frostWalker = new ValidatedInt();

    protected static PlantInfoWalkable plantInfo(int cost, int cooldown) {
        return plantInfo(cost, cooldown, 0);
    }
    protected static PlantInfoWalkable plantInfo(int cost, int cooldown, int level) {
        return new PlantInfoWalkable(cost, cooldown, level);
    }

    public PlantInfoWalkable() { }

    public PlantInfoWalkable(int cost, int cooldown) {
        this(cost, cooldown, 0, false, false, 0);
    }
    public PlantInfoWalkable(int cost, int cooldown, int level) {
        this(cost, cooldown, level, false, false, 0);
    }
    public PlantInfoWalkable(int cost, int cooldown, int level, int frostWalker) {
        this(cost, cooldown, level, false, false, frostWalker);
    }
    public PlantInfoWalkable(int cost, int cooldown, int level, boolean move) {
        this(cost, cooldown, level, move, move, 0);
    }
    public PlantInfoWalkable(int cost, int cooldown, int level, boolean move, int frostWalker) {
        this(cost, cooldown, level, move, move, frostWalker);
    }
    public PlantInfoWalkable(int cost, int cooldown, int level, boolean move, boolean sprint) {
        this(cost, cooldown, level, move, sprint, 0);
    }
    public PlantInfoWalkable(int cost, int cooldown, int level, boolean move, boolean sprint, int frostWalkerLevel) {
//        sunCost = new ValidatedInt(cost);
//        packetCooldown = new ValidatedInt(cooldown);
//        maxLevel = new ValidatedInt(level);
//        canMove = new ValidatedBoolean(move);
//        canSprint = new ValidatedBoolean(sprint);
//        frostWalker = new ValidatedInt(frostWalkerLevel);

        sunCost = ValidatedField
                .translationProvider(new ValidatedInt(cost, Integer.MAX_VALUE, 0),
                        (value, translationKey) -> Component.translatableWithFallback("config." + FWID + "plant_info.sun_cost", "Min: 0"));
        packetCooldown = new ValidatedInt(cooldown);
        maxLevel = new ValidatedInt(level);
        canMove = new ValidatedBoolean(move);
        canSprint = new ValidatedBoolean(sprint);
        frostWalker = new ValidatedInt(frostWalkerLevel);
    }

//    public PlantInfoWalkable movement(boolean moveAndSprint) {
//        return movement(moveAndSprint, moveAndSprint);
//    }
//    public PlantInfoWalkable movement(boolean move, boolean sprint) {
//        canMove = new ValidatedBoolean(move); canSprint = new ValidatedBoolean(sprint); return this;
//    }
//    public PlantInfoWalkable frostWalker(int level) {
//        frostWalker = new ValidatedInt(level); return this;
//    }
}