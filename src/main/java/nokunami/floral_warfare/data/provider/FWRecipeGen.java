package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class FWRecipeGen extends RecipeProvider {

    public FWRecipeGen(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> recipe) {
//        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FWItems.SEED_PACKET.get())
//                .define('e', Items.PAPER)
//                .define('i', Items.IRON_NUGGET)
//                .pattern("ii")
//                .pattern("ee")
//                .pattern("ee")
//                .unlockedBy("seed_packet", has(FWItems.SEED_PACKET.get()))
//                .save(recipe);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FWItems.SUN_BOMB.get())
                .define('B', Items.GLASS_BOTTLE)
                .define('#', FWItems.RADIANT_SUN.get())
                .pattern("#B#")
                .pattern("###")
                .pattern(" # ")
                .unlockedBy("sun_bomb", has(FWItems.RADIANT_SUN.get()))
                .save(recipe);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FWItems.ICY_SUN_BOMB.get())
                .define('B', Items.GLASS_BOTTLE)
                .define('#', FWItems.RADIANT_SUN.get())
                .define('I', Items.PACKED_ICE)
                .pattern("#B#")
                .pattern("###")
                .pattern("I#I")
                .unlockedBy("icy_sun_bomb", has(FWItems.SUN_BOMB.get()))
                .save(recipe);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FWItems.ZAPPY_SUN_BOMB.get())
                .define('B', Items.GLASS_BOTTLE)
                .define('#', FWItems.RADIANT_SUN.get())
                .define('I', Items.COPPER_BLOCK)
                .pattern("#B#")
                .pattern("###")
                .pattern("I#I")
                .unlockedBy("zappy_sun_bomb", has(FWItems.SUN_BOMB.get()))
                .save(recipe);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, FWItems.GARDEN_POT.get())
                .define('B', Items.BRICK)
                .define('#', FWItems.SUN.get())
                .pattern("B#B")
                .pattern("BBB")
                .unlockedBy("garden_pot", has(FWItems.GARDEN_POT.get()))
                .save(recipe);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FWItems.SUN_POUCH.get())
                .requires(FWItems.SUN.get(), 1)
                .requires(Items.STRING, 1)
                .requires(Items.LEATHER, 1)
                .unlockedBy("sun_pouch", has(FWItems.SUN.get()))
                .save(recipe);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FWItems.FERTILIZER.get())
                .requires(FWItems.SUN.get(), 1)
                .requires(Items.BONE_BLOCK, 1)
                .requires(Items.PAPER, 1)
                .unlockedBy("bone", has(FWItems.SUN.get()))
                .save(recipe);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FWItems.ALMANAC.get())
                .requires(FWItems.SUN.get(), 1)
                .requires(Items.BOOK, 1)
                .unlockedBy("book", has(Items.BOOK))
                .save(recipe);

//        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, FWItems.WATERING_CAN.get())
//                .requires(Items.DIAMOND_BLOCK, 1)
//                .unlockedBy("watering_can", has(Items.DIAMOND))
//                .save(recipe);
    }
}
