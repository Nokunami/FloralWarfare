package nokunami.floral_warfare.config.common;

import me.fzzyhmstrs.fzzy_config.config.Config;
import nokunami.floral_warfare.FloralWarfare;

import static nokunami.floral_warfare.common.PacketCooldown.*;

//@Translation(prefix = "config." + FWID)
//@Translatable.Name("Plant Info Config")
public class PlantInfoConfig extends Config {

    public PlantInfoConfig() { super(FloralWarfare.fwId("plant_properties")); }

    public PlantInfoConfigSet peashooter = new PlantInfoConfigSet(16, fastRecharge, 100, true);
    public PlantInfoConfigSet sunflower = new PlantInfoConfigSet(6, fastRecharge, 100, true);
    public PlantInfoConfigSet cherryBomb = new PlantInfoConfigSet(36, verySlowRecharge, 0, false);
    public PlantInfoConfigSet wallNut = new PlantInfoConfigSet(12, slowRecharge, 0, false);
    public PlantInfoConfigSet potatoMine = new PlantInfoConfigSet(4, slowRecharge, 0, false);
    public PlantInfoConfigSet snowPea = new PlantInfoConfigSet(20, fastRecharge, 100, true, 2);
    public PlantInfoConfigSet chomper = new PlantInfoConfigSet(20, fastRecharge, 100, true);
    public PlantInfoConfigSet repeater = new PlantInfoConfigSet(30, fastRecharge, 100, true);

    public PlantInfoConfigSet puffShroom = new PlantInfoConfigSet(0, fastRecharge, 100, true);
    public PlantInfoConfigSet sunShroom = new PlantInfoConfigSet(3, fastRecharge, 100, true);
    public PlantInfoConfigSet fumeShroom = new PlantInfoConfigSet(14, fastRecharge, 100, true);
    public PlantInfoConfigSet graveBuster = new PlantInfoConfigSet(8, slowRecharge, 100, false);
    public PlantInfoConfigSet hypnoShroom = new PlantInfoConfigSet(16, slowRecharge, 0, true);
    public PlantInfoConfigSet scaredyShroom = new PlantInfoConfigSet(10, fastRecharge, 0, true);
    public PlantInfoConfigSet iceShroom = new PlantInfoConfigSet(24, verySlowRecharge, 0, true);
    public PlantInfoConfigSet doomShroom = new PlantInfoConfigSet(50, verySlowRecharge, 0, true);

    public PlantInfoConfigSet lilyPad = new PlantInfoConfigSet(3, fastRecharge, 100, true, true);
    public PlantInfoConfigSet squash = new PlantInfoConfigSet(6, slowRecharge, 0, false);
    public PlantInfoConfigSet threepeater = new PlantInfoConfigSet(50, fastRecharge, 0, true);
    public PlantInfoConfigSet tangleKelp = new PlantInfoConfigSet(3, slowRecharge, 0, false);
    public PlantInfoConfigSet jalapeno = new PlantInfoConfigSet(28, verySlowRecharge, 0, false);
    public PlantInfoConfigSet spikeweed = new PlantInfoConfigSet(12, fastRecharge, 0, false);
    public PlantInfoConfigSet torchwood = new PlantInfoConfigSet(20, fastRecharge, 0, false);
    public PlantInfoConfigSet tallNut = new PlantInfoConfigSet(24, slowRecharge, 0, false);

    public PlantInfoConfigSet seaShroom = new PlantInfoConfigSet(0, slowRecharge, 0, true);
    public PlantInfoConfigSet plantern = new PlantInfoConfigSet(4, slowRecharge, 0, false);
    public PlantInfoConfigSet cactus = new PlantInfoConfigSet(18, fastRecharge, 0, true);
    public PlantInfoConfigSet blover = new PlantInfoConfigSet(12, fastRecharge, 0, false);
    public PlantInfoConfigSet splitPea = new PlantInfoConfigSet(20, fastRecharge, 0, true);
    public PlantInfoConfigSet starfruit = new PlantInfoConfigSet(36, fastRecharge, 0, false);
    public PlantInfoConfigSet pumpkin = new PlantInfoConfigSet(16, slowRecharge, 0, false);
    public PlantInfoConfigSet magnetShroom = new PlantInfoConfigSet(16, fastRecharge, 0, false);

    public PlantInfoConfigSet cabbagePult = new PlantInfoConfigSet(18, fastRecharge, 100, true);
    public PlantInfoConfigSet flowerPot = new PlantInfoConfigSet(2, fastRecharge, 0, false);
    public PlantInfoConfigSet kernelPult = new PlantInfoConfigSet(18, fastRecharge, 100, true);
    public PlantInfoConfigSet coffeeBean = new PlantInfoConfigSet(3, fastRecharge, 0, false);
    public PlantInfoConfigSet garlic = new PlantInfoConfigSet(2, fastRecharge, 0, false);
    public PlantInfoConfigSet umbrellaLeaf = new PlantInfoConfigSet(4, fastRecharge, 0, false);
    public PlantInfoConfigSet marigold = new PlantInfoConfigSet(2, slowRecharge, 100, true);
    public PlantInfoConfigSet melonPult = new PlantInfoConfigSet(48, fastRecharge, 100, true);

    public PlantInfoConfigSet gatlingPea = new PlantInfoConfigSet(58, verySlowRecharge, 0, true);
    public PlantInfoConfigSet twinSunflower = new PlantInfoConfigSet(18, verySlowRecharge, 0, true);
    public PlantInfoConfigSet gloomShroom = new PlantInfoConfigSet(30, verySlowRecharge, 0, true);
    public PlantInfoConfigSet cattail = new PlantInfoConfigSet(26, verySlowRecharge, 0, true);
    public PlantInfoConfigSet winterMelon = new PlantInfoConfigSet(28, veryFastRecharge, 0, true, 4);
    public PlantInfoConfigSet goldMagnet = new PlantInfoConfigSet(6, verySlowRecharge, 0, true);
    public PlantInfoConfigSet spikerock = new PlantInfoConfigSet(20, verySlowRecharge, 0, false);
    public PlantInfoConfigSet cobCannon = new PlantInfoConfigSet(80, verySlowRecharge, 0, true);

    public PlantInfoConfigSet explodeONut = new PlantInfoConfigSet(15, verySlowRecharge, 0, false);
    public PlantInfoConfigSet firePea = new PlantInfoConfigSet(34, fastRecharge, 0, true);
    public PlantInfoConfigSet electroPea = new PlantInfoConfigSet(36, fastRecharge, 100, true);

    public PlantInfoConfigSet ghostPepper = new PlantInfoConfigSet(20, fastRecharge, 0, true, false);
    public PlantInfoConfigSet snapdragon = new PlantInfoConfigSet(30, fastRecharge, 100, true);
    public PlantInfoConfigSet shadowPea = new PlantInfoConfigSet(20, fastRecharge, 0, true);

    public PlantInfoConfigSet scatterTail = new PlantInfoConfigSet(38, fastRecharge, 0, true);
    public PlantInfoConfigSet frostPea = new PlantInfoConfigSet(37, verySlowRecharge, 0, true, 5);
    public PlantInfoConfigSet curendula = new PlantInfoConfigSet(26, slowRecharge, 0, true);

    public PlantInfoConfigSet ampliflower = new PlantInfoConfigSet(32, slowRecharge, 0, true);

    public PlantInfoConfigSet solarPea = new PlantInfoConfigSet(30, fastRecharge, 0, true);

    public PlantInfoConfigSet darkFlower = new PlantInfoConfigSet(34, fastRecharge, 0, true);

    public PlantInfoConfigSet lightningReed = new PlantInfoConfigSet(10, fastRecharge, 0, false);
    public PlantInfoConfigSet coldSnapdragon = new PlantInfoConfigSet(30, verySlowRecharge, 0, true);

    public PlantInfoConfigSet moonflower = new PlantInfoConfigSet(6, fastRecharge, 100, true);
    public PlantInfoConfigSet missileToe = new PlantInfoConfigSet(50, slowRecharge, 0, true, 5);
}
