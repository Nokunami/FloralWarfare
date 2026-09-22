package nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup;

import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;

public class DefaultNewRaiderInstances {

    public static final AbstractRaiderInstance BROWNCOAT = new BasicRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT, 6, 0);
    public static final AbstractRaiderInstance CONEHEAD = new BasicRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT, 14, 1).addEquipment(FWItems.ZombieItems.SAFETY_CONE);
    public static final AbstractRaiderInstance BUCKETHEAD = new BasicRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT, 30, 5).addEquipment(FWItems.ZombieItems.STAINED_BUCKET);
}