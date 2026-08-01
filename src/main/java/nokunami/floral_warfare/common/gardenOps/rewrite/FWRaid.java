package nokunami.floral_warfare.common.gardenOps.rewrite;

import com.google.common.collect.Sets;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.gardenOps.RaidBossBarEvent;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidStatus.STOPPED;

public class FWRaid {
    public static final Component RAID_NAME_COMPONENT = Component.translatable("event.floral_warfare.garden_raid");

    final ServerLevel level;
    int id;

    int waves;
    int wavesTotal;
    int waveTick; // wave time
    int activeTick; // raid time since activation
    int resumeTick;

    Vec3 centralSpawnPos;
    boolean resetSpawnPos;
    List<Vec3> spawnPosList; // used for special dungeons

    RaidState raidState = RaidState.IDLE;
    final Set<UUID> defenders = Sets.newHashSet();

    public final RaidBossBarEvent bossBar = new RaidBossBarEvent(RAID_NAME_COMPONENT);

    public FWRaid(ServerLevel serverLevel) {
        level = serverLevel;
    }

    public void save(CompoundTag tag) {
        tag.putInt("RaidId", id);
        tag.putInt("Waves", waves);
        tag.putInt("WavesTotal", wavesTotal);
        tag.putInt("WaveTick", waveTick);
        tag.putInt("ActiveTick", activeTick);
        tag.putInt("ResumeTick", resumeTick);
    }
    public void load(CompoundTag tag) {
        id = tag.getInt("RaidId");
        waves = tag.getInt("Waves");
        wavesTotal = tag.getInt("WavesTotal");
        waveTick = tag.getInt("WaveTick");
        activeTick = tag.getInt("ActiveTick");
        resumeTick = tag.getInt("ResumeTick");
    }

    public Level level() { return level; }
    public int id() { return id; }

    public int waves() { return waves; }
    public int wavesTotal() { return wavesTotal; }
    public int waveTick() { return waveTick; }
    public int activeTick() { return activeTick; }
    public int resumeTick() { return resumeTick; }

    public RaidState raidState() { return raidState; }
    public Set<UUID> getDefenders() { return defenders; }

    public void tick() {
        if (raidState().isOnGoing()) {
            activeTick++;
            updateRaidState();
        }
    }

    protected void updateRaidState() {
        if (resumeTick > 0) {
            --resumeTick;
            if (raidState.isNot(RaidState.RESUMING))
                raidState = RaidState.RESUMING;
        } else if (resumeTick == 0 && raidState().isResuming()) {
            raidState = RaidState.ONGOING;
        }
    }

    public void stop() {
//        active = false;
//        bossBar.removeAllPlayers();
        raidState = RaidState.STOPPING;
    }

    public void pauseOnLeave() {
        resumeTick = 40;
        raidState = RaidState.IDLE;
    }

    public enum RaidState {
        IDLE, STARTING, ONGOING, STOPPING, VICTORY, LOSS, RESUMING; // resuming is used for during world start up

        public boolean isOnGoing() { return is(ONGOING) || is(STARTING); }
        public boolean stopped() { return is(STOPPING); }
        public boolean isResuming() { return is(RESUMING); }

        public boolean is(RaidState state) { return this == state; }
        public boolean isNot(RaidState state) { return this != state; }
    }

    public static class RaidObjective {
        // smth smth
    }

    public static class RaidReward {
        // smth smth
    }
}