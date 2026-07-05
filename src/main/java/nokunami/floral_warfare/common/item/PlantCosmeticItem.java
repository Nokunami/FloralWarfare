package nokunami.floral_warfare.common.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.FloralWarfare;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class PlantCosmeticItem extends Item implements Equipable {
//    private final PlantCosmeticType type;
    private final Supplier<? extends EntityType<?>> plant;
    private final EquipmentSlot slot;

    public PlantCosmeticItem(Supplier<? extends EntityType<?>> cosmeticType) { this(cosmeticType, EquipmentSlot.HEAD, new Properties()); }

    public PlantCosmeticItem(Supplier<? extends EntityType<?>> cosmeticType, EquipmentSlot equipmentSlot) { this(cosmeticType, equipmentSlot, new Properties()); }

    public PlantCosmeticItem(Supplier<? extends EntityType<?>> cosmeticType, EquipmentSlot equipmentSlot, Properties properties) {
        super(properties);
        plant = cosmeticType;
        slot = equipmentSlot;
    }

    public EntityType<?> getType() { return plant.get(); }

    @Override
    public void initializeClient(@NotNull Consumer<IClientItemExtensions> consumer) {
        consumer.accept((IClientItemExtensions) FloralWarfare.PROXY.getCustomItemRenderer());
    }

//    @Override
//    public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity target, @NotNull InteractionHand hand) {
//        if (target instanceof AbstractPlant plant) {
//            boolean same = plant.plantProperties().cosmeticType() == type;
//            boolean empty = plant.getItemBySlot(EquipmentSlot.HEAD).isEmpty();
//            if (same && empty) {
//                plant.equipItemIfPossible(stack);
//                return InteractionResult.SUCCESS;
//            }
//        }
//        return super.interactLivingEntity(stack, player, target, hand);
//    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, List<Component> tooltips, @NotNull TooltipFlag isAdvanced) {
        tooltips.add(Component.translatableWithFallback(FWIdentifiers.ItemDescriptions.plantCosmetic, "Cosmetic Type: %s", getType().getDescription()));
        super.appendHoverText(stack, level, tooltips, isAdvanced);
    }

    @Override public @NotNull EquipmentSlot getEquipmentSlot() { return slot; }
}