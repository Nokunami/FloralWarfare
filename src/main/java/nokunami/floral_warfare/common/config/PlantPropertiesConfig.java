package nokunami.floral_warfare.common.config;

import me.fzzyhmstrs.fzzy_config.util.Walkable;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;

public class PlantPropertiesConfig implements Walkable {
    @ValidatedInt.Restrict(min = 0)
    public int sunCost;
    @ValidatedInt.Restrict(min = 0)
    public int packetCooldown;
    @ValidatedInt.Restrict(min = 0)
    public int maxLevel;
    public boolean canMove;
    public boolean canSprint;

    public PlantPropertiesConfig() { }

    public PlantPropertiesConfig(int sunCost, int packetCooldown, boolean canMove) {
        this(sunCost, packetCooldown, 0, canMove, canMove);
    }
    public PlantPropertiesConfig(int sunCost, int packetCooldown, int maxLevel, boolean canMove) {
        this(sunCost, packetCooldown, maxLevel, canMove, canMove);
    }
    public PlantPropertiesConfig(int sunCost, int packetCooldown, boolean canMove, boolean canSprint) {
        this(sunCost, packetCooldown, 0, canMove, canSprint);
    }
    public PlantPropertiesConfig(int sunCost, int packetCooldown, int maxLevel, boolean canMove, boolean canSprint) {
        this.sunCost = sunCost;
        this.packetCooldown = packetCooldown;
        this.maxLevel = maxLevel;
        this.canMove = canMove;
        this.canSprint = canSprint;
    }

    public int sunCost() { return sunCost; }
    public int packetCooldown() { return packetCooldown; }
    public int maxLevel() { return maxLevel; }
    public boolean canMove() { return canMove; }
    public boolean canSprint() { return canSprint; }
}