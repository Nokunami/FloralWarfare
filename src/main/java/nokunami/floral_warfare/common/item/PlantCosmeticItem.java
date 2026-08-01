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
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.FloralWarfare;
import org.apache.commons.compress.utils.Lists;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class PlantCosmeticItem extends Item implements Equipable {
//    private final PlantCosmeticType type;
//    private final Supplier<? extends EntityType<?>> plant;
    private final List<Supplier<? extends EntityType<?>>> plantList = Lists.newArrayList();
    private final EquipmentSlot slot;

    @SafeVarargs
    public PlantCosmeticItem(Supplier<? extends EntityType<?>>... cosmeticType) { this(EquipmentSlot.HEAD, new Properties(), cosmeticType); }

    @SafeVarargs
    public PlantCosmeticItem(EquipmentSlot equipmentSlot, Supplier<? extends EntityType<?>>... cosmeticType) { this(equipmentSlot, new Properties(), cosmeticType); }

    @SafeVarargs
    public PlantCosmeticItem(EquipmentSlot equipmentSlot, Properties properties, Supplier<? extends EntityType<?>>... cosmeticType) {
        super(properties);
//        plant = cosmeticType;
        plantList.addAll(Arrays.asList(cosmeticType));
        slot = equipmentSlot;
    }

    public List<Supplier<? extends EntityType<?>>> getTypes() { return plantList; }

    @Override
    public void initializeClient(@NotNull Consumer<IClientItemExtensions> consumer) {
        consumer.accept((IClientItemExtensions) FloralWarfare.PROXY.getCustomItemRenderer());
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltips, @NotNull TooltipFlag isAdvanced) {
//        tooltips.add(Component.translatableWithFallback(FWIds.ItemDescriptions.plantCosmetic, "Cosmetic Type: %s", getTypes().getDescription()));
        getTypes().forEach(typeSup -> tooltips.add(Component.translatableWithFallback(FWIds.ItemDescriptions.plantCosmetic, "Cosmetic Type: %s", typeSup.get().getDescription())));
        super.appendHoverText(stack, level, tooltips, isAdvanced);
    }

    @Override public @NotNull EquipmentSlot getEquipmentSlot() { return slot; }
}