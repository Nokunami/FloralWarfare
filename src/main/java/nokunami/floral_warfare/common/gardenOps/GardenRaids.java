package nokunami.floral_warfare.common.gardenOps;

import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.registries.FWCriteriaTriggers;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWGameRules;
import nokunami.floral_warfare.common.registries.FWGardenRaiders;
import nokunami.floral_warfare.common.tag.FWPoiTags;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class GardenRaids extends SavedData {
    private static final String FILE_ID = "garden_raids";
    private final Map<Integer, GardenRaid> gardenRaidMap = Maps.newHashMap();
    private final ServerLevel level;
    private int nextAvailableID;
    private int tick;

    public GardenRaids(ServerLevel serverLevel) {
        level = serverLevel;
        nextAvailableID = 1;
        setDirty();
    }

    public GardenRaid get(int pId) {
        return gardenRaidMap.get(pId);
    }

    public void tick() {
        ++tick;
        Iterator<GardenRaid> iterator = gardenRaidMap.values().iterator();

        while(iterator.hasNext()) {
            GardenRaid raid = iterator.next();
            if (FWGameRules.disableGardenRaids(level)) {
                raid.stop();
            }
            if (raid.getStatus(GardenRaidStatus.STOPPED)) {
                iterator.remove();
                setDirty();
            } else {
                raid.tick();
            }
        }

        if (tick % 200 == 0) {
            setDirty();
        }
//        DebugPackets.sendRaids(level, raidMap.values());
    }

    public static boolean canJoinRaid(AbstractBrainMuncher zombie, GardenRaid event) {
        if (zombie != null && event != null && event.getLevel() != null) {
            return zombie.isAlive() && zombie.canJoinRaid() && zombie.getNoActionTime() <= 2400 && zombie.level().dimensionType() == event.getLevel().dimensionType();
        } else return false;
    }

    @Nullable
    public GardenRaid createOrExtendRaid(ServerPlayer player) {
        return createOrExtendRaid(player, FWGardenRaiders.TEST);
    }

    public GardenRaid createOrExtendRaid(ServerPlayer player, Supplier<RaidGroup> groupSupplier) {
        if (player.isSpectator() || FWGameRules.disableGardenRaids(level)) {
            return null;
        } else {
            DimensionType dimensiontype = player.level().dimensionType();
            if (!dimensiontype.hasRaids()) {
                return null;
            } else {
                BlockPos blockpos = player.blockPosition();
                List<PoiRecord> list = level.getPoiManager().getInRange(
                        (poi) -> poi.is(FWPoiTags.GARDEN_POI), blockpos, 64, PoiManager.Occupancy.ANY).toList();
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

                GardenRaid raid = getOrCreateRaid(player.serverLevel(), blockpos1, groupSupplier.get());
                boolean flag = false;
                if (!raid.isStarted()) {
                    if (!gardenRaidMap.containsKey(raid.getId())) {
                        gardenRaidMap.put(raid.getId(), raid);
                    }

                    flag = true;
                } else if (raid.getZSignalLevel() < raid.getMaxZSignalLevel()) {
                    flag = true;
                } else {
                    player.removeEffect(FWEffects.Z_SIGNAL.get());
                    player.connection.send(new ClientboundEntityEventPacket(player, (byte)43));
                }

                if (flag) {
                    raid.strengthenZSignal(player);
                    player.connection.send(new ClientboundEntityEventPacket(player, (byte)43));
                    if (!raid.hasFirstWaveSpawned()) {
                        player.awardStat(Stats.RAID_TRIGGER);
                        FWCriteriaTriggers.Z_SIGNAL.trigger(player);
                    }
                }

                setDirty();
                return raid;
            }
        }
    }

    private GardenRaid getOrCreateRaid(ServerLevel level, BlockPos pos, RaidGroup raidGroup) {
        GardenRaid raid = ((FWServerLevelAccessor) level).FW$getGardenRaidAt(pos);
        return raid != null ? raid : new GardenRaid(getUniqueId(), level, pos, raidGroup);
    }

    public static GardenRaids load(ServerLevel level, CompoundTag tag) {
        GardenRaids raids = new GardenRaids(level);
        raids.nextAvailableID = tag.getInt("NextAvailableID");
        raids.tick = tag.getInt("Tick");
        ListTag listtag = tag.getList(FILE_ID, 10);

        for(int i = 0; i < listtag.size(); ++i) {
            CompoundTag compoundtag = listtag.getCompound(i);
            GardenRaid raid = new GardenRaid(level, compoundtag);
            raids.gardenRaidMap.put(raid.getId(), raid);
        }

        return raids;
    }

    public @NotNull CompoundTag save(CompoundTag pCompound) {
        pCompound.putInt("NextAvailableID", nextAvailableID);
        pCompound.putInt("Tick", tick);
        ListTag listtag = new ListTag();

        for(GardenRaid raid : gardenRaidMap.values()) {
            CompoundTag compoundtag = new CompoundTag();
            raid.save(compoundtag);
            listtag.add(compoundtag);
        }

        pCompound.put(FILE_ID, listtag);
        return pCompound;
    }

    public static String getFileId(Holder<DimensionType> pDimensionTypeHolder) {
        return pDimensionTypeHolder.is(BuiltinDimensionTypes.END) ? FILE_ID + "_end" : FILE_ID;
    }

    private int getUniqueId() {
        return ++nextAvailableID;
    }

    @Nullable
    public GardenRaid getNearbyRaid(BlockPos pPos, int pDistance) {
        GardenRaid raid = null;
        double d0 = pDistance;

        for(GardenRaid raid1 : gardenRaidMap.values()) {
            double d1 = raid1.getCenter().distSqr(pPos);
            if (raid1.isActive() && d1 < d0) {
                raid = raid1;
                d0 = d1;
            }
        }

        return raid;
    }

    public static void manage(MinecraftServer server) {
//        getDataStorage().computeIfAbsent((p_184095_) -> {
//            return Raids.load(this, p_184095_);
//        }, () -> {
//            return new Raids(this);
//        }, Raids.getFileId(dimensionTypeRegistration()));
        server.overworld().getDataStorage().computeIfAbsent(
                tag -> GardenRaids.load(server.overworld(), tag),
                () -> new GardenRaids(server.overworld()),
                GardenRaids.getFileId(server.overworld().dimensionTypeRegistration()));
    }
}
