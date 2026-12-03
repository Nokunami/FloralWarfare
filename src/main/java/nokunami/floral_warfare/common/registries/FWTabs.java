package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.ids.TabIds;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWTabs {
    public static final DeferredRegister<CreativeModeTab> TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FWID);

    public static final RegistryObject<CreativeModeTab> FW_PLANT_ITEMS_TAB = TAB.register(TabIds.plantItemsID,
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.GARDENING_SHOVEL.get()))
                    .title(Component.translatable(TabIds.plantItemsLang.id()))
                    .displayItems((parameters, output) -> {
                        FWItems.ITEM.getEntries().stream().map(RegistryObject::get).forEach(output::accept);
//                        output.accept(FWItems.SEED_PACKET.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> FW_PLANTS_TAB = TAB.register(TabIds.plantsID,
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.SUN.get()))
                    .title(Component.translatable(TabIds.plantsLang.id()))
                    .displayItems((parameters, output) ->
                            FWItems.PlantSeedPackets.ITEM.getEntries().stream().map(RegistryObject::get)
//                                    .filter(i -> i != FWItems.SEED_PACKET.get())
                                    .forEach(output::accept)
                    )
//                    .displayItems(((parameters, output) -> {
//                        accept(output, FWItems.PlantSeedPackets.PEASHOOTER_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.SUNFLOWER_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.CHERRY_BOMB_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.WALL_NUT_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.POTATO_MINE_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.SNOW_PEA_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.CHOMPER_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.REPEATER_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.GATLING_PEA_SEED_PACKET);
//
//                        accept(output, FWItems.PlantSeedPackets.PUFF_SHROOM_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.SUN_SHROOM_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.FUME_SHROOM_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.SCAREDY_SHROOM_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.ICE_SHROOM_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.DOOM_SHROOM_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET);
//
//                        accept(output, FWItems.PlantSeedPackets.LILY_PAD_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.THREEPEATER_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
////                        accept(output, () -> Items.AIR);
////                        accept(output, () -> Items.AIR);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        output.accept(Items.AIR);
//                        output.accept(Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.TALL_NUT_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.PLANTERN_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.CACTUS_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.SPLIT_PEA_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.PUMPKIN_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.CATTAIL_SEED_PACKET);
//
//                        accept(output, FWItems.PlantSeedPackets.CABBAGE_PULT_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.KERNEL_PULT_SEED_PACKET);
////                        accept(output, () -> Items.AIR);
////                        accept(output, () -> Items.AIR);
////                        accept(output, () -> Items.AIR);
////                        accept(output, () -> Items.AIR);
//                        output.accept(Items.AIR);
//                        output.accept(Items.AIR);
//                        output.accept(Items.AIR);
//                        output.accept(Items.AIR);
//                        accept(output, FWItems.PlantSeedPackets.MELON_PULT_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.WINTER_MELON_SEED_PACKET);
//
//                        accept(output, FWItems.PlantSeedPackets.EXPLODE_O_NUT_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.FIRE_PEA_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.ELECTRO_PEA_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.SCATTER_TAIL_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.CURENDULA_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.GHOST_PEPPER_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.SNAPDRAGON_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.SHADOW_PEA_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.AMPLIFLOWER_SEED_PACKET);
//                        accept(output, FWItems.PlantSeedPackets.SOLAR_PEA_SEED_PACKET);
//                    }))
                    .build());

    public static final RegistryObject<CreativeModeTab> FW_ZOMBIE_ITEMS_TAB = TAB.register(TabIds.zombieItemsID,
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()))
                    .title(Component.translatable(TabIds.zombieItemsLang.id()))
                    .displayItems((parameters, output) -> FWItems.ZombieItems.ITEM.getEntries().stream().map(RegistryObject::get).forEach(output::accept)).build());

    public static final RegistryObject<CreativeModeTab> FW_ZOMBIES_TAB = TAB.register(TabIds.zombiesID,
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()))
                    .title(Component.translatable(TabIds.zombiesLang.id()))
                    .displayItems((parameters, output) -> FWItems.ZombiePackets.ITEM.getEntries().stream().map(RegistryObject::get).forEach(output::accept)).build());

    public static final RegistryObject<CreativeModeTab> FW_PLANT_COSMETICS = TAB.register(TabIds.plantCosmeticID,
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()))
                    .title(Component.translatable(TabIds.plantCosmeticLang.id()))
                    .displayItems((parameters, output) -> FWItems.PlantCosmetics.ITEM.getEntries().stream().map(RegistryObject::get).forEach(output::accept)).build());

    public static void accept(CreativeModeTab.Output output, Supplier<? extends Item> item) {
        output.accept(item.get());
    }

    public static void register(IEventBus eventBus) { TAB.register(eventBus); }
}
