package nokunami.floral_warfare.common.gardenOps.raidGroup;

import java.util.function.Supplier;

public class DefaultRaidGroups {

    public static Supplier<RaidGroup> DEFAULT = () -> RaidGroup.FALLBACK;
}
