package nokunami.floral_warfare.compat.fungalInfectionSpore;

import com.Harbinger.Spore.Core.SConfig;
import com.Harbinger.Spore.Core.Sblocks;
import com.Harbinger.Spore.Sentities.Utility.InfectionTendril;
import com.Harbinger.Spore.Sentities.Utility.ScentEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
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
import net.minecraftforge.registries.ForgeRegistries;
import nokunami.floral_warfare.common.entity.living.plants.winter.IceShroom;
import nokunami.floral_warfare.compat.ModCheck;

import java.util.ArrayList;
import java.util.List;

import static nokunami.floral_warfare.compat.ModCheck.SporeFungalInfection;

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
            Block blockCon1 = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(string[0]));
            Block blockCon2 = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(string[1]));
            if (blockCon1 != null && blockCon2 != null) {
                blocks.add(new StoreDouble(blockCon1, blockCon2));
            }
        }

        return blocks;
    }

    public static void cleanInfection(BlockPos blockPos, Level level, int radius) {
        if (SporeFungalInfection) {
            List<FWSporeCompat.StoreDouble> blockMap = fabricateBlocks();
            List<BlockState> biomass = stateList();
            int range = 2 * radius;
            AABB aabb = AABB.ofSize(new Vec3(blockPos.getX(), blockPos.getY(), blockPos.getZ()), range, range, range);
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, aabb);

            for(BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
                BlockState state = level.getBlockState(blockpos);
                if (state.is(TagKey.create(ForgeRegistries.BLOCKS.getRegistryKey(), new ResourceLocation("spore", "removable_foliage"))) && Math.random() < 0.1) {
                    level.removeBlock(blockpos, false);
                }

                if (state == Sblocks.REMAINS.get().defaultBlockState()) {
                    level.setBlock(blockpos, Sblocks.FROZEN_REMAINS.get().defaultBlockState(), 3);
                }

                if (Math.random() < 0.1 && !blockMap.isEmpty()) {
                    for(FWSporeCompat.StoreDouble storeDouble : blockMap) {
                        if (storeDouble.value1 == state.getBlock()) {
                            level.setBlock(blockpos, storeDouble.value2.defaultBlockState(), 3);
                        }
                    }
                }

                if (Math.random() < 0.05) {
                    if (biomass.contains(state)) {
                        level.setBlock(blockpos, Sblocks.FROST_BURNED_BIOMASS.get().defaultBlockState(), 3);
                    }

                    if (state == Sblocks.BILE.get().defaultBlockState()) {
                        level.setBlock(blockpos, Sblocks.CRUSTED_BILE.get().defaultBlockState(), 3);
                    }
                }
            }

            for(Entity entity : entities) {
                if (entity instanceof LivingEntity livingEntity) {
                    if (livingEntity.getType().is(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES)) {
                        livingEntity.setTicksFrozen(livingEntity.getTicksFrozen() + 100);
                        livingEntity.hurt(livingEntity.damageSources().freeze(), (float)(SConfig.DATAGEN.cryo_damage.get() * (double)1.0F));
                    }
                }

                if (entity instanceof ScentEntity || entity instanceof InfectionTendril) {
                    entity.discard();
                }
            }
        }
    }

    public static void flashFreeze(BlockPos blockPos, Level level, int radius) {
        if (SporeFungalInfection) {
            flashFreeze(blockPos, level, (float) (SConfig.DATAGEN.cryo_damage.get() * (double) 1), radius);
        }
    }

    public static void flashFreeze(BlockPos blockPos, Level level, float damage, double radius) {
        if (SporeFungalInfection) {
            List<FWSporeCompat.StoreDouble> blockMap = fabricateBlocks();
            List<BlockState> biomass = stateList();
            double range = 2 * radius;
            AABB aabb = AABB.ofSize(new Vec3(blockPos.getX(), blockPos.getY(), blockPos.getZ()), range, range, range);
            List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, aabb);

            for(BlockPos blockpos : BlockPos.betweenClosed(Mth.floor(aabb.minX), Mth.floor(aabb.minY), Mth.floor(aabb.minZ), Mth.floor(aabb.maxX), Mth.floor(aabb.maxY), Mth.floor(aabb.maxZ))) {
                BlockState state = level.getBlockState(blockpos);
                if (state.is(TagKey.create(ForgeRegistries.BLOCKS.getRegistryKey(), new ResourceLocation("spore", "removable_foliage"))) && Math.random() < 0.2) {
                    level.removeBlock(blockpos, false);
                }

                if (state == Sblocks.REMAINS.get().defaultBlockState()) {
                    level.setBlock(blockpos, Sblocks.FROZEN_REMAINS.get().defaultBlockState(), 3);
                }

                for(FWSporeCompat.StoreDouble storeDouble : blockMap) {
                    if (storeDouble.value1 == state.getBlock()) {
                        level.setBlock(blockpos, storeDouble.value2.defaultBlockState(), 3);
                    }
                }

                if (biomass.contains(state)) {
                    level.setBlock(blockpos, Sblocks.FROST_BURNED_BIOMASS.get().defaultBlockState(), 3);
                }

                if (state == Sblocks.BILE.get().defaultBlockState()) {
                    level.setBlock(blockpos, Sblocks.CRUSTED_BILE.get().defaultBlockState(), 3);
                }

                if (Math.random() < 0.1 && SConfig.DATAGEN.cryo_snow.get()) {
                    BlockState blockState1 = level.getBlockState(blockpos.above());
                    if (state.isSolidRender(level, blockPos) && blockState1.isAir()) {
                        RandomSource randomSource = RandomSource.create();
                        int layer = randomSource.nextInt(1, 4);
                        BlockState snowState = Blocks.SNOW.defaultBlockState();
                        Property var13 = snowState.getBlock().getStateDefinition().getProperty("layers");
                        if (var13 instanceof IntegerProperty) {
                            IntegerProperty property = (IntegerProperty)var13;
                            level.setBlock(blockpos.above(), snowState.setValue(property, layer), 3);
                        }
                    }
                }
            }

            for(Entity entity : entities) {
                if (entity instanceof LivingEntity livingEntity) {
                    if (livingEntity.getType().is(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES)) {
                        livingEntity.setTicksFrozen(livingEntity.getTicksFrozen() + 100);
                        livingEntity.hurt(livingEntity.damageSources().freeze(), damage);
                    }
                }

                if (entity instanceof ScentEntity || entity instanceof InfectionTendril) {
                    entity.discard();
                }
            }
        }
    }

    public static void serverTick(Level level, BlockPos blockPos, IceShroom shroom, int radius) {
        if (SporeFungalInfection) {
            if (!level.isClientSide) {
                if (shroom.canPerformActions()) {
                    if (shroom.tickCount % 200 == 0) cleanInfection(blockPos, level, radius);
                }
            }
        }
    }

    record StoreDouble(Block value1, Block value2) {
    }
}
