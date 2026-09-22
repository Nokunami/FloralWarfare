package nokunami.floral_warfare.data.provider;

import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

import static nokunami.floral_warfare.common.registries.FWBlocks.*;

public class FWBlockLootTables extends BlockLootSubProvider {

    protected FWBlockLootTables() { super(Set.of(), FeatureFlags.REGISTRY.allFlags()); }

    @Override
    protected void generate() {
        add(ZEN_BEACON.get(), noDrop());
        dropSelf(GARDEN_POT.get());
        add(DIRT_GARDEN_POT.get(), createPotTable(GARDEN_POT.get(), Blocks.DIRT));
        dropOther(WATER_GARDEN_POT.get(), GARDEN_POT.get());
        dropSelf(SENTRY_POT.get());
        add(DIRT_SENTRY_POT.get(), createPotTable(SENTRY_POT.get(), Blocks.DIRT));
        dropOther(WATER_SENTRY_POT.get(), SENTRY_POT.get());

        dropSelf(AGED_BRICKS.get());
        dropSelf(AGED_BRICK_STAIRS.get());
        dropSelf(AGED_BRICK_SLAB.get());

        LootItemCondition.Builder lootitemcondition$builder = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(MITO_FLORA.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 7));

        add(MITO_FLORA.get(), createCropDrops(MITO_FLORA.get(), FWItems.MITO_FLORA.get(),
                FWItems.MITO_SEED.get(), lootitemcondition$builder));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return FWBlocks.BLOCK.getEntries().stream().map(RegistryObject::get)::iterator;
    }

    public LootTable.Builder createPotTable(ItemLike pot, ItemLike fill) {
        return LootTable.lootTable()
                .withPool(applyExplosionCondition(pot, LootPool
                        .lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(pot))))
                .withPool(applyExplosionCondition(fill, LootPool
                        .lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(fill))))
                ;
    }
}
