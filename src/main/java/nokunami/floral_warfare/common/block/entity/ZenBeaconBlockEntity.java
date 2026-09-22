package nokunami.floral_warfare.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.scores.Team;
import nokunami.floral_warfare.api.common.block.IAttackableBlock;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaid;
import nokunami.floral_warfare.common.inventory.menu.ZenBeaconMenu;
import nokunami.floral_warfare.common.registries.FWBlockEntities;
import nokunami.floral_warfare.ids.InteractionIds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

import static nokunami.floral_warfare.common.block.ZenBeaconBlock.HALF;
import static nokunami.floral_warfare.common.gardenOps.PoiSearcher.getNearbyActiveGardens;

public class ZenBeaconBlockEntity extends BlockEntity implements FWTickingBlockEntity, MenuProvider, IAttackableBlock {
    protected final RandomSource random = RandomSource.create();
    protected final ContainerData container = new SimpleContainerData(0);

    protected UUID uuid = Mth.createInsecureUUID(random);
    protected String stringUUID = this.uuid.toString();

    private int tick;
    private float health = 100;
    private float maxHealth = 100;
    private int storedExp;
    private int hurtTick;
    private boolean active = false;
    private boolean broken = false;
    private int beaconLevel = 1;
    private int taintAccumulation;
    private GardenRaid raidInstance;
    private FWRaid raid;

    public AnimationState activatedAnim = new AnimationState();
    public AnimationState deactivatedAnim = new AnimationState();
    public AnimationState hurtAnim = new AnimationState();


    public ZenBeaconBlockEntity(BlockPos pos, BlockState blockState) {
        super(FWBlockEntities.ZEN_BEACON.get(), pos, blockState);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        if (getBlockState().getValue(HALF) == DoubleBlockHalf.LOWER) {
            super.load(tag);
            setHealth(tag.getFloat("Health"));
            setMaxHealth(tag.getFloat("MaxHealth"));
            setStoredExp(tag.getInt("StoredExp"));
            setBeaconHurtTick(tag.getInt("BeaconHurtTick"));
            setActive(tag.getBoolean("Active"));
            setBroken(tag.getBoolean("Broken"));
            setBeaconLevel(tag.getInt("BeaconLevel"));
            setTaintAccumulation(tag.getInt("TaintAccumulation"));
        }
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        if (getBlockState().getValue(HALF) == DoubleBlockHalf.LOWER) {
            super.saveAdditional(tag);
            save(tag);
        }
    }

    public void save(CompoundTag tag) {
        tag.putFloat("Health", getHealth());
        tag.putFloat("MaxHealth", getMaxHealth());
        tag.putInt("StoredExp", getStoredExp());
        tag.putInt("BeaconHurtTick", getBeaconHurtTick());
        tag.putBoolean("Active", isActive());
        tag.putBoolean("Broken", isBroken());
        tag.putInt("BeaconLevel", getBeaconLevel());
        tag.putInt("TaintAccumulation", getTaintAccumulation());
    }

    public GardenRaid getRaidInstance() { return raidInstance; }
    public void setRaidInstance(GardenRaid raid) { raidInstance = raid; }

    public FWRaid getRaid() { return raid; }
    public void setRaid(FWRaid raid) { this.raid = raid; }

    public float getHealth() { return health; }
    public void setHealth(float hp) { health = hp; }

    public float getMaxHealth() { return maxHealth; }
    public void setMaxHealth(float hp) { maxHealth = hp; }

    public int getStoredExp() { return storedExp; }
    public void setStoredExp(int exp) { storedExp = exp; }

    public int getBeaconHurtTick() { return hurtTick; }
    public void setBeaconHurtTick(int tick) { hurtTick = tick; }

    public boolean isActive() { return active; }
    public void setActive(boolean isActive) { active = isActive; }

    public boolean isBroken() { return broken; }
    public void setBroken(boolean isBroken) { broken = isBroken; }

    public int getBeaconLevel() { return beaconLevel; }
    public void setBeaconLevel(int level) { beaconLevel = level; }

    public int getTaintAccumulation() { return taintAccumulation; }
    public void setTaintAccumulation(int accumulation) { taintAccumulation = accumulation; }

    public void addExp(int exp) {
        setStoredExp(Math.max(getStoredExp() + exp, 0));
    }

    public void attemptActivation(Player player, boolean active) {
        if (level instanceof ServerLevel serverLevel) {
            boolean isInRaid = getRaidInstance() != null && getRaidInstance().isActive();
            boolean hasNearbyActive = getNearbyActiveGardens(serverLevel, getBlockPos(), this);
            boolean hasHealth = getHealth() > 0;
            if (!(!hasNearbyActive || isInRaid || !hasHealth))
                setActive(active);

            if (!hasHealth)
                player.displayClientMessage(Component.translatableWithFallback(InteractionIds.zenBeaconFailedHealth, "This Beacon needs to be repaired!"), true);
            else if (isInRaid)
                player.displayClientMessage(Component.translatableWithFallback(InteractionIds.zenBeaconDeactivated, "This Beacon is in a active raid!"), true);
            else if (!isActive() && active)
                player.displayClientMessage(Component.translatableWithFallback(InteractionIds.zenBeaconActivated, "Theres a active Beacon nearby!"), true);
        }
    }

    @Override
    public boolean isAttackable() {
        return isActive() && getHealth() > 0 && getBlockState().getValue(HALF) != DoubleBlockHalf.UPPER;
    }

    @Override
    public boolean hurtBlock(DamageSource source, float amount) {
        if (!isInvulnerableTo(source)) {
            actuallyHurtBeacon(amount);
            hurtTick = 10;
        }
        return true;
    }

    public void actuallyHurtBeacon(float amount) {
        setHealth(Mth.clamp(getHealth() - amount, 0, getMaxHealth()));
        if (level != null) {
            if (getHealth() <= 0) {
                level.playSound(null, getBlockPos(), SoundEvents.ZOMBIE_ATTACK_IRON_DOOR, SoundSource.BLOCKS);
                setActive(false);
                setBroken(true);
            }
            else level.playSound(null, getBlockPos(), SoundEvents.SHIELD_BLOCK, SoundSource.BLOCKS);
        }
    }

    @Override
    public void healBlock(float amount) {
        setHealth(Mth.clamp(getHealth() + amount, 0, getMaxHealth()));
        if (isBroken() && getHealth() >= getMaxHealth()) setBroken(false);
    }

    @Override public String getScoreboardName() { return stringUUID; }
    @Override public Team getTeam() { return level != null ? level.getScoreboard().getPlayersTeam("") : null; }

    @Override
    public AABB getRenderBoundingBox() {
        var pos = getBlockPos();
        return new AABB(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 2.2, pos.getZ() + 1);
    }

    @Override
    public void tick() {
    }

    public int getClientTicks() { return tick; }

    public static void tick(Level level, BlockPos pos, BlockState state, ZenBeaconBlockEntity be) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            if (level == null || level.isClientSide())
                return;

            if (be.getBeaconHurtTick() > 0) be.setBeaconHurtTick(be.getBeaconHurtTick() - 1);
            be.setChanged();
            // sync to the client
            level.sendBlockUpdated(be.worldPosition, be.getBlockState(), be.getBlockState(), Block.UPDATE_ALL);
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, ZenBeaconBlockEntity blockEntity) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            blockEntity.tick++;
            blockEntity.activatedAnim.animateWhen(blockEntity.isActive(), blockEntity.getClientTicks());
            blockEntity.deactivatedAnim.animateWhen(!blockEntity.isActive(), blockEntity.getClientTicks());
            blockEntity.hurtAnim.animateWhen(blockEntity.getBeaconHurtTick() > 0, blockEntity.getClientTicks());
        }
    }

    public static <E extends BlockEntity> void serverTick(Level level, BlockPos blockPos, BlockState blockState, ZenBeaconBlockEntity blockEntity) {
//        if (CDUBlock.isCDUUsable(blockPos,blockEntity.level)) {
//            if (blockEntity.getFuel() > 0 && !level.isClientSide){
//                blockEntity.fuel--;
//                if (blockEntity.getFuel() % 100 == 0){
//                    blockEntity.cleanInfection(blockPos);
//                }
//                if (blockEntity.getFuel() % 80 == 0){
//                    level.playSound(null,blockPos, Ssounds.CDU_AMBIENT.get(), SoundSource.BLOCKS,1,1);
//                }
//            }
//        }
    }

    @Override
    public @NotNull CompoundTag getUpdateTag() {
        var tag = super.getUpdateTag();
        saveAdditional(tag);
        return tag;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public static boolean isBeaconActive(Level level, BlockPos pos) {
        return level.getBlockEntity(pos) instanceof ZenBeaconBlockEntity entity && entity.isActive();
    }

    @Nullable
    public static ZenBeaconBlockEntity getInstance(Level level, BlockPos pos) {
        return pos != null && level.getBlockEntity(pos) instanceof ZenBeaconBlockEntity beacon ? beacon : null;
    }

//    @Override
//    public void displayInfo(Player player, List<AlmanacText> textList) {
//        textList.add(AlmanacText.component(Component.translatableWithFallback("zen_beacon.status", "Active: %s", isActive())));
//        textList.add(AlmanacText.component(Component.translatableWithFallback("zen_beacon.health", "Health: %s", getHealth())));
//        textList.add(AlmanacText.component(Component.translatableWithFallback("zen_beacon.level", "Level: %s", getBeaconLevel())));
//    }

    @Override public @NotNull Component getDisplayName() { return Component.translatableWithFallback(nokunami.floral_warfare.ids.Inventory.zenBeacon, "Zen Beacon"); }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, @NotNull Inventory inventory, @NotNull Player pPlayer) {
        return new ZenBeaconMenu(containerId, inventory, container, this);
    }
}