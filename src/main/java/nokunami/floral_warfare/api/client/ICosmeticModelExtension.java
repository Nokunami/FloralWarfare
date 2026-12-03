package nokunami.floral_warfare.api.client;

import net.minecraft.client.model.Model;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.client.FWClientHooks;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.common.item.PlantCosmeticItem;
import org.jetbrains.annotations.NotNull;

public interface ICosmeticModelExtension {

    ICosmeticModelExtension DEFAULT = new ICosmeticModelExtension() { };

    static ICosmeticModelExtension of(ItemStack stack) { return of((PlantCosmeticItem) stack.getItem()); }

    static ICosmeticModelExtension of(PlantCosmeticItem item) {
        return item.getCosmeticRenderProperties() instanceof ICosmeticModelExtension e ? e : DEFAULT;
    }

    /**
     * Queries the humanoid armor model for this item when it's equipped.
     *
     * @param livingEntity  The entity wearing the armor
     * @param itemStack     The item stack
     * @param equipmentSlot The slot the item is in
     * @param original      The original armor model. Will have attributes set.
     * @return A HumanoidModel to be rendered. Relevant properties are to be copied over by the caller.
     * @see #getGenericCosmeticModel(LivingEntity, ItemStack, EquipmentSlot, FWHierarchicalModel)
     */
    @NotNull
    default FWHierarchicalModel<?> getModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, FWHierarchicalModel<?> original) {
        return original;
    }

    /**
     * Queries the armor model for this item when it's equipped. Useful in place of
     * {@link #getModel(LivingEntity, ItemStack, EquipmentSlot, FWHierarchicalModel)} for wrapping the original
     * model or returning anything non-standard.
     * <p>
     * If you override this method you are responsible for copying any properties you care about from the original model.
     *
     * @param livingEntity  The entity wearing the armor
     * @param itemStack     The item stack
     * @param equipmentSlot The slot the item is in
     * @param original      The original armor model. Will have attributes set.
     * @return A Model to be rendered. Relevant properties must be copied over manually.
     * @see #getModel(LivingEntity, ItemStack, EquipmentSlot, FWHierarchicalModel)
     */
    @NotNull
    default Model getGenericCosmeticModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, FWHierarchicalModel<?> original) {
        FWHierarchicalModel<?> replacement = getModel(livingEntity, itemStack, equipmentSlot, original);
        if (replacement != original) {
            FWClientHooks.copyFWModelProperties(original, replacement);
            return replacement;
        }
        return original;
    }
}