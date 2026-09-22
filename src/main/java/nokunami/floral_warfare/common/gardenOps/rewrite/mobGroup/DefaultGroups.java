package nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup;

import java.util.function.Supplier;

public class DefaultGroups {

    public static Supplier<RaidGroup> DEFAULT = () -> RaidGroup.FALLBACK;
}
