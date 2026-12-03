package nokunami.floral_warfare.api.common;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.UsernameCache;
import nokunami.floral_warfare.api.common.plantTypes.IUpgradePlant;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import static net.minecraft.world.entity.EquipmentSlot.*;

public interface Packetable {

    void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby);

    void loadFromPacketTag(CompoundTag tag);

//    default SoundEvent getPickupSound() {
//        return FWSounds.SHOVELING.get();
//    }

    int getSunCost();
    int getPacketCooldown();

    static void saveDefaultDataToPacketTag(AbstractPlant plant, ItemStack packet, CompoundTag tag) {
        boolean isTamed = plant.isTamed();
        boolean isBaby = plant.isPlantBaby();
        boolean isUpgrade = plant instanceof IUpgradePlant;
        boolean grown = plant.getGardenerUUID() != null;

        ListTag listtag = new ListTag();
        for(ItemStack itemstack : plant.getArmorSlots()) {
            CompoundTag compoundtag = new CompoundTag();
            if (!itemstack.isEmpty())
                itemstack.save(compoundtag);
            listtag.add(compoundtag);
        }
        tag.put("ArmorItems", listtag);

        if (isTamed || isBaby || isUpgrade || grown) tag.putBoolean("ModifiedPacket", true);
        //Defaults
        if (isTamed) {
            if (plant.hasCustomName() && packet != null) packet.setHoverName(plant.getCustomName());
            if (plant.isNoAi()) tag.putBoolean("NoAI", plant.isNoAi());
            if (plant.isSilent()) tag.putBoolean("Silent", plant.isSilent());
            if (plant.isNoGravity()) tag.putBoolean("NoGravity", plant.isNoGravity());
            if (plant.hasGlowingTag()) tag.putBoolean("Glowing", plant.hasGlowingTag());
            if (plant.isInvulnerable()) tag.putBoolean("Invulnerable", plant.isInvulnerable());
            tag.putFloat("MaxHealth", plant.getMaxHealth());
            if (plant.getAttribute(Attributes.ATTACK_DAMAGE) != null)
                tag.putDouble("AttackDamage", plant.getAttributeValue(Attributes.ATTACK_DAMAGE));
            if (plant.getAttribute(Attributes.ATTACK_SPEED) != null)
                tag.putDouble("AttackSpeed", plant.getAttributeValue(Attributes.ATTACK_SPEED));

            if (!plant.getActiveEffects().isEmpty()) {
                ListTag effectsList = new ListTag();
                for(MobEffectInstance mobeffectinstance : plant.getActiveEffects())
                    effectsList.add(mobeffectinstance.save(new CompoundTag()));
                tag.put("ActiveEffects", effectsList);
            }
            tag.putInt("ExpPoints", plant.getExp());
        }
        if (isTamed || plant.getHealth() < plant.getMaxHealth()) tag.putFloat("Health", plant.getHealth());

        //Plant Defaults
        if (isTamed) tag.putBoolean("Tamed", true);
        if (plant.getOwnerUUID() != null) {
//            tag.putString("OwnerName", plant.getOwner() != null ? plant.getOwner().getName().getString() : "Unknown");
            var name = UsernameCache.getLastKnownUsername(plant.getOwnerUUID());
            tag.putString("OwnerName", name != null ? name : "Unknown");
            tag.putUUID("Owner", plant.getOwnerUUID());
        }
        if (grown) {
//            tag.putString("GardenerName", plant.getGardener() != null ? plant.getGardener().getName().getString() : "Unknown");
            var name = UsernameCache.getLastKnownUsername(plant.getGardenerUUID());
            tag.putString("GardenerName", name != null ? name : "Unknown");
            tag.putUUID("Gardener", plant.getGardenerUUID());
        }
        if (isBaby) tag.putBoolean("IsBaby", plant.isPlantBaby());
        if (plant.getAge() != 0) tag.putInt("PlantAge", plant.getAge());
        if (plant.isAgeLocked()) tag.putBoolean("AgeLock", plant.isAgeLocked());
        if (!plant.isPlantAlive()) {
            tag.putInt("SwoonTime", plant.getSwoonTime());
            tag.putBoolean("IsPlantAlive", false);
        }
        if (plant.getMitosisCooldown() > 0) tag.putInt("MitosisCooldown", plant.getMitosisCooldown());
    }

    static void loadDefaultDataFromBucketTag(AbstractPlant plant, CompoundTag tag) {

        if (tag.contains("ArmorItems", 9)) {
            ListTag listtag = tag.getList("ArmorItems", 10);
            EquipmentSlot[] slots = { FEET, LEGS, CHEST, HEAD };
            for (int i = 0; i < listtag.size(); ++i)
                plant.setItemSlot(slots[i], ItemStack.of(listtag.getCompound(i)));
        }

        //Defaults
        if (tag.contains("NoAI")) plant.setNoAi(tag.getBoolean("NoAI"));
        if (tag.contains("Silent")) plant.setSilent(tag.getBoolean("Silent"));
        if (tag.contains("NoGravity")) plant.setNoGravity(tag.getBoolean("NoGravity"));
        if (tag.contains("Glowing")) plant.setGlowingTag(tag.getBoolean("Glowing"));
        if (tag.contains("Invulnerable")) plant.setInvulnerable(tag.getBoolean("Invulnerable"));
        if (tag.contains("MaxHealth", 99)) {
            attributeUtil(plant, Attributes.MAX_HEALTH).modify(tag.getFloat("MaxHealth"));
            if (tag.contains("Tamed"))
                plant.setHealth(tag.getFloat("MaxHealth"));
        }
        if (tag.contains("Health", 99) && !tag.contains("Tamed")) plant.setHealth(tag.getFloat("MaxHealth"));
        if (tag.contains("AttackDamage", 99)) attributeUtil(plant, Attributes.ATTACK_DAMAGE).modify(tag.getFloat("AttackDamage"));
        if (tag.contains("AttackSpeed", 99)) attributeUtil(plant, Attributes.ATTACK_SPEED).modify(tag.getFloat("AttackSpeed"));

        if (tag.contains("ActiveEffects", 9)) {
            ListTag listtag = tag.getList("ActiveEffects", 10);

            for(int i = 0; i < listtag.size(); ++i) {
                CompoundTag compoundtag = listtag.getCompound(i);
                MobEffectInstance mobeffectinstance = MobEffectInstance.load(compoundtag);
                if (mobeffectinstance != null) {
                    plant.addEffect(mobeffectinstance);
                }
            }
        }

        //Plant Defaults
        if (tag.contains("Tamed")) plant.setTame(true);
        plant.setRooted(false);

        if (tag.contains("Owner")) plant.setOwnerUUID(tag.getUUID("Owner"));
        if (tag.contains("Gardener")) plant.setGardenerUUID(tag.getUUID("Gardener"));

        if (tag.contains("PlantAge")) plant.setAge(tag.getInt("PlantAge"));
        if (tag.contains("IsBaby")) plant.setPlantBaby(tag.getBoolean("IsBaby"));
        if (tag.contains("AgeLock")) plant.setAgeLock(tag.getBoolean("AgeLock"));
        if (tag.contains("SwoonTime")) plant.setSwoonTime(tag.getInt("SwoonTime"));
        if (tag.contains("IsPlantAlive")) plant.setPlantAlive(tag.getBoolean("IsPlantAlive"));
        if (tag.contains("ExpPoints")) plant.setExp(tag.getInt("ExpPoints"));
        if (tag.contains("MitosisCooldown")) plant.setMitosisCooldown(tag.getInt("MitosisCooldown"));
    }

//    static <T extends BasePlant & Packetable> Optional<InteractionResult> packetPlantPickup(Player player, InteractionHand hand, T plant) {
//        ItemStack itemstack = player.getItemInHand(hand);
//        if (itemstack.getItem() == FWItems.SEED_PACKET.get() && plant.isPlantAlive()) {
//            plant.playSound(plant.getPickupSound(), 0.5F, 1);
//            ItemStack itemStack = plant.getPickedResult(null);
//            plant.saveToPacketTag(itemStack);
//            ItemStack filledResult = ItemUtils.createFilledResult(itemstack, player, itemStack, false);
//            player.setItemInHand(hand, filledResult);
//            Level level = plant.level();
//            if (!level.isClientSide) {
//                FWCriteriaTriggers.PACKET_PLANT.trigger((ServerPlayer) player, itemStack);
//            }
//
//            plant.discard();
//            return Optional.of(InteractionResult.sidedSuccess(level.isClientSide));
//        } else {
//            return Optional.empty();
//        }
//    }
}