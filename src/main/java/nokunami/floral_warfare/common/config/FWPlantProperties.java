package nokunami.floral_warfare.common.config;

import me.fzzyhmstrs.fzzy_config.annotations.Translation;
import me.fzzyhmstrs.fzzy_config.config.Config;
import nokunami.floral_warfare.FloralWarfare;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.common.PacketCooldown.*;

@Translation(prefix = "config.floral_warfare.plant_properties")
public class FWPlantProperties extends Config {

    public FWPlantProperties() { super(FloralWarfare.fwId("plant_properties")); }

    public PlantPropertiesConfig peashooter = new PlantPropertiesConfig(16, fastRecharge, 100, true);
    public PlantPropertiesConfig sunflower = new PlantPropertiesConfig(6, fastRecharge, 100, true);
    public PlantPropertiesConfig cherryBomb = new PlantPropertiesConfig(36, verySlowRecharge, 0, false);
    public PlantPropertiesConfig wallNut = new PlantPropertiesConfig(12, slowRecharge, 0, false);
    public PlantPropertiesConfig potatoMine = new PlantPropertiesConfig(4, slowRecharge, 0, false);
    public PlantPropertiesConfig snowPea = new PlantPropertiesConfig(20, fastRecharge, 100, true);
    public PlantPropertiesConfig chomper = new PlantPropertiesConfig(20, fastRecharge, 100, true);
    public PlantPropertiesConfig repeater = new PlantPropertiesConfig(30, fastRecharge, 100, true);

    public PlantPropertiesConfig puffShroom = new PlantPropertiesConfig(0, fastRecharge, 100, true);
    public PlantPropertiesConfig sunShroom = new PlantPropertiesConfig(3, fastRecharge, 100, true);
    public PlantPropertiesConfig fumeShroom = new PlantPropertiesConfig(14, fastRecharge, 100, true);
    public PlantPropertiesConfig graveBuster = new PlantPropertiesConfig(8, slowRecharge, 100, false);
    public PlantPropertiesConfig hypnoShroom = new PlantPropertiesConfig(16, slowRecharge, true);
    public PlantPropertiesConfig scaredyShroom = new PlantPropertiesConfig(10, fastRecharge, true);
    public PlantPropertiesConfig iceShroom = new PlantPropertiesConfig(24, verySlowRecharge, true);
    public PlantPropertiesConfig doomShroom = new PlantPropertiesConfig(50, verySlowRecharge, true);

    public PlantPropertiesConfig lilyPad = new PlantPropertiesConfig(3, fastRecharge, 100, true, true);
    public PlantPropertiesConfig squash = new PlantPropertiesConfig(6, slowRecharge, false);
    public PlantPropertiesConfig threepeater = new PlantPropertiesConfig(50, fastRecharge, true);
    public PlantPropertiesConfig tangleKelp = new PlantPropertiesConfig(3, slowRecharge, false);
    public PlantPropertiesConfig jalapeno = new PlantPropertiesConfig(28, verySlowRecharge, false);
    public PlantPropertiesConfig spikeweed = new PlantPropertiesConfig(12, fastRecharge, false);
    public PlantPropertiesConfig torchwood = new PlantPropertiesConfig(20, fastRecharge, false);
    public PlantPropertiesConfig tallNut = new PlantPropertiesConfig(24, slowRecharge, false);

    public PlantPropertiesConfig seaShroom = new PlantPropertiesConfig(0, slowRecharge, true);
    public PlantPropertiesConfig plantern = new PlantPropertiesConfig(4, slowRecharge, false);
    public PlantPropertiesConfig cactus = new PlantPropertiesConfig(18, fastRecharge, true);
    public PlantPropertiesConfig blover = new PlantPropertiesConfig(12, fastRecharge, false);
    public PlantPropertiesConfig splitPea = new PlantPropertiesConfig(20, fastRecharge, true);
    public PlantPropertiesConfig starfruit = new PlantPropertiesConfig(36, fastRecharge, false);
    public PlantPropertiesConfig pumpkin = new PlantPropertiesConfig(16, slowRecharge, false);
    public PlantPropertiesConfig magnetShroom = new PlantPropertiesConfig(16, fastRecharge, false);

    public PlantPropertiesConfig cabbagePult = new PlantPropertiesConfig(18, fastRecharge, 100, true);
    public PlantPropertiesConfig flowerPot = new PlantPropertiesConfig(2, fastRecharge, false);
    public PlantPropertiesConfig kernelPult = new PlantPropertiesConfig(18, fastRecharge, 100, true);
    public PlantPropertiesConfig coffeeBean = new PlantPropertiesConfig(3, fastRecharge, false);
    public PlantPropertiesConfig garlic = new PlantPropertiesConfig(2, fastRecharge, false);
    public PlantPropertiesConfig umbrellaLeaf = new PlantPropertiesConfig(4, fastRecharge, false);
    public PlantPropertiesConfig marigold = new PlantPropertiesConfig(2, slowRecharge, 100, true);
    public PlantPropertiesConfig melonPult = new PlantPropertiesConfig(48, fastRecharge, 100, true);

    public PlantPropertiesConfig gatlingPea = new PlantPropertiesConfig(58, verySlowRecharge, true);
    public PlantPropertiesConfig twinSunflower = new PlantPropertiesConfig(18, verySlowRecharge, true);
    public PlantPropertiesConfig gloomShroom = new PlantPropertiesConfig(30, verySlowRecharge, true);
    public PlantPropertiesConfig cattail = new PlantPropertiesConfig(26, verySlowRecharge, true);
    public PlantPropertiesConfig winterMelon = new PlantPropertiesConfig(28, veryFastRecharge, true);
    public PlantPropertiesConfig goldMagnet = new PlantPropertiesConfig(6, verySlowRecharge, true);
    public PlantPropertiesConfig spikerock = new PlantPropertiesConfig(20, verySlowRecharge, false);
    public PlantPropertiesConfig cobCannon = new PlantPropertiesConfig(80, verySlowRecharge, true);

    public PlantPropertiesConfig explodeONut = new PlantPropertiesConfig(15, verySlowRecharge, false);
    public PlantPropertiesConfig firePea = new PlantPropertiesConfig(34, fastRecharge, true);
    public PlantPropertiesConfig electroPea = new PlantPropertiesConfig(36, fastRecharge, true);

    public PlantPropertiesConfig ghostPepper = new PlantPropertiesConfig(20, fastRecharge, true, false);
    public PlantPropertiesConfig snapdragon = new PlantPropertiesConfig(30, fastRecharge, 100, true);
    public PlantPropertiesConfig shadowPea = new PlantPropertiesConfig(20, fastRecharge, true);

    public PlantPropertiesConfig scatterTail = new PlantPropertiesConfig(38, fastRecharge, true);
    public PlantPropertiesConfig frostPea = new PlantPropertiesConfig(37, verySlowRecharge, true);
    public PlantPropertiesConfig curendula = new PlantPropertiesConfig(26, slowRecharge, true);

    public PlantPropertiesConfig ampliflower = new PlantPropertiesConfig(32, slowRecharge, true);

    public PlantPropertiesConfig solarPea = new PlantPropertiesConfig(30, fastRecharge, true);

    public PlantPropertiesConfig darkFlower = new PlantPropertiesConfig(34, fastRecharge, true);

    public PlantPropertiesConfig lightningReed = new PlantPropertiesConfig(10, fastRecharge, false);
    public PlantPropertiesConfig coldSnapdragon = new PlantPropertiesConfig(30, verySlowRecharge, true);
}
