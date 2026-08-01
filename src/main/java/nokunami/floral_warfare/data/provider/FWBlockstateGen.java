package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.data.provider.FWItemModelGen.genModel;

public class FWBlockstateGen extends BlockStateProvider {

    public FWBlockstateGen(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
//        simpleBlock(FWBlocks.GARDEN_POT.get(), pot("garden_pot", id("block/garden_pot")));
//        simpleBlock(FWBlocks.DIRT_GARDEN_POT.get(), pot("dirt_garden_pot", id("block/water_garden_pot")));
//        simpleBlock(FWBlocks.WATER_GARDEN_POT.get(), pot("water_garden_pot", mcLoc("water_still")));
        pot(FWBlocks.GARDEN_POT);
//        simpleBlockItem(FWBlocks.GARDEN_POT.get(), emptyPot(blockName(FWBlocks.GARDEN_POT)));
//        itemModels().withExistingParent(itemName(FWItems.GARDEN_POT), genModel);
        generatedItem(FWItems.GARDEN_POT);
        pot(FWBlocks.DIRT_GARDEN_POT, FloralWarfare.fwId("block/dirt_pot"));
        pot(FWBlocks.WATER_GARDEN_POT, mcLoc("block/water_still"));
//        simpleBlock(FWBlocks.ZEN_BEACON.get());
        justParticle(FWBlocks.ZEN_BEACON);
        builtinModel(FWBlocks.ZEN_BEACON);
    }

    public String itemName(Supplier<? extends Item> item) { return ForgeRegistries.ITEMS.getKey(item.get()).getPath(); }
    public String itemNamePath(Supplier<? extends Item> item) { return "item/" + ForgeRegistries.ITEMS.getKey(item.get()).getPath(); }
    public String blockName(Supplier<? extends Block> block) { return ForgeRegistries.BLOCKS.getKey(block.get()).getPath(); }

    public void builtinModel(Supplier<? extends Block> block) {
        itemModels().getBuilder(blockName(block)).parent(new ModelFile.UncheckedModelFile("builtin/entity"));
    }
    public void blockParentModel(Supplier<? extends Block> block) {
        itemModels().getBuilder(blockName(block)).parent(new ModelFile.UncheckedModelFile("builtin/entity"));
    }

    public void justParticle(Supplier<? extends Block> block) {
        justParticle(block, FloralWarfare.fwId("block/" + blockName(block)), FloralWarfare.fwId("block/" + blockName(block) + "_particle"));
    }
    public void justParticle(Supplier<? extends Block> block, ResourceLocation particle) {
        justParticle(block, FloralWarfare.fwId("block/" + blockName(block)), particle);
    }
    public void justParticle(Supplier<? extends Block> block, ResourceLocation blockModel, ResourceLocation particle) {
        justParticle(block, blockModel.toString(), particle.toString());
    }
    public void justParticle(Supplier<? extends Block> block, String blockModel, String particle) {
//        itemModels().getBuilder(blockName(block))
////                .parent(new ModelFile.UncheckedModelFile("builtin/entity"))
//                .texture("particle", particle)
//        ;
        getVariantBuilder(block.get()).partialState().setModels(new ConfiguredModel(new ModelFile.UncheckedModelFile(blockModel)));
        models().getBuilder(blockName(block)).texture("particle", particle);
    }

    public void pot(Supplier<? extends Block> block) {
        simpleBlock(block.get(), emptyPot(blockName(block)));
    }
    public void pot(Supplier<? extends Block> block, ResourceLocation content) {
        simpleBlock(block.get(), contentPot(blockName(block), content));
    }

    public ModelFile emptyPot(String name) {
        return models().withExistingParent(name, FloralWarfare.fwId("template_garden_pot"))
                .texture("particle", FloralWarfare.fwId("block/garden_pot_particle"))
                .texture("bottom", FloralWarfare.fwId("block/garden_pot_bottom"))
                .texture("inside", FloralWarfare.fwId("block/garden_pot_inner"))
                .texture("side", FloralWarfare.fwId("block/garden_pot_side"))
                .texture("top", FloralWarfare.fwId("block/garden_pot_top"));
    }

    public ModelFile contentPot(String name, ResourceLocation texture) {
        return models().withExistingParent(name, FloralWarfare.fwId("template_content_garden_pot"))
                .texture("particle", FloralWarfare.fwId("block/garden_pot_particle"))
                .texture("bottom", FloralWarfare.fwId("block/garden_pot_bottom"))
                .texture("inside", FloralWarfare.fwId("block/garden_pot_inner"))
                .texture("side", FloralWarfare.fwId("block/garden_pot_side"))
                .texture("top", FloralWarfare.fwId("block/garden_pot_top"))
                .texture("content", texture);
    }

    public ItemModelBuilder generatedItem(Supplier<? extends Item> item) {
        return generatedItem(item, itemNamePath(item));
    }

    public ItemModelBuilder generatedItem(Supplier<? extends Item> item, String layer0) {
        return itemModels().withExistingParent(itemName(item), genModel)
                .texture("layer0", layer0);
    }
}