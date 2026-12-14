package nokunami.floral_warfare.common.registries;

import net.minecraft.ChatFormatting;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.entity.plants.PlantFamily;
import nokunami.floral_warfare.common.tag.FWBiomeTags;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.api.util.EffectUtil.effectUtil;

public class FWPlantFamilies {

    public static final DeferredRegister<PlantFamily> FAMILY = DeferredRegister.create(FWRegistries.Keys.PLANT_FAMILY, FWID);

//    public static final RegistryObject<PlantFamily> FILA_MINT = register("fila_mint", ChatFormatting.AQUA, FWEntityTypeTags.FILA_MINT, FWDamageTags.FILA_MINT_WEAK, FWDamageTags.FILA_MINT_RESIST, FWDamageTags.FILA_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> FILA_MINT = FAMILY.register("fila_mint",
        () -> new PlantFamily(ChatFormatting.AQUA, FWEntityTypeTags.FILA_MINT, FWDamageTags.FILA_MINT_WEAK, FWDamageTags.FILA_MINT_RESIST, FWDamageTags.FILA_MINT_IMMUNE)
                .setThunderHit((plant, level, lightningBolt) -> {
                    effectUtil(plant, MobEffects.DAMAGE_BOOST).add(100, 0);
                    effectUtil(plant, MobEffects.DAMAGE_RESISTANCE).add(100, 0);
                    effectUtil(plant, MobEffects.MOVEMENT_SPEED).add(100, 0);
                    effectUtil(plant, MobEffects.DIG_SPEED).add(60, 2);
                    effectUtil(plant, MobEffects.FIRE_RESISTANCE).add(20, 0);
                    plant.igniteForSeconds(0);
                    plant.heal(plant.getMaxHealth() * 0.25F);
                })
                .shouldDefaultToThunderHit(false));
    public static final DeferredHolder<PlantFamily, PlantFamily> REINFORCE_MINT = register("reinforce_mint", ChatFormatting.GOLD, FWEntityTypeTags.REINFORCE_MINT, FWDamageTags.REINFORCE_MINT_WEAK, FWDamageTags.REINFORCE_MINT_RESIST, FWDamageTags.REINFORCE_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> BOMBARD_MINT = register("bombard_mint", ChatFormatting.GOLD, FWEntityTypeTags.BOMBARD_MINT, FWDamageTags.BOMBARD_MINT_WEAK, FWDamageTags.BOMBARD_MINT_RESIST, FWDamageTags.BOMBARD_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> ARMA_MINT = register("arma_mint", ChatFormatting.DARK_RED, FWEntityTypeTags.ARMA_MINT, FWDamageTags.ARMA_MINT_WEAK, FWDamageTags.ARMA_MINT_RESIST, FWDamageTags.ARMA_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> CONTAIN_MINT = register("contain_mint", ChatFormatting.GRAY, FWEntityTypeTags.CONTAIN_MINT, FWDamageTags.CONTAIN_MINT_WEAK, FWDamageTags.CONTAIN_MINT_RESIST, FWDamageTags.CONTAIN_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> SPEAR_MINT = register("spear_mint", ChatFormatting.DARK_GRAY, FWEntityTypeTags.SPEAR_MINT, FWDamageTags.SPEAR_MINT_WEAK, FWDamageTags.SPEAR_MINT_RESIST, FWDamageTags.SPEAR_MINT_IMMUNE);
//    public static final DeferredHolder<PlantFamily, PlantFamily> PEPPER_MINT = register("pepper_mint", ChatFormatting.RED, FWEntityTypeTags.PEPPER_MINT, FWDamageTags.PEPPER_MINT_WEAK, FWDamageTags.PEPPER_MINT_RESIST, FWDamageTags.PEPPER_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> PEPPER_MINT = FAMILY.register("pepper_mint",
        () -> new PlantFamily(ChatFormatting.RED, FWEntityTypeTags.PEPPER_MINT, FWDamageTags.PEPPER_MINT_WEAK, FWDamageTags.PEPPER_MINT_RESIST, FWDamageTags.PEPPER_MINT_IMMUNE)
                .setPathfindingMalus(plant -> {
                    plant.setPathfindingMalus(PathType.LAVA, 0);
                    plant.setPathfindingMalus(PathType.DANGER_FIRE, 0);
                    plant.setPathfindingMalus(PathType.DAMAGE_FIRE, 0);
                })
                .biomeTick((plant, biome) -> {
                    if (biome.is(FWBiomeTags.HOT_BIOMES))
                        if (plant.isAlive() && plant.tickCount % 30 == 0) plant.heal(1);
                }));
    public static final DeferredHolder<PlantFamily, PlantFamily> ENCHANT_MINT = register("enchant_mint", ChatFormatting.LIGHT_PURPLE, FWEntityTypeTags.ENCHANT_MINT, FWDamageTags.ENCHANT_MINT_WEAK, FWDamageTags.ENCHANT_MINT_RESIST, FWDamageTags.ENCHANT_MINT_IMMUNE);
//    public static final DeferredHolder<PlantFamily, PlantFamily> WINTER_MINT = register("winter_mint", ChatFormatting.BLUE, FWEntityTypeTags.WINTER_MINT, FWDamageTags.WINTER_MINT_WEAK, FWDamageTags.WINTER_MINT_RESIST, FWDamageTags.WINTER_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> WINTER_MINT = FAMILY.register("winter_mint",
        () -> new PlantFamily(ChatFormatting.BLUE, FWEntityTypeTags.WINTER_MINT, FWDamageTags.WINTER_MINT_WEAK, FWDamageTags.WINTER_MINT_RESIST, FWDamageTags.WINTER_MINT_IMMUNE)
                .setPathfindingMalus(plant -> {
                    plant.setPathfindingMalus(PathType.WATER, 0);
                    plant.setPathfindingMalus(PathType.DANGER_POWDER_SNOW, 0);
                })
                .biomeTick((plant, biome) -> {
                    if (biome.is(FWBiomeTags.COLD_BIOMES)) {
                        if (plant.isAlive() && plant.tickCount % 30 == 0) plant.heal(1);
                        plant.setTicksFrozen(Math.min(plant.getTicksRequiredToFreeze(), plant.getTicksFrozen() + 3));
                    }
                }));
    public static final DeferredHolder<PlantFamily, PlantFamily> APPEASE_MINT = register("appease_mint", ChatFormatting.GREEN, FWEntityTypeTags.APPEASE_MINT, FWDamageTags.APPEASE_MINT_WEAK, FWDamageTags.APPEASE_MINT_RESIST, FWDamageTags.APPEASE_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> AIL_MINT = register("ail_mint", ChatFormatting.DARK_PURPLE, FWEntityTypeTags.AIL_MINT, FWDamageTags.AIL_MINT_WEAK, FWDamageTags.AIL_MINT_RESIST, FWDamageTags.AIL_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> ENFORCE_MINT = register("enforce_mint", ChatFormatting.DARK_GREEN, FWEntityTypeTags.ENFORCE_MINT, FWDamageTags.ENFORCE_MINT_WEAK, FWDamageTags.ENFORCE_MINT_RESIST, FWDamageTags.ENFORCE_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> CONCEAL_MINT = register("conceal_mint", ChatFormatting.DARK_PURPLE, FWEntityTypeTags.CONCEAL_MINT, FWDamageTags.CONCEAL_MINT_WEAK, FWDamageTags.CONCEAL_MINT_RESIST, FWDamageTags.CONCEAL_MINT_IMMUNE);
    public static final DeferredHolder<PlantFamily, PlantFamily> ENLIGHTEN_MINT = register("enlighten_mint", ChatFormatting.YELLOW, FWEntityTypeTags.ENLIGHTEN_MINT, FWDamageTags.ENLIGHTEN_MINT_WEAK, FWDamageTags.ENLIGHTEN_MINT_RESIST, FWDamageTags.ENLIGHTEN_MINT_IMMUNE);

    public static DeferredHolder<PlantFamily, PlantFamily> register(String id, ChatFormatting formatting, TagKey<EntityType<?>> tagKey, TagKey<DamageType> weak, TagKey<DamageType> resist, TagKey<DamageType> immune) {
        return FAMILY.register(id, () -> new PlantFamily(formatting, tagKey, weak, resist, immune));
    }

    public static void register(IEventBus eventBus) { FAMILY.register(eventBus); }
}