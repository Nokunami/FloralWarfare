package nokunami.floral_warfare.api;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWCriteriaTriggers;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.Optional;

public interface Packetable {

    boolean isPacketable(Player player);

    boolean fromPacket();

    void setFromPacket(boolean fromPacket);

    void saveToPacketTag(ItemStack stack);

    void loadFromPacketTag(CompoundTag tag);

    ItemStack getPacketItemStack();

    default SoundEvent getPickupSound() {
        return FWSounds.PLANTING_ALT.get();
    }

    static void saveDefaultDataToPacketTag(AbstractPlant plant, ItemStack packet) {
        CompoundTag tag = packet.getOrCreateTag();
        tag.putBoolean("ModifiedPacket", true);
        if (plant.hasCustomName()) packet.setHoverName(plant.getCustomName());
        if (plant.isNoAi()) tag.putBoolean("NoAI", plant.isNoAi());
        if (plant.isSilent()) tag.putBoolean("Silent", plant.isSilent());
        if (plant.isNoGravity()) tag.putBoolean("NoGravity", plant.isNoGravity());
        if (plant.hasGlowingTag()) tag.putBoolean("Glowing", plant.hasGlowingTag());
        if (plant.isInvulnerable()) tag.putBoolean("Invulnerable", plant.isInvulnerable());
        tag.putFloat("MaxHealth", plant.getMaxHealth());
        tag.putFloat("Health", plant.getHealth());
        if (plant.getAttribute(Attributes.ATTACK_DAMAGE) != null)
            tag.putDouble("AttackDamage", plant.getAttributeValue(Attributes.ATTACK_DAMAGE));
        if (plant.getAttribute(Attributes.ATTACK_SPEED) != null)
            tag.putDouble("AttackSpeed", plant.getAttributeValue(Attributes.ATTACK_SPEED));

        if (plant.isTamed()) tag.putBoolean("Tamed", plant.isTamed());

//        if (plant.getOwner() != null && plant.getOwnerUUID() != null) {
//            tag.putString("Owner", plant.getOwner().getName().getString());
//            tag.putUUID("OwnerUUID", plant.getOwnerUUID());
//        } else if (plant.getOwnerUUID() != null) {
//            tag.putString("Owner", "Unknown");
//            tag.putUUID("OwnerUUID", plant.getOwnerUUID());
//        }
//        if (plant.getGardener() != null && plant.getGardenerUUID() != null) {
//            tag.putString("Gardener", plant.getGardener().getName().getString());
//            tag.putUUID("GardenerUUID", plant.getGardenerUUID());
//        } else if (plant.getGardenerUUID() != null) {
//            tag.putString("Gardener", "Unknown");
//            tag.putUUID("GardenerUUID", plant.getGardenerUUID());
//        }
        if (plant.getOwnerUUID() != null) {
            tag.putString("OwnerName", plant.getOwner() != null ? plant.getOwner().getName().getString() : "Unknown");
            tag.putUUID("Owner", plant.getOwnerUUID());
        }
        if (plant.getGardenerUUID() != null) {
            tag.putString("GardenerName", plant.getGardener() != null ? plant.getGardener().getName().getString() : "Unknown");
            tag.putUUID("Gardener", plant.getGardenerUUID());
        }
        if (plant.isOrderedToSit()) tag.putBoolean("Sit", plant.isOrderedToSit());
        if (plant.isRooted()) tag.putBoolean("IsRooted", plant.isRooted());
    }

    static void loadDefaultDataFromBucketTag(AbstractPlant plant, CompoundTag tag) {
        if (tag.contains("NoAI")) plant.setNoAi(tag.getBoolean("NoAI"));
        if (tag.contains("Silent")) plant.setSilent(tag.getBoolean("Silent"));
        if (tag.contains("NoGravity")) plant.setNoGravity(tag.getBoolean("NoGravity"));
        if (tag.contains("Glowing")) plant.setGlowingTag(tag.getBoolean("Glowing"));
        if (tag.contains("Invulnerable")) plant.setInvulnerable(tag.getBoolean("Invulnerable"));
        if (tag.contains("MaxHealth", 99)) plant.getAttribute(Attributes.MAX_HEALTH).setBaseValue(tag.getFloat("MaxHealth"));
        if (tag.contains("Health", 99)) plant.setHealth(tag.getFloat("Health"));
        if (tag.contains("AttackDamage", 99)) plant.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(tag.getFloat("AttackDamage"));
        if (tag.contains("AttackSpeed", 99)) plant.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(tag.getFloat("AttackSpeed"));

        if (tag.contains("Tamed")) plant.setTame(tag.getBoolean("Tamed"));
//        if (tag.contains("Owner")) plant.setOwnerUUID(tag.getUUID("Owner"));
//        if (tag.contains("Gardener")) plant.setGardenerUUID(tag.getUUID("Gardener"));
        // TEMP removal after modpack
//        if (tag.contains("OwnerUUID")) plant.setOwnerUUID(tag.getUUID("OwnerUUID"));
//        if (tag.contains("GardenerUUID")) plant.setGardenerUUID(tag.getUUID("GardenerUUID"));
        if (tag.contains("OwnerUUID")) plant.setOwnerUUID(tag.getUUID("OwnerUUID"));
        else if (tag.contains("Owner")) plant.setOwnerUUID(tag.getUUID("Owner"));
        if (tag.contains("GardenerUUID")) plant.setGardenerUUID(tag.getUUID("GardenerUUID"));
        else if (tag.contains("Gardener")) plant.setGardenerUUID(tag.getUUID("Gardener"));

        plant.setOrderedToSit(tag.contains("Sit"));
        plant.setRooted(tag.contains("IsRooted"));
    }

    static <T extends BasePlant & Packetable> Optional<InteractionResult> packetPlantPickup(Player player, InteractionHand hand, T plant) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (itemstack.getItem() == FWItems.SEED_PACKET.get() && plant.isPlantAlive()) {
            plant.playSound(plant.getPickupSound(), 0.5F, 1);
            ItemStack itemStack = plant.getPacketItemStack();
            plant.saveToPacketTag(itemStack);
            ItemStack filledResult = ItemUtils.createFilledResult(itemstack, player, itemStack, false);
            player.setItemInHand(hand, filledResult);
            Level level = plant.level();
            if (!level.isClientSide) {
                FWCriteriaTriggers.PACKET_PLANT.trigger((ServerPlayer) player, itemStack);
            }

            plant.discard();
            return Optional.of(InteractionResult.sidedSuccess(level.isClientSide));
        } else {
            return Optional.empty();
        }
    }
}
