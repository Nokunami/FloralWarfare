package nokunami.floral_warfare.data.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Plants.*;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Projectiles;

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
        plantTileTypes();
        chompTag();
        sleepTags();

        tag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES)
                .addTag(FWEntityTypeTags.PEPPER_MINT)
                .addTag(FWEntityTypeTags.THAWING_PLANTS);

        tag(FWEntityTypeTags.IS_NOT_TAMABLE)
                .add(SPROUT.get(), PEA_SPROUT.get(), SUN_SPROUT.get(), LATENT_SPROUT.get(), SHROOM_SPROUT.get())
//                .add(CHERRY_BOMB.get())
//                .add(FWEntityTypes.POTATO_MINE.get())
//                .add(FWEntityTypes.EXPLODE_O_NUT.get())
        ;
        tag(FWEntityTypeTags.CHEER_UP_OTHERS)
                .add(SUNFLOWER.get(), CURENDULA.get());
        tag(FWEntityTypeTags.CONCEAL_MINT_EMPOWERER).add(MOONFLOWER.get());

        friendlyFire();

        tag(FWEntityTypeTags.JNE_PHANTASM_HULL_PROTECTS_BLACKLIST)
//                .addOptional(Projectiles.FUME.getId())
                .addOptional(Projectiles.ELECTRIC_PEA_PROJECTILE.getId())
        ;

        tag(FWEntityTypeTags.SOLAR_SLEEPER).add(SUNFLOWER.get());

        tag(EntityTypeTags.FALL_DAMAGE_IMMUNE)
                .add(PEASHOOTER.get(), SUNFLOWER.get(), CHERRY_BOMB.get(), WALL_NUT.get(), POTATO_MINE.get(), SNOW_PEA.get(), CHOMPER.get(), REPEATER.get())
                .add(PUFF_SHROOM.get(), SUN_SHROOM.get(), FUME_SHROOM.get(), /*GRAVE_BUTSTER.get(), HYPNO_SHROOM.get(),*/ SCAREDY_SHROOM.get(), ICE_SHROOM.get(), DOOM_SHROOM.get())
                .add(/*LILY_PAD.get(), SQUASH.get(),*/ THREEPEATER.get(), THREEPEATER_HEAD.get()/*, TANGLE_KELP.get(), JALAPENO.get(), SPIKEWEED.get(), TORCHWOOD.get(), TALL_NUT.get()*/)
                .add(/*SEA_SHROOM.get(), PLANTERN.get(), CACTUS.get(), BLOVER.get(),*/ SPLIT_PEA.get(), SPLIT_PEA_HEAD.get()/*, STARFRUIT.get(), PUMPKIN.get(), MAGNET_SHROOM.get()*/)
                .add(GATLING_PEA.get(), TWIN_SUNFLOWER.get(), GLOOM_SHROOM.get(), CATTAIL.get(), WINTER_MELON.get()/*, GOLD_MAGNET.get(), SPIKEROCK.get(), COB_CANNON.get()*/)
                .add(EXPLODE_O_NUT.get(), FIRE_PEA.get(), ELECTRO_PEA.get(), SCATTER_TAIL.get(), CURENDULA.get(), FROST_PEA.get())
                .add(AMPLIFLOWER.get())
                .add(SOLAR_PEA.get())
                .add(SNAPDRAGON.get())
                .add(GHOST_PEPPER.get())
                .add(SHADOW_PEA.get())
                .add(LIGHTNING_REED.get())
                .add(COLD_SNAPDRAGON.get())
        ;

        PLANTS.getEntries().forEach(entityTypeRegistryObject -> tag(FWEntityTypeTags.PLANTS).add(entityTypeRegistryObject.get()));

        tag(FWEntityTypeTags.UPGRADE_PLANTS)
                .add(GATLING_PEA.get(),
                        TWIN_SUNFLOWER.get(),
                        GLOOM_SHROOM.get(),
//                        CATTAIL.get(),
                        WINTER_MELON.get(),
//                        GOLD_MAGNET.get(),
//                        SPIKEROCK.get(),
//                        COB_CANNON.get(),
                        SCATTER_TAIL.get(),
                        FROST_PEA.get(),
                        COLD_SNAPDRAGON.get()
                );

        tag(FWEntityTypeTags.MITOSIS_BLACKLIST)
                .addTag(FWEntityTypeTags.UPGRADE_PLANTS);

        tag(FWEntityTypeTags.INSTANT_PLANT_DAMAGE_REDUCTION)
                .add(EntityType.WITHER)
                .add(EntityType.ENDER_DRAGON)
                .addOptional(fwId("mutantmonsters", "mutant_zombie"))
                .addOptional(fwId("mutantmonsters", "mutant_skeleton"))
                .addOptional(fwId("mutantmonsters", "mutant_creeper"))
                .addOptional(fwId("mutantmonsters", "mutant_enderman"))
                .addOptional(fwId("mutantmonsters", "mutant_snow_golem"))

                .addOptional(fwId("dungeonnowloading", "fairkeeper_boros"))
                .addOptional(fwId("dungeonnowloading", "fairkeeper_boros_part"))
                .addOptional(fwId("dungeonnowloading", "fairkeeper_ouros"))
                .addOptional(fwId("dungeonnowloading", "fairkeeper_ouros_part"))
                .addOptional(fwId("dungeonnowloading", "chaos_spawner"))

                .addOptional(fwId("cataclysm", "ancient_remnant"))
                .addOptional(fwId("cataclysm", "ender_guardian"))
                .addOptional(fwId("cataclysm", "ignis"))
                .addOptional(fwId("cataclysm", "maledictus"))
                .addOptional(fwId("cataclysm", "netherite_monstrosity"))
                .addOptional(fwId("cataclysm", "scylla"))
                .addOptional(fwId("cataclysm", "the_harbinger"))

                .addOptional(fwId("illageandspillage", "freakager"))
                .addOptional(fwId("illageandspillage", "magispeller"))
                .addOptional(fwId("illageandspillage", "spiritcaller"))

                .addOptional(fwId("illagerinvasion", "invoker"))

                .addOptional(fwId("legendary_monsters", "ancient_guardian"))
                .addOptional(fwId("legendary_monsters", "cloud_golem"))
                .addOptional(fwId("legendary_monsters", "dune_sentinel"))
                .addOptional(fwId("legendary_monsters", "endersent"))
                .addOptional(fwId("legendary_monsters", "frostbitten_golem"))
                .addOptional(fwId("legendary_monsters", "lava_eater"))
                .addOptional(fwId("legendary_monsters", "overgrown_colossus"))
                .addOptional(fwId("legendary_monsters", "posessed_paladin"))
                .addOptional(fwId("legendary_monsters", "shulker_mimic"))
                .addOptional(fwId("legendary_monsters", "skeletosaurus"))
                .addOptional(fwId("legendary_monsters", "withered_abomination"))
                .addOptional(fwId("legendary_monsters", "the_obliterator"))
        ;
    }

    private void seedPacketInteractionTags() {
        tag(FWEntityTypeTags.CANT_PLANT_ON)
                .add(LILY_PAD.get())
        ;
        tag(FWEntityTypeTags.CANT_PLANT_AROUND)
                .add(PUMPKIN.get())
        ;
    }
    private void wallNutPriority() {
        tag(FWEntityTypeTags.WALL_NUT_PRIORITY_0)
                .add(EXPLODE_O_NUT.get())
        ;
        tag(FWEntityTypeTags.WALL_NUT_PRIORITY_1)
                .add(WALL_NUT.get(), TALL_NUT.get())
        ;
    }
    private void thawingPlants() {
        tag(FWEntityTypeTags.THAWING_PLANTS)
//                .add(TORCHWOOD.get())
//                .add(FWEntityTypes.SNAP_DRAGON.get())
//                .add(FWEntityTypes.HOT_POTATO.get())
//                .add(FWEntityTypes.PEPPER_PULT.get())
                .add(FIRE_PEA.get())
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
        tag(FWEntityTypeTags.SOLID_ENTITY)
                .add(WALL_NUT.get(),
                        LILY_PAD.get(),
                        TALL_NUT.get(),
                        PUMPKIN.get(),
//                        FWEntityType.FLOWER_POT.get(),
                        EXPLODE_O_NUT.get());
    }
    private void plantTileTypes() {
        tag(FWEntityTypeTags.AQUATIC_PLANT)
                .add(LILY_PAD.get()
//                        ,
//                        FWEntityTypes.TANGLE_KELP.get(),
//                        FWEntityTypes.SEA_SHROOM.get(),
//                        CATTAIL.get(),
//                        SCATTER_TAIL.get()
                );
        tag(FWEntityTypeTags.AQUATIC_TAMED_LAND_PLANT)
                .add(CATTAIL.get(),
                        SCATTER_TAIL.get()
                );
    }
    private void chompTag() {
        tag(FWEntityTypeTags.UNCHOMPABLE)
//                .add(
//                )
        ;
    }

    private void sleepTags() {
        tag(FWEntityTypeTags.SLEEPS_DURING_DAY)
                .add(PUFF_SHROOM.get())
                .add(SUN_SHROOM.get())
                .add(FUME_SHROOM.get())
//                .add(HYPNO_SHROOM.get())
                .add(SCAREDY_SHROOM.get())
                .add(ICE_SHROOM.get())
                .add(DOOM_SHROOM.get())
//                .add(SEA_SHROOM.get())
//                .add(MAGNET_SHROOM.get())
                .add(GLOOM_SHROOM.get())
//                .add(FWEntityTypes.TOADSTOOL.get())
        ;
        tag(FWEntityTypeTags.SLEEPS_DURING_NIGHT)
                .add(SUNFLOWER.get(), TWIN_SUNFLOWER.get())
        ;
    }

    private void filaMintPlants() {
        tag(FWEntityTypeTags.FILA_MINT)
                .add(ELECTRO_PEA.get())
                .add(LIGHTNING_REED.get())
//                .add(FWEntityTypes.CITRON.get())
//                .add(FWEntityTypes.MAGNIFYING_GRASS.get())
//                .add(FWEntityTypes.E_M_PEACH.get())
//                .add(FWEntityTypes.ELECTRIC_BLUEBERRY.get())
//                .add(FWEntityTypes.ULTOMATO.get())
//                .add(FWEntityTypes.POWER_VINE.get())
        ;
    }
    private void reinforceMintPlants() {
        tag(FWEntityTypeTags.REINFORCE_MINT)
                .add(WALL_NUT.get())
                .add(TALL_NUT.get())
                .add(PUMPKIN.get())
//                .add(FWEntityTypes.UMBRELLA_LEAF.get())
                .add(CURENDULA.get())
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
        tag(FWEntityTypeTags.BOMBARD_MINT)
                .add(CHERRY_BOMB.get())
                .add(POTATO_MINE.get())
                .add(DOOM_SHROOM.get())
                .add(EXPLODE_O_NUT.get())
//                .add(FWEntityTypes.EXPLODE_O_VINE.get())
//                .add(FWEntityTypes.ESCAPE_ROOT.get())

                .add(SCATTER_TAIL.get())
        ;
    }
    private void armaMintPlants() {
        tag(FWEntityTypeTags.ARMA_MINT)
                .add(CABBAGE_PULT.get(), KERNEL_PULT.get(), MELON_PULT.get())
//                .add(FWEntityTypes.COB_CANNON.get())
//                .add(FWEntityTypes.COCONUT_CANNON.get())
//                .add(FWEntityTypes.APPLE_MORTAR.get())
//                .add(FWEntityTypes.SLING_PEA.get())
        ;
    }
    private void containMintPlants() {
        tag(FWEntityTypeTags.CONTAIN_MINT)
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
        tag(FWEntityTypeTags.SPEAR_MINT)
//                .add(FWEntityTypes.SPIKEWEED.get())
                .add(CACTUS.get())
                .add(CATTAIL.get())
//                .add(FWEntityTypes.SPIKEROCK.get())
//                .add(FWEntityTypes.BLOOMERANG.get())
//                .add(FWEntityTypes.LAZER_BEAN.get())
//                .add(FWEntityTypes.POKRA.get())
//                .add(FWEntityTypes.AQUA_VINE.get())
        ;
    }
    private void pepperMintPlants() {
        tag(FWEntityTypeTags.PEPPER_MINT)
//                .add(FWEntityTypes.JALAPENO.get())
                .add(FIRE_PEA.get())
                .add(SNAPDRAGON.get())
                .add(COLD_SNAPDRAGON.get())
                .add(GHOST_PEPPER.get())
//                .add(FWEntityTypes.PEPPER_PULT.get())
//                .add(FWEntityTypes.LAVA_GUAVA.get())
//                .add(FWEntityTypes.HOT_DATE.get())
//                .add(FWEntityTypes.PYRE_VINE.get())
//                .add(FWEntityTypes.METEOR_FLOWER.get())
        ;
    }
    private void enchantMintPlants() {
        tag(FWEntityTypeTags.ENCHANT_MINT)
//                .add(FWEntityTypes.HYPNO_SHROOM.get())
                .add(MARIGOLD.get())
//                .add(FWEntityTypes.GOLD_MAGNET.get())
                .add(GHOST_PEPPER.get())
//                .add(FWEntityTypes.WISDOM_BLOOM.get())
//                .add(FWEntityTypes.SHRINKING_VIOLET.get()) // might not be added till 1.21
//                .add(FWEntityTypes.WITCH_HAZEL.get())
//                .add(FWEntityTypes.ZOYBEAN_POD.get())
//                .add(FWEntityTypes.HOCUS_CROCUS.get())
        ;
    }
    private void winterMintPlants() {
        tag(FWEntityTypeTags.WINTER_MINT)
                .add(SNOW_PEA.get(), ICE_SHROOM.get(), WINTER_MELON.get(), FROST_PEA.get())
//                .add(FWEntityTypes.BOINGSETTA.get())
                .add(COLD_SNAPDRAGON.get())
//                .add(FWEntityTypes.ICE_LETTUCE.get())
//                .add(FWEntityTypes.MISSILE_TOE.get())
//                .add(FWEntityTypes.FROST_BONNET.get())
        ;
    }
    private void appeaseMintPlants() {
        tag(FWEntityTypeTags.APPEASE_MINT)
                .add(PEASHOOTER.get())
                .add(SNOW_PEA.get())
                .add(REPEATER.get())
                .add(THREEPEATER.get())
//                .add(TORCHWOOD.get())
                .add(SPLIT_PEA.get())
//                .add(FWEntityTypes.STARFRUIT.get())
                .add(GATLING_PEA.get())
//                .add(FWEntityTypes.PEA_POD.get())
//                .add(FWEntityTypes.RED_STINGER.get())
//                .add(FWEntityTypes.ROTOBAGA.get())
//                .add(FWEntityTypes.SEA_SHOOTER.get())
                .add(FIRE_PEA.get())
                .add(ELECTRO_PEA.get())
                .add(FROST_PEA.get())
                .add(SOLAR_PEA.get())
        ;
    }
    private void ailMintPlants() {
        tag(FWEntityTypeTags.AIL_MINT)
                .add(PUFF_SHROOM.get())
                .add(FUME_SHROOM.get())
                .add(SCAREDY_SHROOM.get())
//                .add(SEA_SHROOM.get())
//                .add(COFFEE_BEAN.get())
//                .add(GARLIC.get())
                .add(GLOOM_SHROOM.get())
//                .add(SPORE_SHROOM.get())
//                .add(BLOOMING_HEART.get())
//                .add(NIGHTCAP.get())
        ;
    }
    private void enforceMintPlants() {
        tag(FWEntityTypeTags.ENFORCE_MINT)
                .add(CHOMPER.get())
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
        tag(FWEntityTypeTags.CONCEAL_MINT)
                .add(SHADOW_PEA.get())
                .add(MOONFLOWER.get())
        ;
    }
    private void enlightenMintPlants() {
        tag(FWEntityTypeTags.ENLIGHTEN_MINT)
                .add(SUNFLOWER.get())
                .add(SUN_SHROOM.get())
                .add(PLANTERN.get())
                .add(TWIN_SUNFLOWER.get())
//                .add(CURENDULA.get())
//                .add(FWEntityTypes.TOADSTOOL.get())
//                .add(FWEntityTypes.SOLAR_SAGE.get())
//                .add(FWEntityTypes.SHINE_VINE.get())
                .add(SOLAR_PEA.get())
        ;
    }

    private void friendlyFire() {
        tag(FWEntityTypeTags.FRIENDLY_FIRE_PLAYER_PROTECTION)
                .add(PEASHOOTER.get(), SUNFLOWER.get(), CHERRY_BOMB.get(), WALL_NUT.get(), POTATO_MINE.get(), SNOW_PEA.get(), CHOMPER.get(), REPEATER.get())
                .add(PUFF_SHROOM.get(), SUN_SHROOM.get(), FUME_SHROOM.get(), /*GRAVE_BUTSTER.get(), HYPNO_SHROOM.get(),*/ SCAREDY_SHROOM.get(), ICE_SHROOM.get(), DOOM_SHROOM.get())
                .add(LILY_PAD.get(),/* SQUASH.get(),*/ THREEPEATER.get(), THREEPEATER_HEAD.get(),/* TANGLE_KELP.get(), JALAPENO.get(), SPIKEWEED.get(), TORCHWOOD.get(),*/ TALL_NUT.get())
                .add(/*SEA_SHROOM.get(),*/ PLANTERN.get(), CACTUS.get(),/* BLOVER.get(),*/ SPLIT_PEA.get(), SPLIT_PEA_HEAD.get()/*, STARFRUIT.get(), PUMPKIN.get(), MAGNET_SHROOM.get()*/)
                .add(GATLING_PEA.get(), TWIN_SUNFLOWER.get(), GLOOM_SHROOM.get(), CATTAIL.get(), WINTER_MELON.get())
                .add(EXPLODE_O_NUT.get(), FIRE_PEA.get(), ELECTRO_PEA.get())
                .add(CURENDULA.get(), FROST_PEA.get())
                .add(SCATTER_TAIL.get())
                .add(AMPLIFLOWER.get())
                .add(SOLAR_PEA.get())
                .add(SNAPDRAGON.get())
                .add(GHOST_PEPPER.get())
                .add(SHADOW_PEA.get())
                .add(LIGHTNING_REED.get())
                .add(COLD_SNAPDRAGON.get())
        ;
    }
}
