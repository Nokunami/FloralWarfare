package nokunami.floral_warfare.common.gardenOps.rewrite;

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
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;
import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;
import nokunami.floral_warfare.common.gardenOps.GardenRaidStatus;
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

import static nokunami.floral_warfare.common.gardenOps.GardenRaid.VALID_RAID_RADIUS_SQR;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public class FWRaidData extends SavedData {
    private static final String RAID_TAG_NAME = "FWRaids";
    private static final String FILE_NAME = "fw_raids";
    private final Map<Integer, FWRaid> raidMap = Maps.newHashMap();
    private final ServerLevel level;
    private int nextAvailableID;
    private int tick;

    public FWRaidData(ServerLevel serverLevel) {
        level = serverLevel;
        nextAvailableID = 1;
        setDirty();
    }

    public FWRaid get(int id) { return raidMap.get(id); }

    public void tick() {
        ++tick;
        Iterator<FWRaid> iterator = raidMap.values().iterator();

        while(iterator.hasNext()) {
            FWRaid raid = iterator.next();
            if (FWGameRules.disableGardenRaids(level)) {
                raid.stop();
            }
            if (raid.raidState().stopped()) {
                iterator.remove();
                setDirty();
            } else {
                raid.tick();
            }
        }

        if (tick % 200 == 0) setDirty();
//        DebugPackets.sendRaids(level, raidMap.values());
    }

//    public static boolean canJoinRaid(AbstractBrainMuncher zombie, FWRaidData event) {
//        if (zombie != null && event != null && event.level() != null) {
//            return zombie.isAlive() && zombie.canJoinRaid() && zombie.getNoActionTime() <= 2400 && zombie.level().dimensionType() == event.level().dimensionType();
//        } else return false;
//    }

//    @Nullable
//    public FWRaidData createOrExtendRaid(ServerPlayer player) {
//        return createOrExtendRaid(player, FWGardenRaiders.TEST, null);
//    }

//    public FWRaidData createOrExtendRaid(ServerPlayer player, Supplier<RaidGroup> groupSupplier, ItemStack stack) {
//        if (player.isSpectator() || FWGameRules.disableGardenRaids(level)) {
//            return null;
//        } else {
//            DimensionType dimensiontype = player.level().dimensionType();
//            if (!dimensiontype.hasRaids()) {
//                return null;
//            } else {
//                BlockPos playerPos = player.blockPosition();
//                List<PoiRecord> list = level.getPoiManager().getInRange(poi -> poi.is(FWPoiTags.GARDEN_POI), playerPos, 64, PoiManager.Occupancy.ANY).toList();
//                int i = 0;
//                Vec3 vec3 = Vec3.ZERO;
//
//                for(PoiRecord record : list) {
//                    BlockPos recordPos = record.getPos();
//                    vec3 = vec3.add(recordPos.getX(), recordPos.getY(), recordPos.getZ());
//                    ++i;
//                }
//
//                BlockPos raidPos;
//                if (i > 0) {
//                    vec3 = vec3.scale(1 / (double) i);
//                    raidPos = BlockPos.containing(vec3);
//                } else {
//                    raidPos = playerPos;
//                }
//                if (!ZenBeaconBlockEntity.isBeaconActive(level, raidPos)) return null;
//
//                var raidGroup = groupSupplier.get();
//                if (stack != null && stack.getItem() instanceof BrainFlagItem flagItem) raidGroup = flagItem.getGroup();
//                FWRaidData raid = getOrCreateRaid(player.serverLevel(), raidPos, raidGroup);
//                boolean flag = false;
//                if (!raid.isStarted()) {
//                    if (!raidMap.containsKey(raid.getId())) {
//                        raidMap.put(raid.getId(), raid);
//                    }
//
//                    flag = true;
//                } else if (raid.getZSignalLevel() < raid.getMaxZSignalLevel()) {
//                    flag = true;
//                } else {
//                    player.removeEffect(FWEffects.Z_SIGNAL.get());
//                    player.connection.send(new ClientboundEntityEventPacket(player, (byte)43));
//                }
//
//                if (flag) {
//                    raid.strengthenZSignal(player, stack);
//                    player.connection.send(new ClientboundEntityEventPacket(player, (byte)43));
//                    if (!raid.getWaveManager().hasFirstWaveSpawned()) {
//                        player.awardStat(Stats.RAID_TRIGGER);
//                        FWCriteriaTriggers.Z_SIGNAL.trigger(player);
//                    }
//                }
//
//                setDirty();
//                return raid;
//            }
//        }
//    }

    private FWRaid getOrCreateRaid(ServerLevel level, BlockPos pos, RaidGroup raidGroup) {
        FWRaid raid = getFWRaidAt(pos);
        var fallBack = new FWRaid(level);
        return raid != null ? raid : fallBack;
    }

    public static FWRaidData load(ServerLevel level, CompoundTag tag) {
        FWRaidData raidData = new FWRaidData(level);
        raidData.nextAvailableID = tag.getInt("NextAvailableID");
        raidData.tick = tag.getInt("Tick");
        ListTag listtag = tag.getList(RAID_TAG_NAME, 10);

        for(int i = 0; i < listtag.size(); ++i) {
            CompoundTag tagInList = listtag.getCompound(i);
            FWRaid raid = new FWRaid(level);
            raid.load(tagInList);
            raidData.raidMap.put(raid.id(), raid);
        }

        return raidData;
    }

    @Override
    public @NotNull CompoundTag save(CompoundTag tag) {
        tag.putInt("NextAvailableID", nextAvailableID);
        tag.putInt("Tick", tick);
        ListTag listtag = new ListTag();

        for(FWRaid raid : raidMap.values()) {
            CompoundTag compoundtag = new CompoundTag();
            raid.pauseOnLeave();
            raid.save(compoundtag);
            listtag.add(compoundtag);
        }

        tag.put(RAID_TAG_NAME, listtag);
        return tag;
    }

    public static String getFileId(Holder<DimensionType> dim) { return dim.is(BuiltinDimensionTypes.END) ? FILE_NAME + "_end" : FILE_NAME; }

    private int getUniqueId() { return ++nextAvailableID; }

    @Nullable
    public FWRaid getNearbyRaid(BlockPos pos, int distance) {
        FWRaid raid = null;
        double d0 = distance;

        for(FWRaid raidInMap : raidMap.values()) {
//            double d1 = raidInMap.getCenter().distSqr(pos);
//            if (raidInMap.isActive() && d1 < d0) {
//                raid = raidInMap;
//                d0 = d1;
//            }
        }

        return raid;
    }

    public static FWRaidData manage(DimensionDataStorage dds, ServerLevel level, Holder<DimensionType> dimTypeHolder) {
        return dds.computeIfAbsent(tag -> FWRaidData.load(level, tag), () -> new FWRaidData(level), FWRaidData.getFileId(dimTypeHolder));
    }

    public @Nullable FWRaid getFWRaidAt(BlockPos pos) {
        return manage(level.getDataStorage(), level, level.dimensionTypeRegistration()).getNearbyRaid(pos, VALID_RAID_RADIUS_SQR);
    }
}