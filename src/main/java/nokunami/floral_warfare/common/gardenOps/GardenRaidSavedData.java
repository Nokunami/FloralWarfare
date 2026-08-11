package nokunami.floral_warfare.common.gardenOps;

import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.item.BrainFlagItem;
import nokunami.floral_warfare.common.registries.FWCriteriaTriggers;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWGameRules;
import nokunami.floral_warfare.common.registries.FWGardenRaiders;
import nokunami.floral_warfare.common.tag.FWPoiTags;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public class GardenRaidSavedData extends SavedData {
    private static final String RAID_TAG_NAME = "GardenRaids";
    private static final String FILE_NAME = "garden_raids";
    private final Map<Integer, GardenRaid> gardenRaidMap = Maps.newHashMap();
    private final ServerLevel level;
    private int nextAvailableID;
    private int tick;

    public GardenRaidSavedData(ServerLevel serverLevel) {
        level = serverLevel;
        nextAvailableID = 1;
        setDirty();
    }

    public GardenRaid get(int id) { return gardenRaidMap.get(id); }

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

        if (tick % 200 == 0) setDirty();
//        DebugPackets.sendRaids(level, raidMap.values());
    }

    public static boolean canJoinRaid(AbstractBrainMuncher zombie, GardenRaid event) {
        if (zombie != null && event != null && event.level() != null) {
            return zombie.isAlive() && zombie.canJoinRaid() && zombie.getNoActionTime() <= 2400 && zombie.level().dimensionType() == event.level().dimensionType();
        } else return false;
    }

    @Nullable
    public GardenRaid createOrExtendRaid(ServerPlayer player) {
        return createOrExtendRaid(player, FWGardenRaiders.TEST, null);
    }

    public GardenRaid createOrExtendRaid(ServerPlayer player, Supplier<RaidGroup> groupSupplier, ItemStack stack) {
        if (player.isSpectator() || FWGameRules.disableGardenRaids(level)) {
            return null;
        } else {
            DimensionType dimensiontype = player.level().dimensionType();
            if (!dimensiontype.hasRaids()) {
                return null;
            } else {
                BlockPos playerPos = player.blockPosition();
                List<PoiRecord> list = level.getPoiManager().getInRange(poi -> poi.is(FWPoiTags.GARDEN_POI), playerPos, 64, PoiManager.Occupancy.ANY).toList();
                int i = 0;
                Vec3 vec3 = Vec3.ZERO;

                for(PoiRecord record : list) {
                    BlockPos recordPos = record.getPos();
                    vec3 = vec3.add(recordPos.getX(), recordPos.getY(), recordPos.getZ());
                    ++i;
                }

                BlockPos raidPos;
                if (i > 0) {
                    vec3 = vec3.scale(1 / (double) i);
                    raidPos = BlockPos.containing(vec3);
                } else {
                    raidPos = playerPos;
                }
                if (!ZenBeaconBlockEntity.isBeaconActive(level, raidPos)) return null;

                var raidGroup = groupSupplier.get();
                if (stack != null && stack.getItem() instanceof BrainFlagItem flagItem) raidGroup = flagItem.getGroup();
                GardenRaid raid = getOrCreateRaid(player.serverLevel(), raidPos, raidGroup);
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
                    raid.strengthenZSignal(player, stack);
                    player.connection.send(new ClientboundEntityEventPacket(player, (byte)43));
                    if (!raid.getWaveManager().hasFirstWaveSpawned()) {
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
//        GardenRaid raid = ((FWServerLevelAccessor) level).FW$getGardenRaidAt(pos);
        GardenRaid raid = GRUtil(level).getGardenRaidAt(pos);
        return raid != null ? raid : new GardenRaid(getUniqueId(), level, pos, raidGroup);
    }

    public static GardenRaidSavedData load(ServerLevel level, CompoundTag tag) {
        GardenRaidSavedData raids = new GardenRaidSavedData(level);
        raids.nextAvailableID = tag.getInt("NextAvailableID");
        raids.tick = tag.getInt("Tick");
        ListTag listtag = tag.getList(RAID_TAG_NAME, 10);

        for(int i = 0; i < listtag.size(); ++i) {
            CompoundTag compoundtag = listtag.getCompound(i);
            GardenRaid raid = new GardenRaid(level, compoundtag);
            raids.gardenRaidMap.put(raid.getId(), raid);
        }

        return raids;
    }

    public @NotNull CompoundTag save(CompoundTag tag) {
        tag.putInt("NextAvailableID", nextAvailableID);
        tag.putInt("Tick", tick);
        ListTag listtag = new ListTag();

        for(GardenRaid raid : gardenRaidMap.values()) {
            CompoundTag compoundtag = new CompoundTag();
            raid.save(compoundtag);
            listtag.add(compoundtag);
        }

        tag.put(RAID_TAG_NAME, listtag);
        return tag;
    }

    public static String getFileId(Holder<DimensionType> dimension) {
        return dimension.is(BuiltinDimensionTypes.END) ? FILE_NAME + "_end" : FILE_NAME;
    }

    private int getUniqueId() { return ++nextAvailableID; }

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

    public static GardenRaidSavedData manage(DimensionDataStorage storage, ServerLevel level, Holder<DimensionType> dimensionTypeHolder) {
        return storage.computeIfAbsent(tag -> GardenRaidSavedData.load(level, tag),
                () -> new GardenRaidSavedData(level),
                GardenRaidSavedData.getFileId(dimensionTypeHolder));
    }
}
