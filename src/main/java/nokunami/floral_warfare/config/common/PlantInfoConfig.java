package nokunami.floral_warfare.config.common;

import me.fzzyhmstrs.fzzy_config.config.Config;
import nokunami.floral_warfare.FloralWarfare;

import static nokunami.floral_warfare.common.PacketCooldown.*;

//@Translation(prefix = "config." + FWID)
//@Translatable.Name("Plant Info Config")
public class PlantInfoConfig extends Config {

    public PlantInfoConfig() { super(FloralWarfare.fwId("plant_properties")); }

    public PlantInfoWalkable peashooter = new PlantInfoWalkable(16, fastRecharge, 100, true);
    public PlantInfoWalkable sunflower = new PlantInfoWalkable(6, fastRecharge, 100, true);
    public PlantInfoWalkable cherryBomb = new PlantInfoWalkable(36, verySlowRecharge, 0, false);
    public PlantInfoWalkable wallNut = new PlantInfoWalkable(12, slowRecharge, 0, false);
    public PlantInfoWalkable potatoMine = new PlantInfoWalkable(4, slowRecharge, 0, false);
    public PlantInfoWalkable snowPea = new PlantInfoWalkable(20, fastRecharge, 100, true, 2);
    public PlantInfoWalkable chomper = new PlantInfoWalkable(20, fastRecharge, 100, true);
    public PlantInfoWalkable repeater = new PlantInfoWalkable(30, fastRecharge, 100, true);

    public PlantInfoWalkable puffShroom = new PlantInfoWalkable(0, fastRecharge, 100, true);
    public PlantInfoWalkable sunShroom = new PlantInfoWalkable(3, fastRecharge, 100, true);
    public PlantInfoWalkable fumeShroom = new PlantInfoWalkable(14, fastRecharge, 100, true);
    public PlantInfoWalkable graveBuster = new PlantInfoWalkable(8, slowRecharge, 100, false);
    public PlantInfoWalkable hypnoShroom = new PlantInfoWalkable(16, slowRecharge, 0, true);
    public PlantInfoWalkable scaredyShroom = new PlantInfoWalkable(10, fastRecharge, 0, true);
    public PlantInfoWalkable iceShroom = new PlantInfoWalkable(24, verySlowRecharge, 0, true);
    public PlantInfoWalkable doomShroom = new PlantInfoWalkable(50, verySlowRecharge, 0, true);

    public PlantInfoWalkable lilyPad = new PlantInfoWalkable(3, fastRecharge, 100, true, true);
    public PlantInfoWalkable squash = new PlantInfoWalkable(6, slowRecharge, 0, false);
    public PlantInfoWalkable threepeater = new PlantInfoWalkable(50, fastRecharge, 0, true);
    public PlantInfoWalkable tangleKelp = new PlantInfoWalkable(3, slowRecharge, 0, false);
    public PlantInfoWalkable jalapeno = new PlantInfoWalkable(28, verySlowRecharge, 0, false);
    public PlantInfoWalkable spikeweed = new PlantInfoWalkable(12, fastRecharge, 0, false);
    public PlantInfoWalkable torchwood = new PlantInfoWalkable(20, fastRecharge, 0, false);
    public PlantInfoWalkable tallNut = new PlantInfoWalkable(24, slowRecharge, 0, false);

    public PlantInfoWalkable seaShroom = new PlantInfoWalkable(0, slowRecharge, 0, true);
    public PlantInfoWalkable plantern = new PlantInfoWalkable(4, slowRecharge, 0, false);
    public PlantInfoWalkable cactus = new PlantInfoWalkable(18, fastRecharge, 0, true);
    public PlantInfoWalkable blover = new PlantInfoWalkable(12, fastRecharge, 0, false);
    public PlantInfoWalkable splitPea = new PlantInfoWalkable(20, fastRecharge, 0, true);
    public PlantInfoWalkable starfruit = new PlantInfoWalkable(36, fastRecharge, 0, false);
    public PlantInfoWalkable pumpkin = new PlantInfoWalkable(16, slowRecharge, 0, false);
    public PlantInfoWalkable magnetShroom = new PlantInfoWalkable(16, fastRecharge, 0, false);

    public PlantInfoWalkable cabbagePult = new PlantInfoWalkable(18, fastRecharge, 100, true);
    public PlantInfoWalkable flowerPot = new PlantInfoWalkable(2, fastRecharge, 0, false);
    public PlantInfoWalkable kernelPult = new PlantInfoWalkable(18, fastRecharge, 100, true);
    public PlantInfoWalkable coffeeBean = new PlantInfoWalkable(3, fastRecharge, 0, false);
    public PlantInfoWalkable garlic = new PlantInfoWalkable(2, fastRecharge, 0, false);
    public PlantInfoWalkable umbrellaLeaf = new PlantInfoWalkable(4, fastRecharge, 0, false);
    public PlantInfoWalkable marigold = new PlantInfoWalkable(2, slowRecharge, 100, true);
    public PlantInfoWalkable melonPult = new PlantInfoWalkable(48, fastRecharge, 100, true);

    public PlantInfoWalkable gatlingPea = new PlantInfoWalkable(58, verySlowRecharge, 0, true);
    public PlantInfoWalkable twinSunflower = new PlantInfoWalkable(18, verySlowRecharge, 0, true);
    public PlantInfoWalkable gloomShroom = new PlantInfoWalkable(30, verySlowRecharge, 0, true);
    public PlantInfoWalkable cattail = new PlantInfoWalkable(26, verySlowRecharge, 0, true);
    public PlantInfoWalkable winterMelon = new PlantInfoWalkable(28, veryFastRecharge, 0, true, 4);
    public PlantInfoWalkable goldMagnet = new PlantInfoWalkable(6, verySlowRecharge, 0, true);
    public PlantInfoWalkable spikerock = new PlantInfoWalkable(20, verySlowRecharge, 0, false);
    public PlantInfoWalkable cobCannon = new PlantInfoWalkable(80, verySlowRecharge, 0, true);

    public PlantInfoWalkable explodeONut = new PlantInfoWalkable(15, verySlowRecharge, 0, false);
    public PlantInfoWalkable firePea = new PlantInfoWalkable(34, fastRecharge, 0, true);
    public PlantInfoWalkable electroPea = new PlantInfoWalkable(36, fastRecharge, 0, true);

    public PlantInfoWalkable ghostPepper = new PlantInfoWalkable(20, fastRecharge, 0, true, false);
    public PlantInfoWalkable snapdragon = new PlantInfoWalkable(30, fastRecharge, 100, true);
    public PlantInfoWalkable shadowPea = new PlantInfoWalkable(20, fastRecharge, 0, true);

    public PlantInfoWalkable scatterTail = new PlantInfoWalkable(38, fastRecharge, 0, true);
    public PlantInfoWalkable frostPea = new PlantInfoWalkable(37, verySlowRecharge, 0, true, 5);
    public PlantInfoWalkable curendula = new PlantInfoWalkable(26, slowRecharge, 0, true);

    public PlantInfoWalkable ampliflower = new PlantInfoWalkable(32, slowRecharge, 0, true);

    public PlantInfoWalkable solarPea = new PlantInfoWalkable(30, fastRecharge, 0, true);

    public PlantInfoWalkable darkFlower = new PlantInfoWalkable(34, fastRecharge, 0, true);

    public PlantInfoWalkable lightningReed = new PlantInfoWalkable(10, fastRecharge, 0, false);
    public PlantInfoWalkable coldSnapdragon = new PlantInfoWalkable(30, verySlowRecharge, 0, true);
}
