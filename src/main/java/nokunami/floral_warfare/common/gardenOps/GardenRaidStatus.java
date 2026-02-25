package nokunami.floral_warfare.common.gardenOps;

import java.util.Locale;

public enum GardenRaidStatus {
    ONGOING,
    VICTORY,
    LOSS,
    STOPPED;

    private static final GardenRaidStatus[] VALUES = values();

    static GardenRaidStatus getByName(String pName) {
        for(GardenRaidStatus raid$raidstatus : VALUES) {
            if (pName.equalsIgnoreCase(raid$raidstatus.name())) {
                return raid$raidstatus;
            }
        }

        return ONGOING;
    }

    public String getName() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
