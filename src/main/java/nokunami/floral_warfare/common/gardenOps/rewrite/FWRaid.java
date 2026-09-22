package nokunami.floral_warfare.common.gardenOps.rewrite;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.raid.IFWRaider;
import nokunami.floral_warfare.common.capability.affiliation.Affiliation;
import nokunami.floral_warfare.common.gardenOps.RaidBossBarEvent;
import nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup.RaidGroup;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.RaidObjective;

import javax.annotation.Nullable;
import java.util.*;

import static nokunami.floral_warfare.common.gardenOps.rewrite.FWRaidData.fwRaidInstance;

public class FWRaid {
    public static final Component RAID_NAME_COMPONENT = Component.translatable("event.floral_warfare.garden_raid");

    private final ServerLevel level;
    private int id;

    private int waves;
    private int wavesTotal;
    private int waveTick; // wave time
    private int activeTick; // raid time since activation
    private int resumeTick;

    private boolean active;

    private RaidArea raidArea = new RaidArea();

    private RaidState raidState = RaidState.IDLE;
    private RaidType raidType = RaidType.ATTACK;
    private final Set<UUID> defenders = Sets.newHashSet();
    private final Set<UUID> attackers = Sets.newHashSet();
    private final Map<UUID, Affiliation> players = Maps.newIdentityHashMap();
    private int mobLimit = 80;
    @Nullable private RaidGroup attackGroup;
    @Nullable private RaidGroup defendGroup;
    private int zombieBudget = 10;

    RaidSpawnManager spawnManager;

    private RaidObjective mainObjective;
    private List<RaidObjective> objectives;
    private List<RaidReward> rewards;

    public final RaidBossBarEvent bossBar = new RaidBossBarEvent(RAID_NAME_COMPONENT);

    public FWRaid(int uniqueId, ServerLevel serverLevel) {
        id = uniqueId;
        level = serverLevel;
        spawnManager = new RaidSpawnManager(this);
        objectives = new ArrayList<>();
        rewards = new ArrayList<>();
    }

    public void save(CompoundTag tag) {
        tag.putInt("RaidId", id);
        tag.putInt("Waves", waves);
        tag.putInt("WavesTotal", wavesTotal);
        tag.putInt("WaveTick", waveTick);
        tag.putInt("ActiveTick", activeTick);
        tag.putInt("ResumeTick", resumeTick);
        spawnManager.save(tag);

//        CompoundTag main = new CompoundTag();
//        mainObjective.save(main);
//        tag.put("MainObjective", main);

        RaidObjective.save(objectives, tag);
        RaidReward.save(rewards, tag);
        raidArea.save(tag);
    }
    public void load(CompoundTag tag) {
        id = tag.getInt("RaidId");
        waves = tag.getInt("Waves");
        wavesTotal = tag.getInt("WavesTotal");
        waveTick = tag.getInt("WaveTick");
        activeTick = tag.getInt("ActiveTick");
        resumeTick = tag.getInt("ResumeTick");
        spawnManager.load(tag);

//        CompoundTag o = tag;
//        var id = tag.getString("ObjectiveId");
//        var objective = FWRegistries.raidObjective().getValue(ResourceLocation.parse(id));
//        if (objective != null) {
//            objective.load(o);
//            objectives.add(objective);
//        }

        RaidObjective.load(objectives, tag);
        RaidReward.load(rewards, tag);
        raidArea.load(tag);
    }

    public void pauseAndSave(CompoundTag tag) {
        pauseOnLeave();
        save(tag);
    }

    public Level level() { return level; }
    public ServerLevel serverLevel() { return level; }
    public int id() { return id; }

    public int waves() { return waves; }
    public int wavesTotal() { return wavesTotal; }
    public int waveTick() { return waveTick; }
    public int activeTick() { return activeTick; }
    public int resumeTick() { return resumeTick; }
    public boolean isFinalWave() { return waves == wavesTotal; }

    public boolean isActive() { return active; }
    public boolean isStarted() { return raidState.started(); }
    public boolean isOver() { return raidState.isOver(); }

    public FWPos centralSpawnPos() { return raidArea().getCentralSpawnPos(); }
    public void setCentralSpawnPos(FWPos pos) { raidArea().setCentralSpawnPos(pos); }
    public boolean resetSpawnPos() { return raidArea().resetSpawnPos(); }
    public List<FWPos> spawnPosList() { return raidArea().getSpawnPosList(); }
    public FWPos center() { return raidArea().getCenter(); }
    public void setCenter(FWPos pos) { raidArea().setCenter(pos); }
    public RaidArea raidArea() { return raidArea; }

    public RaidState raidState() { return raidState; }
    public Set<UUID> defenders() { return defenders; }
    public Set<UUID> attackers() { return attackers; }
    public Map<UUID, Affiliation> getPlayers() { return players; }
    public int mobLimit() { return mobLimit; }
    public int totalMobsInRaid() { return defenders.size() + attackers.size(); }

    @Nullable public RaidGroup attackGroup() { return attackGroup; }
    public void setAttackGroup(@Nullable RaidGroup group) { attackGroup = group; }

    @Nullable public RaidGroup defendGroup() { return defendGroup; }
    public void setDefendGroup(@Nullable RaidGroup group) { defendGroup = group; }

    public int getZombieBudget() { return zombieBudget; }
    public void setZombieBudget(int budget) { zombieBudget = budget; }

    public RaidSpawnManager raidSpawnManager() { return spawnManager; }

    public RaidObjective mainObjective() { return mainObjective; }
    public List<RaidObjective> raidObjectives() { return objectives; }
    public List<RaidReward> raidRewards() { return rewards; }

    public void tick() {
        if (raidState().isOnGoing()) {
            if (resumeTick == 0) activeTick++;
            updateRaidState();
            spawnManager.tick();
            objectives.forEach(raidObjective -> raidObjective.tick(this));
        }
    }

    protected void updateRaidState() {
        if (resumeTick > 0) {
            --resumeTick;
            if (!raidState.is(RaidState.RESUMING))
                raidState = RaidState.RESUMING;
        } else if (resumeTick == 0 && raidState().isResuming()) {
            raidState = RaidState.ONGOING;
        }
    }

    //TODO: how??
    protected void addPlayers() {
        if (activeTick % 20 == 0) {
        }
    }

    public void stop() {
        active = false;
        bossBar.removeAllPlayers();
        if (!players.isEmpty())
            players.forEach(((uuid, affiliation) -> players.remove(uuid)));
        raidState = RaidState.STOPPING;
    }

    public void pauseOnLeave() {
        resumeTick = 40;
        raidState = RaidState.IDLE;
    }

    public <T extends Mob & IFWRaider> void joinRaid(T entity, @Nullable BlockPos pos, boolean isRecruited) {
        spawnManager.joinRaid(this, waves, entity, pos, isRecruited);
    }

    public <T extends Mob & IFWRaider> boolean addWaveMob(int wave, T entity) {
        return spawnManager.addWaveMob(this, waves, entity, true);
    }

    public void setDirty() { fwRaidInstance(level).setDirty(); }
}