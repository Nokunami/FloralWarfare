package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.SoundDefinition;
import net.minecraftforge.common.data.SoundDefinitionsProvider;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWSoundsGen extends SoundDefinitionsProvider {

    public FWSoundsGen(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    public void registerSounds() {
        String entitySub = "subtitle.entity." + FWID;
        String eventSub = "subtitle.event." + FWID;
        String itemSub = "subtitle.item." + FWID;

        add(FWSounds.FERTILIZE, definition().subtitle(entitySub + ".fertilize").with(plant("fertilize")));
        add(FWSounds.GROWTH, definition().subtitle(entitySub + ".growth").with(plant("growth")));

        add(FWSounds.PLANTING, definition().subtitle(entitySub + ".planting").with(plant("plant1"), plant("plant2")));
        add(FWSounds.PLANTING_ALT, definition().subtitle(entitySub + ".planting_alt").with(plant("plant2")));
        add(FWSounds.BUZZER, definition().subtitle(itemSub + ".buzzer").with(item("seed_packet/buzzer")));
        add(FWSounds.GENERIC_SPLAT, definition().subtitle(entitySub + ".generic_splat")
                .with(plant("splat1"), plant("splat2"), plant("splat3")));
        add(FWSounds.COLLECT_SUN, definition().subtitle(entitySub + ".collect_sun").with(plant("collect_sun")));
        add(FWSounds.THROW, definition().subtitle(entitySub + ".throw").with(plant("throw1"), plant("throw2")));
        add(FWSounds.PRODUCE_SUN, definition().subtitle(entitySub + ".produce_sun").with(plant("throw1")));
        add(FWSounds.LIMBS_POP, definition().subtitle(entitySub + ".limb_pop").with(zombie("limb_pop")));

        add(FWSounds.RAID_SIREN, definition().subtitle(eventSub + ".raid_siren").with(event("garden_raid/siren")));
        add(FWSounds.ZOMBIE_GROAN, definition().subtitle(entitySub + ".zombie_groan").with(
                zombie("zombie_groan1"), zombie("zombie_groan2"), zombie("zombie_groan3"), zombie("zombie_groan4"), zombie("zombie_groan5"), zombie("zombie_groan6")));
        add(FWSounds.ZOMBIE_BRAINS, definition().subtitle(entitySub + ".zombie_brains").with(
                zombie("zombie_brains1"), zombie("zombie_brains2"), zombie("zombie_brains3")));
        add(FWSounds.ZOMBIE_GULP, definition().subtitle(entitySub + ".zombie_gulp").with(zombie("zombie_gulp")));

        add(FWSounds.PLASTIC_HIT, definition().subtitle(itemSub + ".plastic_hit").with(item("zombie_item/plastic_hit1"), item("zombie_item/plastic_hit2")));
        add(FWSounds.METAL_HIT, definition().subtitle(itemSub + ".metal_hit").with(item("zombie_item/metal_hit1"), item("zombie_item/metal_hit2")));
        add(FWSounds.DIRT_RISE, definition().subtitle(entitySub + ".dirt_rise").with(plant("dirt_rise")));
        add(FWSounds.SPUDOW, definition().subtitle(entitySub + ".spudow").with(plant("spudow")));
        add(FWSounds.SHOOT_SNOW_PEA, definition().subtitle(entitySub + ".snow_pea").with(plant("pea/snow_pea")));
        add(FWSounds.FROZEN, definition().subtitle(entitySub + ".frozen").with(plant("frozen")));
        add(FWSounds.EXPLOSION_FUSE, definition().subtitle(entitySub + ".explosion_fuse").with(plant("explosion_fuse")));
        add(FWSounds.CHERRY_BOMB_EXPLOSION, definition().subtitle(entitySub + ".cherry_bomb_explosion").with(plant("cherry_bomb_explosion")));
        add(FWSounds.CHOMPER_CHOMP, definition().subtitle(entitySub + ".chomper_chomp").with(plant("chomper_chomp")));

        add(FWSounds.PUFF_SHOOT, definition().subtitle(entitySub + ".puff_shoot").with(plant("puff")));
        add(FWSounds.FUME_SHOOT, definition().subtitle(entitySub + ".fume_shoot").with(plant("fume")));
        add(FWSounds.GRAVESTONE_RUMBLE, definition().subtitle(entitySub + ".gravestone_rumble").with(plant("gravestone_rumble")));
        add(FWSounds.GRAVE_MUNCH, definition().subtitle(entitySub + ".grave_munch").with(plant("grave_munch")));
        add(FWSounds.HYPNOTIZED, definition().subtitle(entitySub + ".hypnotized").with(plant("hypnotized")));
        add(FWSounds.DOOM, definition().subtitle(entitySub + ".doom").with(plant("doom")));

        add(FWSounds.PLANTING_AQUATIC, definition().subtitle(entitySub + ".planting_aquatic").with(plant("planting_aquatic")));
        add(FWSounds.PLANTING_AQUATIC_ALT, definition().subtitle(entitySub + ".planting_aquatic_alt").with(plant("planting_aquatic")));
        add(FWSounds.EXPLOSION, definition().subtitle(entitySub + ".explosion").with(plant("explosion")));
        add(FWSounds.SHOOT_FIRE_PEA, definition().subtitle(entitySub + ".fire_pea").with(plant("pea/fire_pea")));
        add(FWSounds.FIRE_PEA_IGNITE, definition().subtitle(entitySub + ".fire_pea_ignite")
                .with(plant("pea/fire_pea_ignite1"), plant("pea/fire_pea_ignite2")));

        add(FWSounds.PLANTERN, definition().subtitle(entitySub + ".plantern").with(plant("plantern")));
        add(FWSounds.MAGNETIZE, definition().subtitle(entitySub + ".magnetize").with(plant("magnetize")));

        add(FWSounds.KERNEL_IMPACT, definition().subtitle(entitySub + ".kernel_impact")
                .with(plant("pult/kernel_impact1"), plant("pult/kernel_impact2")));
        add(FWSounds.BUTTER_IMPACT, definition().subtitle(entitySub + ".butter_impact").with(plant("pult/butter_impact")));
        add(FWSounds.LANCER_IMPACT, definition().subtitle(entitySub + ".lancer_splat").with(plant("pult/lancer_splat")));
        add(FWSounds.MELON_IMPACT, definition().subtitle(entitySub + ".melon_impact")
                .with(plant("pult/melon_impact1"), plant("pult/melon_impact2")));

        add(FWSounds.GATLING_PEA_SHOT, definition().subtitle(entitySub + ".gatling_pea_shot").with(plant("pea/gatling_pea_shot")));
    }

    public static SoundDefinition.Sound plant(String name) { return modSound("entity/plants/" + name); }
    public static SoundDefinition.Sound zombie(String name) { return modSound("entity/zombies/" + name); }
    public static SoundDefinition.Sound event(String name) { return modSound("event/" + name); }
    public static SoundDefinition.Sound item(String name) { return modSound("item/" + name); }

    public static SoundDefinition.Sound modSound(String name) { return sound(new ResourceLocation(FWID, name)); }
}
