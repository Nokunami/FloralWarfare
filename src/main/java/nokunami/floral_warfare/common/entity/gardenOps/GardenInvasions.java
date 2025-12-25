package nokunami.floral_warfare.common.entity.gardenOps;

import com.google.common.collect.Maps;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWGameRules;
import nokunami.floral_warfare.mixin.accessor.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class GardenInvasions extends SavedData {
    private static final String FILE_ID = "garden_invasions";
    private final Map<Integer, GardenOpsEvent> gardenRaidMap = Maps.newHashMap();
    private final ServerLevel level;
    private int nextAvailableID;
    private int tick;

    public GardenInvasions(ServerLevel level) {
        this.level = level;
        this.nextAvailableID = 1;
        this.setDirty();
    }

    public GardenOpsEvent get(int pId) {
        return this.gardenRaidMap.get(pId);
    }

    public void tick() {
        ++this.tick;
        Iterator<GardenOpsEvent> iterator = this.gardenRaidMap.values().iterator();

        while(iterator.hasNext()) {
            GardenOpsEvent raid = iterator.next();
            if (this.level.getGameRules().getBoolean(FWGameRules.RULE_DISABLE_GARDEN_INVASIONS)) {
                raid.stop();
            }

            if (raid.isStopped()) {
                iterator.remove();
                this.setDirty();
            } else {
                raid.tick();
            }
        }

        if (this.tick % 200 == 0) {
            this.setDirty();
        }
//        DebugPackets.sendRaids(this.level, this.raidMap.values());
    }

    public static boolean canJoinRaid(AbstractBrainMuncher zombie, GardenOpsEvent event) {
        if (zombie != null && event != null && event.getLevel() != null) {
            return zombie.isAlive() && zombie.canJoinRaid() && zombie.getNoActionTime() <= 2400 && zombie.level().dimensionType() == event.getLevel().dimensionType();
        } else return false;
    }

    @Nullable
    public GardenOpsEvent createOrExtendRaid(ServerPlayer player) {
        if (player.isSpectator()) {
            return null;
        } else if (this.level.getGameRules().getBoolean(FWGameRules.RULE_DISABLE_GARDEN_INVASIONS)) {
            return null;
        } else {
            DimensionType dimensiontype = player.level().dimensionType();
            if (!dimensiontype.hasRaids()) {
                return null;
            } else {
                BlockPos blockpos = player.blockPosition();
                List<PoiRecord> list = this.level.getPoiManager().getInRange((poi)
                        -> poi.is(FWTags.GARDEN_POI), blockpos, 64, PoiManager.Occupancy.IS_OCCUPIED).toList();
                int i = 0;
                Vec3 vec3 = Vec3.ZERO;

                for(PoiRecord poirecord : list) {
                    BlockPos blockpos2 = poirecord.getPos();
                    vec3 = vec3.add(blockpos2.getX(), blockpos2.getY(), blockpos2.getZ());
                    ++i;
                }

                BlockPos blockpos1;
                if (i > 0) {
                    vec3 = vec3.scale(1.0D / (double)i);
                    blockpos1 = BlockPos.containing(vec3);
                } else {
                    blockpos1 = blockpos;
                }

                GardenOpsEvent raid = this.getOrCreateRaid(player.serverLevel(), blockpos1);
                boolean flag = false;
                if (!raid.isStarted()) {
                    if (!this.gardenRaidMap.containsKey(raid.getId())) {
                        this.gardenRaidMap.put(raid.getId(), raid);
                    }

                    flag = true;
                } else if (raid.getBadOmenLevel() < raid.getMaxBadOmenLevel()) {
                    flag = true;
                } else {
                    player.removeEffect(MobEffects.BAD_OMEN);
                    player.connection.send(new ClientboundEntityEventPacket(player, (byte)43));
                }

                if (flag) {
                    raid.absorbBadOmen(player);
                    player.connection.send(new ClientboundEntityEventPacket(player, (byte)43));
                    if (!raid.hasFirstWaveSpawned()) {
                        player.awardStat(Stats.RAID_TRIGGER);
                        CriteriaTriggers.BAD_OMEN.trigger(player);
                    }
                }

                this.setDirty();
                return raid;
            }
        }
    }

    private GardenOpsEvent getOrCreateRaid(ServerLevel level, BlockPos pos) {
//        GardenOpsEvent raid = level.getRaidAt(pos);
//        GardenOpsEvent raid = this.getNearbyRaid(pos, 9216);
        GardenOpsEvent raid = ((ServerLevelAccessor) level).floralWarfare$getGardenInvasionAt(pos);
        return raid != null ? raid : new GardenOpsEvent(this.getUniqueId(), level, pos);
    }

    public static GardenInvasions load(ServerLevel level, CompoundTag tag) {
        GardenInvasions raids = new GardenInvasions(level);
        raids.nextAvailableID = tag.getInt("NextAvailableID");
        raids.tick = tag.getInt("Tick");
        ListTag listtag = tag.getList(FILE_ID, 10);

        for(int i = 0; i < listtag.size(); ++i) {
            CompoundTag compoundtag = listtag.getCompound(i);
            GardenOpsEvent raid = new GardenOpsEvent(level, compoundtag);
            raids.gardenRaidMap.put(raid.getId(), raid);
        }

        return raids;
    }

    public @NotNull CompoundTag save(CompoundTag pCompound) {
        pCompound.putInt("NextAvailableID", this.nextAvailableID);
        pCompound.putInt("Tick", this.tick);
        ListTag listtag = new ListTag();

        for(GardenOpsEvent raid : this.gardenRaidMap.values()) {
            CompoundTag compoundtag = new CompoundTag();
            raid.save(compoundtag);
            listtag.add(compoundtag);
        }

        pCompound.put(FILE_ID, listtag);
        return pCompound;
    }

    public static String getFileId(Holder<DimensionType> pDimensionTypeHolder) {
        return pDimensionTypeHolder.is(BuiltinDimensionTypes.END) ? "invasions_end" : FILE_ID;
    }

    private int getUniqueId() {
        return ++this.nextAvailableID;
    }

    @Nullable
    public GardenOpsEvent getNearbyRaid(BlockPos pPos, int pDistance) {
        GardenOpsEvent raid = null;
        double d0 = pDistance;

        for(GardenOpsEvent raid1 : this.gardenRaidMap.values()) {
            double d1 = raid1.getCenter().distSqr(pPos);
            if (raid1.isActive() && d1 < d0) {
                raid = raid1;
                d0 = d1;
            }
        }

        return raid;
    }

    public static void manage(MinecraftServer server) {
//        this.getDataStorage().computeIfAbsent((p_184095_) -> {
//            return Raids.load(this, p_184095_);
//        }, () -> {
//            return new Raids(this);
//        }, Raids.getFileId(this.dimensionTypeRegistration()));
        server.overworld().getDataStorage().computeIfAbsent(tag -> GardenInvasions.load(server.overworld(), tag), () -> new GardenInvasions(server.overworld()), GardenInvasions.getFileId(server.overworld().dimensionTypeRegistration()));
    }
}
