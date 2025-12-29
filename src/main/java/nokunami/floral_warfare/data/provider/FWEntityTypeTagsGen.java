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

import static nokunami.floral_warfare.common.registries.FWEntityTypes.*;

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

        tag(FWTags.IS_NOT_TAMABLE)
                .add(SPROUT.get(), PEA_SPROUT.get(), SUN_SPROUT.get(), LATENT_SPROUT.get(), SHROOM_SPROUT.get())
//                .add(CHERRY_BOMB.get())
//                .add(FWEntityTypes.POTATO_MINE.get())
//                .add(FWEntityTypes.EXPLODE_O_NUT.get())
        ;
        tag(FWTags.CHEER_UP_OTHERS)
                .add(SUNFLOWER.get(), CURENDULA.get());

        friendlyFire();

        tag(FWTags.JNE_PHANTASM_HULL_PROTECTS_BLACKLIST)
                .addOptional(FUME.getId())
                .addOptional(ELECTRO_PEA_PROJECTILE.getId())
        ;

        tag(FWTags.SOLAR_SLEEPER).add(SUNFLOWER.get());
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
//                        FWEntityTypes.TANGLE_KELP.get(),
//                        FWEntityTypes.SEA_SHROOM.get(),
                        FWEntityTypes.CATTAIL.get(),
                        FWEntityTypes.SCATTER_TAIL.get()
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
//                .add(FWEntityTypes.HYPNO_SHROOM.get())
                .add(FWEntityTypes.SCAREDY_SHROOM.get())
                .add(FWEntityTypes.ICE_SHROOM.get())
                .add(FWEntityTypes.DOOM_SHROOM.get())
//                .add(FWEntityTypes.SEA_SHROOM.get())
//                .add(FWEntityTypes.MAGNET_SHROOM.get())
//                .add(FWEntityTypes.GLOOM_SHROOM.get())
//                .add(FWEntityTypes.TOADSTOOL.get())
        ;
        tag(FWTags.SLEEPS_AT_NIGHT)
                .add(SUNFLOWER.get())
//                .add(FWEntityTypes.TWIN_SUNFLOWER.get())
        ;
    }

    private void filaMintPlants() {
        tag(FWTags.FILA_MINT)
                .add(FWEntityTypes.ELECTRO_PEA.get())
//                .add(FWEntityTypes.LIGHTNING_REED.get())
//                .add(FWEntityTypes.CITRON.get())
//                .add(FWEntityTypes.MAGNIFYING_GRASS.get())
//                .add(FWEntityTypes.E_M_PEACH.get())
//                .add(FWEntityTypes.ELECTRIC_BLUEBERRY.get())
//                .add(FWEntityTypes.ULTOMATO.get())
//                .add(FWEntityTypes.POWER_VINE.get())
        ;
    }
    private void reinforceMintPlants() {
        tag(FWTags.REINFORCE_MINT)
                .add(FWEntityTypes.WALL_NUT.get())
                .add(FWEntityTypes.TALL_NUT.get())
                .add(FWEntityTypes.PUMPKIN.get())
//                .add(FWEntityTypes.UMBRELLA_LEAF.get())
                .add(FWEntityTypes.CURENDULA.get())
                .add(AMPLIFLOWER.get())
//                .add(FWEntityTypes.INFI_NUT.get())
//                .add(FWEntityTypes.PEA_NUT.get())
//                .add(FWEntityTypes.SWEET_POTATO.get())
//                .add(FWEntityTypes.CHARD_GUARD.get())
//                .add(FWEntityTypes.ENDURIAN.get())
//                .add(FWEntityTypes.ALOE.get())
//                .add(FWEntityTypes.BLOCKOLI.get())
        ;
    }
    private void bombardMintPlants() {
        tag(FWTags.BOMBARD_MINT)
                .add(CHERRY_BOMB.get())
                .add(FWEntityTypes.POTATO_MINE.get())
                .add(FWEntityTypes.DOOM_SHROOM.get())
                .add(FWEntityTypes.EXPLODE_O_NUT.get())
//                .add(FWEntityTypes.EXPLODE_O_VINE.get())
//                .add(FWEntityTypes.ESCAPE_ROOT.get())
        ;
    }
    private void armaMintPlants() {
        tag(FWTags.ARMA_MINT)
                .add(FWEntityTypes.CABBAGE_PULT.get())
//                .add(FWEntityTypes.KERNEL_PULT.get())
//                .add(FWEntityTypes.MELON_PULT.get())
//                .add(FWEntityTypes.COB_CANNON.get())
//                .add(FWEntityTypes.COCONUT_CANNON.get())
//                .add(FWEntityTypes.APPLE_MORTAR.get())
//                .add(FWEntityTypes.SLING_PEA.get())
        ;
    }
    private void containMintPlants() {
        tag(FWTags.CONTAIN_MINT)
//                .add(FWEntityTypes.GRAVE_BUTSTER.get())
//                .add(FWEntityTypes.LILY_PAD.get())
//                .add(FWEntityTypes.BLOVER.get())
//                .add(FWEntityTypes.MAGNET_SHROOM.get())
//                .add(FWEntityTypes.FLOWER_POT.get())
//                .add(FWEntityTypes.HURRIKALE.get())
//                .add(FWEntityTypes.DAZEY_CHAIN.get())
//                .add(FWEntityTypes.BUTTER_CUP.get())
        ;
    }
    private void spearMintPlants() {
        tag(FWTags.SPEAR_MINT)
//                .add(FWEntityTypes.SPIKEWEED.get())
//                .add(FWEntityTypes.CACTUS.get())
                .add(FWEntityTypes.CATTAIL.get())
//                .add(FWEntityTypes.SPIKEROCK.get())
//                .add(FWEntityTypes.BLOOMERANG.get())
//                .add(FWEntityTypes.LAZER_BEAN.get())
//                .add(FWEntityTypes.POKRA.get())
//                .add(FWEntityTypes.AQUA_VINE.get())
        ;
    }
    private void pepperMintPlants() {
        tag(FWTags.PEPPER_MINT)
//                .add(FWEntityTypes.JALAPENO.get())
                .add(FWEntityTypes.FIRE_PEA.get())
//                .add(FWEntityTypes.SNAPDRAGON.get())
//                .add(FWEntityTypes.GHOST_PEPPER.get())
//                .add(FWEntityTypes.PEPPER_PULT.get())
//                .add(FWEntityTypes.LAVA_GUAVA.get())
//                .add(FWEntityTypes.HOT_DATE.get())
//                .add(FWEntityTypes.PYRE_VINE.get())
//                .add(FWEntityTypes.METEOR_FLOWER.get())
        ;
    }
    private void enchantMintPlants() {
        tag(FWTags.ENCHANT_MINT)
//                .add(FWEntityTypes.HYPNO_SHROOM.get())
//                .add(FWEntityTypes.MARIGOLD.get())
//                .add(FWEntityTypes.GOLD_MAGNET.get())
//                .add(FWEntityTypes.WISDOM_BLOOM.get())
//                .add(FWEntityTypes.SHRINKING_VIOLET.get()) // might not be added till 1.21
//                .add(FWEntityTypes.WITCH_HAZEL.get())
//                .add(FWEntityTypes.ZOYBEAN_POD.get())
//                .add(FWEntityTypes.HOCUS_CROCUS.get())
        ;
    }
    private void winterMintPlants() {
        tag(FWTags.WINTER_MINT)
                .add(FWEntityTypes.SNOWPEA.get())
                .add(FWEntityTypes.ICE_SHROOM.get())
//                .add(WINTER_MELON.get())
                .add(FROST_PEA.get())
//                .add(FWEntityTypes.BOINGSETTA.get())
//                .add(FWEntityTypes.COLD_SNAPDRAGON.get())
//                .add(FWEntityTypes.ICE_LETTUCE.get())
//                .add(FWEntityTypes.MISSILE_TOE.get())
//                .add(FWEntityTypes.FROST_BONNET.get())
        ;
    }
    private void appeaseMintPlants() {
        tag(FWTags.APPEASE_MINT)
                .add(PEASHOOTER.get())
                .add(FWEntityTypes.REPEATER.get())
                .add(FWEntityTypes.THREEPEATER.get())
                .add(FWEntityTypes.TORCHWOOD.get())
                .add(FWEntityTypes.SPLIT_PEA.get())
//                .add(FWEntityTypes.STARFRUIT.get())
                .add(FWEntityTypes.GATLING_PEA.get())
//                .add(FWEntityTypes.PEA_POD.get())
//                .add(FWEntityTypes.RED_STINGER.get())
//                .add(FWEntityTypes.ROTOBAGA.get())
//                .add(FWEntityTypes.SEA_SHOOTER.get())
        ;
    }
    private void ailMintPlants() {
        tag(FWTags.AIL_MINT)
                .add(FWEntityTypes.PUFF_SHROOM.get())
                .add(FWEntityTypes.FUME_SHROOM.get())
                .add(FWEntityTypes.SCAREDY_SHROOM.get())
//                .add(FWEntityTypes.SEA_SHROOM.get())
//                .add(FWEntityTypes.COFFEE_BEAN.get())
//                .add(FWEntityTypes.GARLIC.get())
//                .add(FWEntityTypes.GLOOM_SHROOM.get())
//                .add(FWEntityTypes.SPORE_SHROOM.get())
//                .add(FWEntityTypes.BLOOMING_HEART.get())
//                .add(FWEntityTypes.NIGHTCAP.get())
        ;
    }
    private void enforceMintPlants() {
        tag(FWTags.ENFORCE_MINT)
                .add(FWEntityTypes.CHOMPER.get())
//                .add(FWEntityTypes.SQUASH.get())
//                .add(FWEntityTypes.TANGLE_KELP.get())
//                .add(FWEntityTypes.BONK_CHOY.get())
//                .add(FWEntityTypes.SNAP_PEA.get())
//                .add(FWEntityTypes.GUACODILE.get())
//                .add(FWEntityTypes.HEADBUTTER_LETTUCE.get())
//                .add(FWEntityTypes.PARSNIP.get())
//                .add(FWEntityTypes.WASABI_WHIP.get())
        ;
    }
    private void concealMintPlants() {
        tag(FWTags.CONCEAL_MINT);
    }
    private void enlightenMintPlants() {
        tag(FWTags.ENLIGHTEN_MINT)
                .add(SUNFLOWER.get())
                .add(FWEntityTypes.SUN_SHROOM.get())
                .add(FWEntityTypes.PLANTERN.get())
//                .add(FWEntityTypes.TWIN_SUNFLOWER.get())
//                .add(FWEntityTypes.TOADSTOOL.get())
//                .add(FWEntityTypes.SOLAR_SAGE.get())
//                .add(FWEntityTypes.SHINE_VINE.get())
        ;
    }

    private void friendlyFire() {
        tag(FWTags.FRIENDLY_FIRE_PLAYER_PROTECTION)
                .add(PEASHOOTER.get(), SUNFLOWER.get(), CHERRY_BOMB.get(), WALL_NUT.get(), POTATO_MINE.get(), SNOWPEA.get(), CHOMPER.get(), REPEATER.get())
                .add(PUFF_SHROOM.get(), SUN_SHROOM.get(), FUME_SHROOM.get(), /*GRAVE_BUTSTER.get(), HYPNO_SHROOM.get(),*/ SCAREDY_SHROOM.get(), ICE_SHROOM.get(), DOOM_SHROOM.get())
                .add(/*LILY_PAD.get(), SQUASH.get(),*/ THREEPEATER.get(), THREEPEATER_HEAD.get()/*, TANGLE_KELP.get(), JALAPENO.get(), SPIKEWEED.get(), TORCHWOOD.get(), TALL_NUT.get()*/)
                .add(/*SEA_SHROOM.get(), PLANTERN.get(), CACTUS.get(), BLOVER.get(),*/ SPLIT_PEA.get(), SPLIT_PEA_HEAD.get()/*, STARFRUIT.get(), PUMPKIN.get(), MAGNET_SHROOM.get()*/)
                .add(GATLING_PEA.get(), CATTAIL.get(), EXPLODE_O_NUT.get(), FIRE_PEA.get(), ELECTRO_PEA.get(), SCATTER_TAIL.get(), CURENDULA.get(), FROST_PEA.get())
                .add(AMPLIFLOWER.get());
    }
}
