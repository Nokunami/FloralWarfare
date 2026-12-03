package nokunami.floral_warfare.compat.fungalInfectionSpore;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sblocks;
import com.Harbinger.Spore.Core.Seffects;
import com.Harbinger.Spore.Sentities.Utility.InfectionTendril;
import com.Harbinger.Spore.Sentities.Utility.ScentEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.compat.ModCheck;

import java.util.ArrayList;
import java.util.List;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.compat.ModCheck.sporeFungalInfection;

public class FWSporeCompat {
    ///  Credits to Harbinger (Fungal Infection:Spore)

    public static List<BlockState> stateList() {
        List<BlockState> states = new ArrayList<>();
        states.add((Sblocks.BIOMASS_BLOCK.get()).defaultBlockState());
        states.add((Sblocks.SICKEN_BIOMASS_BLOCK.get()).defaultBlockState());
        states.add((Sblocks.CALCIFIED_BIOMASS_BLOCK.get()).defaultBlockState());
        states.add((Sblocks.MEMBRANE_BLOCK.get()).defaultBlockState());
        states.add((Sblocks.ROOTED_BIOMASS.get()).defaultBlockState());
        states.add((Sblocks.GASTRIC_BIOMASS.get()).defaultBlockState());
        states.add((Sblocks.ROOTED_MYCELIUM.get()).defaultBlockState());
        return states;
    }

    private static List<StoreDouble> fabricateBlocks() {
        List<StoreDouble> blocks = new ArrayList<>();

        for(String str : SConfig.DATAGEN.block_cleaning.get()) {
            String[] string = str.split("\\|");
            Block blockCon1 = ForgeRegistries.BLOCKS.getValue(ResourceLocation.parse(string[0]));
            Block blockCon2 = ForgeRegistries.BLOCKS.getValue(ResourceLocation.parse(string[1]));
            if (blockCon1 != null && blockCon2 != null) {
                blocks.add(new StoreDouble(blockCon1, blockCon2));
            }
        }

        return blocks;
    }

    public static void cleanInfection(BlockPos blockPos, Level level, int radius, double damage) {
        if (sporeFungalInfection) {
            List<FWSporeCompat.StoreDouble> blockMap = fabricateBlocks();
            List<BlockState> biomass = stateList();
            int range = 2 * radius;
            AABB aabb = AABB.ofSize(new Vec3(blockPos.getX(), blockPos.getY(), blockPos.getZ()), range, range, range);
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, aabb);

//            for(BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
//                BlockState state = level.getBlockState(blockpos);
//                if (state.is(TagKey.create(ForgeRegistries.BLOCKS.getRegistryKey(), id("spore", "removable_foliage"))) && Math.random() < 0.1) {
//                    level.removeBlock(blockpos, false);
//                }
//
//                if (state == Sblocks.REMAINS.get().defaultBlockState()) {
//                    level.setBlock(blockpos, Sblocks.FROZEN_REMAINS.get().defaultBlockState(), 3);
//                }
//
//                if (Math.random() < 0.1 && !blockMap.isEmpty()) {
//                    for(FWSporeCompat.StoreDouble storeDouble : blockMap) {
//                        if (storeDouble.value1 == state.getBlock()) {
//                            level.setBlock(blockpos, storeDouble.value2.defaultBlockState(), 3);
//                        }
//                    }
//                }
//
//                if (Math.random() < 0.05) {
//                    if (biomass.contains(state)) {
//                        level.setBlock(blockpos, Sblocks.FROST_BURNED_BIOMASS.get().defaultBlockState(), 3);
//                    }
//
//                    if (state == Sblocks.BILE.get().defaultBlockState()) {
//                        level.setBlock(blockpos, Sblocks.CRUSTED_BILE.get().defaultBlockState(), 3);
//                    }
//                }
//            }
//
//            for(EntityInteractIds entity : entities) {
//                if (entity instanceof LivingEntity livingEntity) {
//                    if (livingEntity.getType().is(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES)) {
//                        livingEntity.setTicksFrozen(livingEntity.getTicksFrozen() + 100);
//                        livingEntity.hurt(livingEntity.damageSources().freeze(), (float)(SConfig.DATAGEN.cryo_damage.get() * damage));
//                    }
//                }
//
//                if (entity instanceof ScentEntity || entity instanceof InfectionTendril) {
//                    entity.discard();
//                }
//            }
            freezeBlocks(blockPos, level, range, range, range,
                    new CryoFreezeBlockProperties()
                            .foliage(0.1)
                            .blockCleaning(0.1)
                            .biomass(0.05));
            freezeEntities(entities, damage, 100);
        }
    }

    public static void basicFreeze(BlockPos blockPos, Level level, double radius, double damage) {
        if (sporeFungalInfection) {
            double range = 2 * radius;
            AABB aabb = AABB.ofSize(new Vec3(blockPos.getX(), blockPos.getY(), blockPos.getZ()), range, range, range);
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, aabb);

            freezeEntities(entities, damage, 100);
        }
    }

    public static void flashFreeze(BlockPos blockPos, Level level, double radius) {
        if (sporeFungalInfection) {
            flashFreeze(blockPos, level, (float) (SConfig.DATAGEN.cryo_damage.get() * (double) 1), radius);
        }
    }

    public static void flashFreeze(BlockPos blockPos, Level level, float damage, double radius) {
        if (sporeFungalInfection) {
            List<FWSporeCompat.StoreDouble> blockMap = fabricateBlocks();
            List<BlockState> biomass = stateList();
            double range = 2 * radius;
            AABB aabb = AABB.ofSize(new Vec3(blockPos.getX(), blockPos.getY(), blockPos.getZ()), range, range, range);
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, aabb);

//            for(BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
//                BlockState state = level.getBlockState(blockpos);
//                if (state.is(TagKey.create(ForgeRegistries.BLOCKS.getRegistryKey(), id("spore", "removable_foliage"))) && Math.random() < 0.2) {
//                    level.removeBlock(blockpos, false);
//                }
//
//                if (state == Sblocks.REMAINS.get().defaultBlockState()) {
//                    level.setBlock(blockpos, Sblocks.FROZEN_REMAINS.get().defaultBlockState(), 3);
//                }
//
//                for(FWSporeCompat.StoreDouble storeDouble : blockMap) {
//                    if (storeDouble.value1 == state.getBlock()) {
//                        level.setBlock(blockpos, storeDouble.value2.defaultBlockState(), 3);
//                    }
//                }
//
//                if (biomass.contains(state)) {
//                    level.setBlock(blockpos, Sblocks.FROST_BURNED_BIOMASS.get().defaultBlockState(), 3);
//                }
//
//                if (state == Sblocks.BILE.get().defaultBlockState()) {
//                    level.setBlock(blockpos, Sblocks.CRUSTED_BILE.get().defaultBlockState(), 3);
//                }
//
//                if (Math.random() < 0.1 && SConfig.DATAGEN.cryo_snow.get()) {
//                    BlockState blockState1 = level.getBlockState(blockpos.above());
//                    if (state.isSolidRender(level, blockPos) && blockState1.isAir()) {
//                        RandomSource randomSource = RandomSource.create();
//                        int layer = randomSource.nextInt(1, 4);
//                        BlockState snowState = Blocks.SNOW.defaultBlockState();
//                        Property var13 = snowState.getBlock().getStateDefinition().getProperty("layers");
//                        if (var13 instanceof IntegerProperty) {
//                            IntegerProperty property = (IntegerProperty)var13;
//                            level.setBlock(blockpos.above(), snowState.setValue(property, layer), 3);
//                        }
//                    }
//                }
//            }
            freezeBlocks(blockPos, level, range, range, range,
                    new CryoFreezeBlockProperties()
                            .foliage(0.2)
                            .blockCleaning(0)
                            .biomass(0)
                            .snow(0.1));
            freezeEntities(entities, damage, 100);
        }
    }

    public static void freezeBlocks(BlockPos blockPos, Level level, double rangeX, double rangeY, double rangeZ, CryoFreezeBlockProperties properties) {
        if (sporeFungalInfection) {
            List<FWSporeCompat.StoreDouble> blockMap = fabricateBlocks();
            List<BlockState> biomass = stateList();
            AABB aabb = AABB.ofSize(new Vec3(blockPos.getX(), blockPos.getY(), blockPos.getZ()), rangeX, rangeY, rangeZ);
            for (BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
                BlockState state = level.getBlockState(blockpos);
                if (state.is(TagKey.create(ForgeRegistries.BLOCKS.getRegistryKey(), fwId("spore", "removable_foliage"))) && Math.random() < properties.foliage()) {
                    level.removeBlock(blockpos, false);
                }

                if (state == Sblocks.REMAINS.get().defaultBlockState()) {
                    level.setBlock(blockpos, Sblocks.FROZEN_REMAINS.get().defaultBlockState(), 3);
                }

                if (Math.random() < properties.blockCleaning() && !blockMap.isEmpty()) {
                    for(FWSporeCompat.StoreDouble storeDouble : blockMap) {
                        if (storeDouble.value1 == state.getBlock()) {
                            level.setBlock(blockpos, storeDouble.value2.defaultBlockState(), 3);
                        }
                    }
                }

                if (Math.random() < properties.biomass()) {
                    if (biomass.contains(state)) {
                        level.setBlock(blockpos, Sblocks.FROST_BURNED_BIOMASS.get().defaultBlockState(), 3);
                    }

                    if (state == Sblocks.BILE.get().defaultBlockState()) {
                        level.setBlock(blockpos, Sblocks.CRUSTED_BILE.get().defaultBlockState(), 3);
                    }
                }

                if (Math.random() < properties.snowRate() && properties.snow()) {
                    BlockState blockState1 = level.getBlockState(blockpos.above());
                    if (state.isSolidRender(level, blockPos) && blockState1.isAir()) {
                        RandomSource randomSource = RandomSource.create();
                        int layer = randomSource.nextInt(1, 4);
                        BlockState snowState = Blocks.SNOW.defaultBlockState();
                        Property<?> var13 = snowState.getBlock().getStateDefinition().getProperty("layers");
                        if (var13 instanceof IntegerProperty property) {
                            level.setBlock(blockpos.above(), snowState.setValue(property, layer), 3);
                        }
                    }
                }
            }
        }
    }

    public static void freezeEntities(List<LivingEntity> entities, double damage, int frozenTicks) {
        if (sporeFungalInfection) {
            for (Entity entity : entities) {
                if (entity instanceof LivingEntity livingEntity) {
                    if (livingEntity.getType().is(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES)) {
                        livingEntity.setTicksFrozen(livingEntity.getTicksFrozen() + frozenTicks);
                        livingEntity.hurt(livingEntity.damageSources().freeze(), (float) damage);
                    }
                }

                if (entity instanceof ScentEntity || entity instanceof InfectionTendril) entity.discard();
            }
        }
    }

    public static void serverTick(Level level, BlockPos blockPos, IceShroom shroom, int tick, int radius, double damage) {
        if (sporeFungalInfection) {
            if (!level.isClientSide) {
                if (shroom.canPerformActions()) {
                    if (shroom.tickCount % tick == 0) cleanInfection(blockPos, level, radius, damage);
                }
            }
        }
    }

    record StoreDouble(Block value1, Block value2) {
    }

    public static void effectAppliedEvent(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();

        if (ModCheck.sporeFungalInfection) {
            List<MobEffect> sporeEffects = List.of();
            sporeEffects = List.of(
                    Seffects.MYCELIUM.get(),
                    Seffects.UNEASY.get(),
                    Seffects.MADNESS.get(),
                    Seffects.MARKER.get()
            );
            if (entity.getType().is(FWEntityTypeTags.WINTER_MINT)/* || entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get())*/) {
                if (sporeEffects.contains(event.getEffectInstance().getEffect())) {
                    event.setResult(Event.Result.DENY);
                }
            }
        }

    }

    public static class CryoFreezeBlockProperties {
        private double foliage = 0.2;
        private double blockCleaning = 0.2;
        private double biomass = 0.1;
        private boolean snow = false;
        private double snowRate = 0.01;

        public CryoFreezeBlockProperties foliage(double value) {
            foliage = value;
            return this;
        }

        public CryoFreezeBlockProperties blockCleaning(double value) {
            blockCleaning = value;
            return this;
        }

        public CryoFreezeBlockProperties biomass(double value) {
            biomass = value;
            return this;
        }

        public CryoFreezeBlockProperties snow(double value) {
            snow = true;
            biomass = value;
            return this;
        }

        public double foliage() {
            return foliage;
        }

        public double blockCleaning() {
            return blockCleaning;
        }

        public double biomass() {
            return biomass;
        }

        public boolean snow() {
            return snow;
        }

        public double snowRate() {
            return snowRate;
        }
    }
}
