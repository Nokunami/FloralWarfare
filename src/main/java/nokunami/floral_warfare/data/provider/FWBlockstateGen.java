package nokunami.floral_warfare.data.provider;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.data.PackOutput;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.block.MitoFloraBlock;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Function;
import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.common.registries.FWBlocks.AGED_BRICKS;
import static nokunami.floral_warfare.data.provider.FWItemModelGen.genModel;

public class FWBlockstateGen extends BlockStateProvider {

    public FWBlockstateGen(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        pot(FWBlocks.GARDEN_POT);
        generatedItem(FWItems.GARDEN_POT);
        pot(FWBlocks.DIRT_GARDEN_POT, fwId("block/dirt_pot"));
        pot(FWBlocks.WATER_GARDEN_POT, mcLoc("block/water_still"));
        justParticle(FWBlocks.ZEN_BEACON);
        builtinModel(FWBlocks.ZEN_BEACON);
        simpleBlock(AGED_BRICKS);
        stairsBlock(FWBlocks.AGED_BRICK_STAIRS.get(), blockTexture(AGED_BRICKS.get()));
        slabBlock(FWBlocks.AGED_BRICK_SLAB.get(), blockTexture(AGED_BRICKS.get()), blockTexture(AGED_BRICKS.get()));

        makeCrop(FWBlocks.MITO_FLORA.get(), "mito_flora_stage", "mito_flora_stage", 0, 1, 1, 2, 2, 3, 3, 4);
    }

    public String itemPath(Supplier<? extends Item> item) { return ForgeRegistries.ITEMS.getKey(item.get()).getPath(); }
    public String blockPath(Supplier<? extends Block> block) { return ForgeRegistries.BLOCKS.getKey(block.get()).getPath(); }

    public String itemName(Supplier<? extends Item> item) { return "item/" + itemPath(item); }
    public String itemName(Supplier<? extends Item> item, String loc) { return "item/" + loc + "/" + itemPath(item); }
    public String itemName(String item, String loc) { return "item/" + loc + "/" + item; }

    public String blockName(Supplier<? extends Block> block) { return "block/" + blockPath(block); }
    public String blockName(Supplier<? extends Block> block, String loc) { return "block/" + loc + "/" + blockPath(block); }
    public String blockName(String block, String loc) { return "block/" + loc + "/" + block; }

    public void simpleBlock(Supplier<? extends Block> block) {
        simpleBlock(block.get());
//        blockItem(block);
    }

    // BlockItem
    public void blockItem(Supplier<? extends Block> block) { itemModels().withExistingParent(blockName(block), modLoc(blockName(block))); }

    public void builtinModel(Supplier<? extends Block> block) {
        itemModels().getBuilder(blockName(block)).parent(new ModelFile.UncheckedModelFile("builtin/entity"));
    }
    public void blockParentModel(Supplier<? extends Block> block) {
        itemModels().getBuilder(blockName(block)).parent(new ModelFile.UncheckedModelFile("builtin/entity"));
    }

    public void justParticle(Supplier<? extends Block> block) {
        justParticle(block, fwId(blockName(block)), fwId(blockName(block) + "_particle"));
    }
    public void justParticle(Supplier<? extends Block> block, ResourceLocation particle) {
        justParticle(block, fwId("block/" + blockName(block)), particle);
    }
    public void justParticle(Supplier<? extends Block> block, ResourceLocation blockModel, ResourceLocation particle) {
        justParticle(block, blockModel.toString(), particle.toString());
    }
    public void justParticle(Supplier<? extends Block> block, String blockModel, String particle) {
        getVariantBuilder(block.get()).partialState().setModels(new ConfiguredModel(new ModelFile.UncheckedModelFile(blockModel)));
        models().getBuilder(blockName(block)).texture("particle", particle);
    }

    public void potWithItem(Supplier<? extends Block> block) {
        simpleBlock(block.get(), emptyPot(blockName(block)));
    }
    public void pot(Supplier<? extends Block> block) {
        simpleBlock(block.get(), emptyPot(blockName(block)));
    }
    public void pot(Supplier<? extends Block> block, ResourceLocation content) {
        simpleBlock(block.get(), contentPot(blockName(block), content));
    }

    public ModelFile emptyPot(String name) {
        return models().withExistingParent(name, fwId("template_garden_pot"))
                .texture("particle", fwId("block/garden_pot_particle"))
                .texture("bottom", fwId("block/garden_pot_bottom"))
                .texture("inside", fwId("block/garden_pot_inner"))
                .texture("side", fwId("block/garden_pot_side"))
                .texture("top", fwId("block/garden_pot_top"));
    }

    public ModelFile contentPot(String name, ResourceLocation texture) {
        return models().withExistingParent(name, fwId("template_content_garden_pot"))
                .texture("particle", fwId("block/garden_pot_particle"))
                .texture("bottom", fwId("block/garden_pot_bottom"))
                .texture("inside", fwId("block/garden_pot_inner"))
                .texture("side", fwId("block/garden_pot_side"))
                .texture("top", fwId("block/garden_pot_top"))
                .texture("content", texture);
    }

    public ItemModelBuilder generatedItem(Supplier<? extends Item> item) {
        return generatedItem(item, itemName(item));
    }

    public ItemModelBuilder generatedItem(Supplier<? extends Item> item, String layer0) {
        return itemModels().withExistingParent(itemName(item), genModel)
                .texture("layer0", layer0);
    }

//    private void createCropBlock(Block cropBlock, Property<Integer> ageProperty, int... ageToVisualStageMapping) {
//        if (ageProperty.getPossibleValues().size() != ageToVisualStageMapping.length) {
//            throw new IllegalArgumentException();
//        } else {
//            Int2ObjectMap<ResourceLocation> int2objectmap = new Int2ObjectOpenHashMap<>();
//            PropertyDispatch propertydispatch = PropertyDispatch.property(ageProperty).generate((integer) -> {
//                int i = ageToVisualStageMapping[integer];
//                ResourceLocation resourcelocation = int2objectmap.computeIfAbsent(i, p_176098_ -> this.createSuffixedVariant(pCropBlock, "_stage" + i, ModelTemplates.CROP, TextureMapping::crop));
//                return Variant.variant().with(VariantProperties.MODEL, resourcelocation);
//            });
//            this.createSimpleFlatItemModel(pCropBlock.asItem());
//            this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(pCropBlock).with(propertydispatch));
//        }
//    }

    public void makeCrop(CropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> cropBlockStates(state, block, modelName, textureName);
        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] cropBlockStates(BlockState state, CropBlock block, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + state.getValue(((MitoFloraBlock) block).getAgeProperty()),
                ResourceLocation.fromNamespaceAndPath(FWID, "block/" + textureName + state.getValue(((MitoFloraBlock) block).getAgeProperty())))
                .renderType("cutout"));

        return models;
    }

    public void makeCrop(CropBlock block, String modelName, String textureName, int... ageToVisualStageMapping) {
        Function<BlockState, ConfiguredModel[]> function = state -> cropBlockStates(state, block, modelName, textureName, ageToVisualStageMapping);
        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] cropBlockStates(BlockState state, CropBlock block, String modelName, String textureName, int... ageToVisualStageMapping) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        int i = ageToVisualStageMapping[state.getValue(((MitoFloraBlock) block).getAgeProperty())];
        models[0] = new ConfiguredModel(models().crop(modelName + i,
                ResourceLocation.fromNamespaceAndPath(FWID, "block/" + textureName + i))
                .renderType("cutout"));

        return models;
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}