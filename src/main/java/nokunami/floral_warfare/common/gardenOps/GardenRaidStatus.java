package nokunami.floral_warfare.common.gardenOps;

import java.util.Locale;

public enum GardenRaidStatus {
    ONGOING,
    VICTORY,
    LOSS,
    STOPPED;

    private static final GardenRaidStatus[] VALUES = values();

    public boolean isOver() {
        return this == VICTORY || this == LOSS;
    }

    public static GardenRaidStatus getByName(String name) {
        for(GardenRaidStatus status : VALUES)
            if (name.equalsIgnoreCase(status.name())) return status;
        return ONGOING;
    }

    public String getName() { return name().toLowerCase(Locale.ROOT); }
}
