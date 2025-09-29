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
        String itemSub = "subtitle.item." + FWID;

        this.add(FWSounds.FERTILIZE, definition().subtitle(entitySub + ".fertilize").with(plant("fertilize")));
        this.add(FWSounds.GROWTH, definition().subtitle(entitySub + ".growth").with(plant("growth")));

        this.add(FWSounds.PLANTING, definition().subtitle(entitySub + ".planting").with(plant("plant1"), plant("plant2")));
        this.add(FWSounds.PLANTING_ALT, definition().subtitle(entitySub + ".planting_alt").with(plant("plant2")));
        this.add(FWSounds.BUZZER, definition().subtitle(itemSub + ".buzzer").with(modSound("item/seed_packet/buzzer")));
        this.add(FWSounds.GENERIC_SPLAT, definition().subtitle(entitySub + ".generic_splat")
                .with(plant("splat1"), plant("splat2"), plant("splat3")));
        this.add(FWSounds.COLLECT_SUN, definition().subtitle(entitySub + ".collect_sun").with(plant("collect_sun")));
        this.add(FWSounds.THROW, definition().subtitle(entitySub + ".throw").with(plant("throw1"), plant("throw2")));
        this.add(FWSounds.LIMBS_POP, definition().subtitle(entitySub + ".limb_pop").with(plant("limb_pop")));

        this.add(FWSounds.DIRT_RISE, definition().subtitle(entitySub + ".dirt_rise").with(plant("dirt_rise")));
        this.add(FWSounds.SPUDOW, definition().subtitle(entitySub + ".spudow").with(plant("spudow")));
        this.add(FWSounds.SHOOT_SNOW_PEA, definition().subtitle(entitySub + ".snow_pea").with(plant("pea/snow_pea")));
        this.add(FWSounds.FROZEN, definition().subtitle(entitySub + ".frozen").with(plant("frozen")));
        this.add(FWSounds.EXPLOSION_FUSE, definition().subtitle(entitySub + ".explosion_fuse").with(plant("explosion_fuse")));
        this.add(FWSounds.CHERRY_BOMB_EXPLOSION, definition().subtitle(entitySub + ".cherry_bomb_explosion").with(plant("cherry_bomb_explosion")));
        this.add(FWSounds.CHOMPER_CHOMP, definition().subtitle(entitySub + ".chomper_chomp").with(plant("chomper_chomp")));

        this.add(FWSounds.PUFF_SHOOT, definition().subtitle(entitySub + ".puff_shoot").with(plant("puff")));
        this.add(FWSounds.FUME_SHOOT, definition().subtitle(entitySub + ".fume_shoot").with(plant("fume")));
        this.add(FWSounds.GRAVESTONE_RUMBLE, definition().subtitle(entitySub + ".gravestone_rumble").with(plant("gravestone_rumble")));
        this.add(FWSounds.GRAVE_MUNCH, definition().subtitle(entitySub + ".grave_munch").with(plant("grave_munch")));
        this.add(FWSounds.HYPNOTIZED, definition().subtitle(entitySub + ".hypnotized").with(plant("hypnotized")));
        this.add(FWSounds.DOOM, definition().subtitle(entitySub + ".doom").with(plant("doom")));

        this.add(FWSounds.PLANTING_AQUATIC, definition().subtitle(entitySub + ".planting_aquatic").with(plant("planting_aquatic")));
        this.add(FWSounds.PLANTING_AQUATIC_ALT, definition().subtitle(entitySub + ".planting_aquatic_alt").with(plant("planting_aquatic")));
        this.add(FWSounds.EXPLOSION, definition().subtitle(entitySub + ".explosion").with(plant("explosion")));
        this.add(FWSounds.SHOOT_FIRE_PEA, definition().subtitle(entitySub + ".fire_pea").with(plant("pea/fire_pea")));
        this.add(FWSounds.FIRE_PEA_IGNITE, definition().subtitle(entitySub + ".fire_pea_ignite")
                .with(plant("pea/fire_pea_ignite1"), plant("pea/fire_pea_ignite2")));

        this.add(FWSounds.PLANTERN, definition().subtitle(entitySub + ".plantern").with(plant("plantern")));
        this.add(FWSounds.MAGNETIZE, definition().subtitle(entitySub + ".magnetize").with(plant("magnetize")));

        this.add(FWSounds.KERNEL_IMPACT, definition().subtitle(entitySub + ".kernel_impact")
                .with(plant("pult/kernel_impact1"), plant("pult/kernel_impact2")));
        this.add(FWSounds.MELON_IMPACT, definition().subtitle(entitySub + ".melon_impact")
                .with(plant("pult/melon_impact1"), plant("pult/melon_impact2")));
    }

    public static SoundDefinition.Sound plant(String name) {
        return modSound("entity/plants/" + name);
    }

    public static SoundDefinition.Sound modSound(String name) {
        return sound(new ResourceLocation(FWID, name));
    }
}
