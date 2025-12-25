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
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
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

    static void saveDefaultDataToPacketTag(AbstractPlant mob, ItemStack packet) {
        CompoundTag tag = packet.getOrCreateTag();
        tag.putBoolean("ModifiedPacket", true);
        if (mob.hasCustomName()) packet.setHoverName(mob.getCustomName());
        if (mob.isNoAi()) tag.putBoolean("NoAI", mob.isNoAi());
        if (mob.isSilent()) tag.putBoolean("Silent", mob.isSilent());
        if (mob.isNoGravity()) tag.putBoolean("NoGravity", mob.isNoGravity());
        if (mob.hasGlowingTag()) tag.putBoolean("Glowing", mob.hasGlowingTag());
        if (mob.isInvulnerable()) tag.putBoolean("Invulnerable", mob.isInvulnerable());
        tag.putFloat("MaxHealth", mob.getMaxHealth());
        tag.putFloat("Health", mob.getHealth());

        if (mob.getAttribute(Attributes.ATTACK_DAMAGE) != null)
            tag.putDouble("AttackDamage", mob.getAttributeValue(Attributes.ATTACK_DAMAGE));

        if (mob.isTamed()) tag.putBoolean("Tamed", mob.isTamed());

        if (mob.getOwner() != null && mob.getOwnerUUID() != null) {
            tag.putString("Owner", mob.getOwner().getName().getString());
            tag.putUUID("OwnerUUID", mob.getOwnerUUID());
        } else if (mob.getOwnerUUID() != null) {
            tag.putString("Owner", "Unknown");
            tag.putUUID("OwnerUUID", mob.getOwnerUUID());
        }

        if (mob.getGardener() != null && mob.getGardenerUUID() != null) {
            tag.putString("Gardener", mob.getGardener().getName().getString());
            tag.putUUID("GardenerUUID", mob.getGardenerUUID());
        } else if (mob.getGardenerUUID() != null) {
            tag.putString("Gardener", "Unknown");
            tag.putUUID("GardenerUUID", mob.getGardenerUUID());
        }

//        if (mob.isPersistentPlant()) tag.putBoolean("PersistentPlant", mob.isPersistentPlant());
//        if (mob.isCaffeinated()) tag.putBoolean("Caffeinated", mob.isCaffeinated());
//        tag.putFloat("Morale", mob.getMorale());
//        if (mob.isRooted()) tag.putBoolean("IsRooted", mob.isRooted());
//        tag.putString("Personality1", mob.getPersonality());
    }

    static void loadDefaultDataFromBucketTag(AbstractPlant mob, CompoundTag tag) {
        if (tag.contains("NoAI")) mob.setNoAi(tag.getBoolean("NoAI"));
        if (tag.contains("Silent")) mob.setSilent(tag.getBoolean("Silent"));
        if (tag.contains("NoGravity")) mob.setNoGravity(tag.getBoolean("NoGravity"));
        if (tag.contains("Glowing")) mob.setGlowingTag(tag.getBoolean("Glowing"));
        if (tag.contains("Invulnerable")) mob.setInvulnerable(tag.getBoolean("Invulnerable"));
        if (tag.contains("MaxHealth", 99)) mob.getAttribute(Attributes.MAX_HEALTH).setBaseValue(tag.getFloat("MaxHealth"));
        if (tag.contains("Health", 99)) mob.setHealth(tag.getFloat("Health"));

        if (tag.contains("AttackDamage", 99)) mob.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(tag.getFloat("AttackDamage"));

        if (tag.contains("Tamed")) mob.setTame(tag.getBoolean("Tamed"));

        if (tag.contains("Owner")) mob.setOwnerUUID(tag.getUUID("Owner"));
        if (tag.contains("Gardener")) mob.setGardenerUUID(tag.getUUID("Gardener"));
//        if (tag.contains("PersistentPlant")) mob.setPersistentPlant(tag.getBoolean("PersistentPlant"));
//        if (tag.contains("Caffeinated")) mob.setCaffeinated(tag.getBoolean("Caffeinated"));
//        if (tag.contains("Morale")) mob.setMorale(tag.getFloat("Morale"));
//        if (tag.contains("IsRooted")) mob.setRooted(tag.getBoolean("IsRooted"));
//        if (tag.contains("Personality")) {
//            Personality.setPersonality(mob, tag.getInt("Personality"));
//        }
//        if (tag.contains("Personality1")) mob.setPersonality(tag.getString("Personality1"));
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
