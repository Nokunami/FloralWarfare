package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class FWEntityTypeTagsGen extends EntityTypeTagsProvider {

    public FWEntityTypeTagsGen(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modId, @Nullable ExistingFileHelper helper) {
        super(output, provider, modId, helper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        filaMintPlants();
        reinforceMintPlants();
        bombardMintPlants();
        armaMintPlants();
        containMintPlants();
        spearMintPlants();
        pepperMintPlants();
        enchantMintPlants();
        winterMintPlants();
        appeaseMintPlants();
        ailMintPlants();
        enforceMintPlants();
        concealMintPlants();
        enlightenMintPlants();

        seedPacketInteractionTags();
        wallNutPriority();
        thawingPlants();
        solidEntity();
        aquaticPlant();
        chompTag();
        sleepTags();

        tag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES)
                .addTag(FWTags.PEPPER_MINT)
                .addTag(FWTags.THAWING_PLANTS);
    }

    private void seedPacketInteractionTags() {
        tag(FWTags.CANT_PLANT_ON)
                .add(FWEntityTypes.LILY_PAD.get())
        ;
        tag(FWTags.CANT_PLANT_AROUND)
                .add(FWEntityTypes.PUMPKIN.get())
        ;
    }
    private void wallNutPriority() {
        tag(FWTags.WALL_NUT_PRIORITY_0)
                .add(FWEntityTypes.EXPLODE_O_NUT.get())
        ;
        tag(FWTags.WALL_NUT_PRIORITY_1)
                .add(FWEntityTypes.WALL_NUT.get(), FWEntityTypes.TALL_NUT.get())
        ;
    }
    private void thawingPlants() {
        tag(FWTags.THAWING_PLANTS)
                .add(FWEntityTypes.TORCHWOOD.get())
//                .add(FWEntityTypes.SNAP_DRAGON.get())
//                .add(FWEntityTypes.HOT_POTATO.get())
//                .add(FWEntityTypes.PEPPER_PULT.get())
                .add(FWEntityTypes.FIRE_PEA.get())
//                .add(FWEntityTypes.LAVA_GUAVA.get())
//                .add(FWEntityTypes.JACK_O_LANTERN.get())
//                .add(FWEntityTypes.WASABI_WHIP.get())
//                .add(FWEntityTypes.HOT_DATE.get())
//                .add(FWEntityTypes.PYRE_VINE.get())
//                .add(FWEntityTypes.INFERNO.get())
//                .add(FWEntityTypes.METEOR_FLOWER.get())
//                .add(FWEntityTypes.BLAZE_LEAF.get())
//                .add(FWEntityTypes.FORST_BONNET.get())
        ;
    }
    private void solidEntity() {
        tag(FWTags.SOLID_ENTITY)
                .add(FWEntityTypes.WALL_NUT.get(),
                        FWEntityTypes.LILY_PAD.get(),
                        FWEntityTypes.TALL_NUT.get(),
                        FWEntityTypes.PUMPKIN.get(),
//                        FWEntityType.FLOWER_POT.get(),
                        FWEntityTypes.EXPLODE_O_NUT.get());
    }
    private void aquaticPlant() {
        tag(FWTags.AQUATIC_PLANT)
                .add(FWEntityTypes.LILY_PAD.get(),
                        FWEntityTypes.TANGLE_KELP.get(),
                        FWEntityTypes.SEA_SHROOM.get(),
                        FWEntityTypes.CATTAIL.get(),
                        FWEntityTypes.PUMP_CATTAIL.get()
                );
    }
    private void chompTag() {
        tag(FWTags.UNCHOMPABLE)
//                .add(
//                )
        ;
    }

    private void sleepTags() {
        tag(FWTags.SLEEPS_AT_DAY)
                .add(FWEntityTypes.PUFF_SHROOM.get())
                .add(FWEntityTypes.SUN_SHROOM.get())
                .add(FWEntityTypes.FUME_SHROOM.get())
                .add(FWEntityTypes.HYPNO_SHROOM.get())
                .add(FWEntityTypes.SCAREDY_SHROOM.get())
                .add(FWEntityTypes.ICE_SHROOM.get())
                .add(FWEntityTypes.DOOM_SHROOM.get())
                .add(FWEntityTypes.SEA_SHROOM.get())
                .add(FWEntityTypes.MAGNET_SHROOM.get())
                .add(FWEntityTypes.GLOOM_SHROOM.get())
        ;
        tag(FWTags.SLEEPS_AT_NIGHT)
                .add(FWEntityTypes.SUNFLOWER.get())
                .add(FWEntityTypes.TWIN_SUNFLOWER.get())
        ;
    }

    private void filaMintPlants() {
        tag(FWTags.FILA_MINT)
                .add(FWEntityTypes.ELECTRO_PEA.get())
        ;
    }
    private void reinforceMintPlants() {
        tag(FWTags.REINFORCE_MINT)
                .add(FWEntityTypes.WALL_NUT.get())
                .add(FWEntityTypes.TALL_NUT.get())
                .add(FWEntityTypes.PUMPKIN.get())
                .add(FWEntityTypes.GARLIC.get())
                .add(FWEntityTypes.UMBRELLA_LEAF.get())
        ;
    }
    private void bombardMintPlants() {
        tag(FWTags.BOMBARD_MINT)
                .add(FWEntityTypes.CHERRY_BOMB.get())
                .add(FWEntityTypes.POTATO_MINE.get())
                .add(FWEntityTypes.DOOM_SHROOM.get())
                .add(FWEntityTypes.EXPLODE_O_NUT.get())
        ;
    }
    private void armaMintPlants() {
        tag(FWTags.ARMA_MINT)
                .add(FWEntityTypes.CABBAGE_PULT.get())
                .add(FWEntityTypes.KERNEL_PULT.get())
                .add(FWEntityTypes.MELON_PULT.get())
                .add(FWEntityTypes.COB_CANNON.get())
        ;
    }
    private void containMintPlants() {
        tag(FWTags.CONTAIN_MINT)
                .add(FWEntityTypes.GRAVE_BUTSTER.get())
                .add(FWEntityTypes.LILY_PAD.get())
                .add(FWEntityTypes.BLOVER.get())
                .add(FWEntityTypes.MAGNET_SHROOM.get())
                .add(FWEntityTypes.FLOWER_POT.get())
        ;
    }
    private void spearMintPlants() {
        tag(FWTags.SPEAR_MINT)
                .add(FWEntityTypes.SPIKEWEED.get())
                .add(FWEntityTypes.CACTUS.get())
                .add(FWEntityTypes.CATTAIL.get())
                .add(FWEntityTypes.SPIKEROCK.get())
        ;
    }
    private void pepperMintPlants() {
        tag(FWTags.PEPPER_MINT)
                .add(FWEntityTypes.JALAPENO.get())
                .add(FWEntityTypes.FIRE_PEA.get())
        ;
    }
    private void enchantMintPlants() {
        tag(FWTags.ENCHANT_MINT)
                .add(FWEntityTypes.HYPNO_SHROOM.get())
                .add(FWEntityTypes.MARIGOLD.get())
                .add(FWEntityTypes.GOLD_MAGNET.get())
        ;
    }
    private void winterMintPlants() {
        tag(FWTags.WINTER_MINT)
                .add(FWEntityTypes.SNOWPEA.get())
                .add(FWEntityTypes.ICE_SHROOM.get())
                .add(FWEntityTypes.WINTER_MELON.get())
        ;
    }
    private void appeaseMintPlants() {
        tag(FWTags.APPEASE_MINT)
                .add(FWEntityTypes.PEASHOOTER.get())
                .add(FWEntityTypes.REPEATER.get())
                .add(FWEntityTypes.THREEPEATER.get())
                .add(FWEntityTypes.TORCHWOOD.get())
                .add(FWEntityTypes.SPLIT_PEA.get())
                .add(FWEntityTypes.STARFRUIT.get())
                .add(FWEntityTypes.GATLING_PEA.get())
        ;
    }
    private void ailMintPlants() {
        tag(FWTags.AIL_MINT)
                .add(FWEntityTypes.PUFF_SHROOM.get())
                .add(FWEntityTypes.FUME_SHROOM.get())
                .add(FWEntityTypes.SCAREDY_SHROOM.get())
                .add(FWEntityTypes.SEA_SHROOM.get())
                .add(FWEntityTypes.COFFEE_BEAN.get())
                .add(FWEntityTypes.GLOOM_SHROOM.get())
        ;
    }
    private void enforceMintPlants() {
        tag(FWTags.ENFORCE_MINT)
                .add(FWEntityTypes.CHOMPER.get())
                .add(FWEntityTypes.SQUASH.get())
                .add(FWEntityTypes.TANGLE_KELP.get())
        ;
    }
    private void concealMintPlants() {
        tag(FWTags.CONCEAL_MINT);
    }
    private void enlightenMintPlants() {
        tag(FWTags.ENLIGHTEN_MINT)
                .add(FWEntityTypes.SUNFLOWER.get())
                .add(FWEntityTypes.SUN_SHROOM.get())
                .add(FWEntityTypes.PLANTERN.get())
                .add(FWEntityTypes.TWIN_SUNFLOWER.get())
        ;
    }
}
