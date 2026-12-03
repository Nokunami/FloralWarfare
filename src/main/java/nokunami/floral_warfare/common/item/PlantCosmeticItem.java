package nokunami.floral_warfare.common.item;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLLoader;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.client.ICosmeticModelExtension;
import nokunami.floral_warfare.ids.ItemDesc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class PlantCosmeticItem extends Item implements Equipable, ICosmeticModelExtension {
//    private final PlantCosmeticType type;
//    private final Supplier<? extends EntityType<?>> plant;
    private final List<Supplier<? extends EntityType<?>>> plantList = new ArrayList<>();
    private final EquipmentSlot slot;

//    @SafeVarargs
//    public PlantCosmeticItem(Supplier<? extends EntityType<?>>... cosmeticType) { this(EquipmentSlot.HEAD, new Properties(), cosmeticType); }
//
//    @SafeVarargs
//    public PlantCosmeticItem(EquipmentSlot equipmentSlot, Supplier<? extends EntityType<?>>... cosmeticType) { this(equipmentSlot, new Properties(), cosmeticType); }
//
//    @SafeVarargs
//    public PlantCosmeticItem(EquipmentSlot equipmentSlot, Properties properties, Supplier<? extends EntityType<?>>... cosmeticType) {
    public PlantCosmeticItem(EquipmentSlot equipmentSlot, Properties properties, Supplier<? extends EntityType<?>> cosmeticType) {
        super(properties);
//        plant = cosmeticType;
//        plantList.addAll(Arrays.asList(cosmeticType));
        plantList.add(cosmeticType);
        slot = equipmentSlot;
        initClient();
    }

    public List<Supplier<? extends EntityType<?>>> getTypesSupplier() { return plantList; }
    public List<? extends EntityType<?>> getTypes() {
        return ImmutableList.copyOf(plantList.stream().map(Supplier::get).collect(Collectors.toSet()));
    }

    public String sub() {
        if (!getTypes().isEmpty()) {
            var s = "";
            s = BuiltInRegistries.ENTITY_TYPE.getKey(getTypes().get(0)).getPath();
            return s;
        }
        return "";
    }

    public ResourceLocation texturePath(ItemStack stack, boolean dyeable) {
        return fwId(getCreatorModId(stack), "textures/entity/cosmetics/" + sub() + "/" + stack.getItem() + (dyeable ? "_overlay" : "") + ".png");
    }

    @Override
    public void initializeClient(@NotNull Consumer<IClientItemExtensions> consumer) {
        consumer.accept((IClientItemExtensions) FloralWarfare.PROXY.getCustomItemRenderer());
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, @NotNull List<Component> tooltips, @NotNull TooltipFlag isAdvanced) {
        getTypes().forEach(typeSup -> tooltips.add(Component.translatable(ItemDesc.plantCosmetic.id(), typeSup.getDescription())));
        super.appendHoverText(stack, level, tooltips, isAdvanced);
    }

    @Override public @NotNull EquipmentSlot getEquipmentSlot() { return slot; }

    public boolean isEquipable(LivingEntity entity) {
        if (!entity.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) return false;
        if (plantList != null) {
            return getTypes().contains(entity.getType());
        }
        return false;
    }

    // FORGE START
    private Object renderCosmeticProperties;

    /*
       DO NOT CALL, IT WILL DISAPPEAR IN THE FUTURE
       Call RenderProperties.get instead
     */
    public Object getCosmeticRenderProperties() { return renderCosmeticProperties; }

    private void initClient() {
        // Minecraft instance isn't available in datagen, so don't call initializeClient if in datagen
        if (FMLEnvironment.dist == Dist.CLIENT && !FMLLoader.getLaunchHandler().isData()) {
            modelInit(properties -> {
                if (properties == this) throw new IllegalStateException("Don't extend IAutomatonCosmeticModel in your item, use an anonymous class instead.");
                renderCosmeticProperties = properties;
            });
        }
    }

    public void modelInit(Consumer<ICosmeticModelExtension> consumer) {
        consumer.accept((ICosmeticModelExtension) FloralWarfare.PROXY.getPlantCosmetic());
    }
}