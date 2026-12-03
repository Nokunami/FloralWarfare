package nokunami.floral_warfare.common.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.sprout.AbstractSprout;
import nokunami.floral_warfare.common.inventory.tooltip.SeedPacketTooltip;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SproutItem extends SeedPacketItem {

    public SproutItem(Supplier<? extends EntityType<? extends AbstractSprout>> plantType) { super(plantType, new Properties()); }

    @Override public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltip, @NotNull TooltipFlag isAdvanced) { }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
        return InteractionResultHolder.pass(player.getItemInHand(hand));
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        var level = context.getLevel();
        if (!(level instanceof ServerLevel)) return InteractionResult.SUCCESS;
        else {
            var player = context.getPlayer();
            var itemStack = context.getItemInHand();
            var blockPos = context.getClickedPos();
            var state = level.getBlockState(blockPos);
            if (state.getBlock() instanceof AbstractPotBlock pot)
                return plantOnPot(pot.getInteractions(), level, player, itemStack, blockPos);
            else {
                if (player != null) return plantingFailed(player, 3);
                return InteractionResult.PASS;
            }
        }
    }

    @Override
    public @NotNull Optional<TooltipComponent> getTooltipImage(@NotNull ItemStack stack) {
        var s = ResourceLocation.parse(getPlantId(stack));
        var plant = ForgeRegistries.ENTITY_TYPES.getValue(s);
        return stack.getOrCreateTag().contains("ModifiedPacket") ? Optional.of(new SeedPacketTooltip(plant, stack)) : Optional.empty();
    }

    public static void setPlantId(ItemStack stack, String plantId) {
        var tag = stack.getOrCreateTag();
        tag.putString("PlantId", plantId);
    }
    public static String getPlantId(ItemStack stack) {
        var tag = stack.getOrCreateTag();
        var data = tag.getCompound("EmbeddedPlantData");
        return data.getString("PlantId");
    }

    public static <T extends AbstractPlant> void setDataToSproutOnDeath(T plant, ItemStack stack) {
        var sproutTag = stack.getOrCreateTag();
        var tag = new CompoundTag();
        sproutTag.putBoolean("ModifiedPacket", true);
        plant.saveToPacketTag(null, tag, plant.isTamed(), plant.isPlantBaby());
        if (plant.hasCustomName())
            stack.setHoverName(plant.getCustomName());
        if (plant.getEncodeId() != null)
            tag.putString("PlantId", plant.getEncodeId());
        tag.putFloat("Health", 1);
        tag.putInt("PlantAge", 6000);
        tag.putBoolean("IsBaby", true);
        tag.putInt("SwoonTime", 2400);
        tag.putBoolean("IsPlantAlive", true);
        sproutTag.put("EmbeddedPlantData", tag);
        if (plant.getOwnerUUID() != null) sproutTag.putUUID("TargetUUID", plant.getOwnerUUID());
    }

    public static <T extends AbstractSprout> void setDataToSprout(T plant, ItemStack stack) {
        var sproutTag = stack.getOrCreateTag();
        var tag = new CompoundTag();
        sproutTag.putBoolean("ModifiedPacket", true);
        plant.saveToPacketTag(null, tag, plant.isTamed(), plant.isPlantBaby());
        if (plant.hasCustomName())
            stack.setHoverName(plant.getCustomName());
        var embedded = plant.getEmbeddedPlantData();
        if (embedded != null) sproutTag.put("EmbeddedPlantData", embedded);
    }

    @Override
    public  <F extends Entity> Consumer<F> getConsumer(ServerLevel level, ItemStack stack, Player player) {
        return EntityType.<F>createDefaultStackConfig(level, stack, player).andThen(mob -> {
            mob.setYRot(player.getYHeadRot());
            mob.setYHeadRot(player.getYHeadRot());
            mob.setYBodyRot(player.getYHeadRot());
            if (mob instanceof AbstractSprout sprout) {
//                var tag = stack.getOrCreateTag();
//                var data = (CompoundTag) tag.get("EmbeddedPlantData");
//                if (data != null) {
//                    var plantId = data.getString("PlantId");
//                    sprout.setPlantTypeId(plantId);
//                    sprout.setEmbeddedPlantData(data);
//                }
//                else sprout.setGardenerUUID(player.getUUID());

                var tag = stack.getOrCreateTag();
                var data = (CompoundTag) tag.get("EmbeddedPlantData");
                if (data != null) {
                    var plantId = data.getString("PlantId");
                    sprout.setPlantTypeId(plantId);
                    sprout.setEmbeddedPlantData(data);
                }

                if (data != null && data.hasUUID("Gardener")) {
                    sprout.setGardenerUUID(data.getUUID("Gardener"));
                } else
                    sprout.setGardenerUUID(player.getUUID());
            }
        });
    }
}
