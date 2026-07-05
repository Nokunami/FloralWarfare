package nokunami.floral_warfare.common.gardenOps.raidGroup;

import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;

public class DefaultRaiderInstances {

    public static final AbstractRaiderInstance BROWNCOAT = new AbstractRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT::get, 6, 0);
    public static final AbstractRaiderInstance CONEHEAD = new BrowncoatRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT::get, 14, 1, FWItems.ZombieItems.SAFETY_CONE);
    public static final AbstractRaiderInstance BUCKETHEAD = new BrowncoatRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT::get, 30, 5, FWItems.ZombieItems.STAINED_BUCKET);
}