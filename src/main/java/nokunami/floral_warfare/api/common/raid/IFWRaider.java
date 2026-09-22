package nokunami.floral_warfare.api.common.raid;

import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaid;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.RaidObjective;

import javax.annotation.Nullable;

public interface IFWRaider {

    @Nullable FWRaid getCurrentRaid();
    default boolean hasActiveRaid() { return getCurrentRaid() != null && getCurrentRaid().isActive(); }

    RaidObjective getRaidObjective();

    void setCurrentRaid(FWRaid raid);

    void setWave(int wave);

    boolean canJoinRaid();
    void setCanJoinRaid(boolean joinRaid);

    void setTicksOutsideRaid(int ticksOutsideRaid);

    void applyRaidBuffs(int wave, boolean unusedLMAO);
}