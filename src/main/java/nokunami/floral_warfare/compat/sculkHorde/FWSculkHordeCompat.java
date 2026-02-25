package nokunami.floral_warfare.compat.sculkHorde;

import com.github.sculkhorde.common.entity.infection.CursorSurfacePurifierEntity;
import com.github.sculkhorde.core.ModConfig;
import com.github.sculkhorde.util.EntityAlgorithms;
import net.minecraft.core.BlockPos;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Plantern;
import nokunami.floral_warfare.compat.ModCheck;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class FWSculkHordeCompat {

    public static void sculkHordePurifierFunctions(Plantern plantern, Level level, BlockPos pos, Entity entity1, Entity entity2, Entity entity3, Entity entity4) {
        if (ModCheck.SculkHorde) {
            if (!level.isClientSide) {
                Random random = new Random();
                if (random.nextInt(50) == 0) {
                    tellServerToSpawnCursors(plantern, level, pos, entity1, entity2, entity3, entity4);
                    areaOfEffect(plantern, level);
                }
            }
        }
    }

    public static void tellServerToSpawnCursors(Plantern plantern, Level level, BlockPos pos, Entity entity1, Entity entity2, Entity entity3, Entity entity4) {
        if (ModCheck.SculkHorde) {
            if (!level.isClientSide()) {
                level.getServer().tell(new TickTask(level.getServer().getTickCount() + 1, () -> {
                    if (entity1 == null || !entity1.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(50);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor1(cursor);
                    }
                    if (entity2 == null || !entity2.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(50);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor2(cursor);
                    }
                    if (entity3 == null || !entity3.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(50);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor1(cursor);
                    }
                    if (entity4 == null || !entity4.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(50);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor1(cursor);
                    }
                }));
            }
        }
    }

    public static void areaOfEffect(Plantern entity, Level level) {
        if (ModCheck.SculkHorde) {
            for (LivingEntity living : EntityAlgorithms.getLivingEntitiesInBoundingBox((ServerLevel) level, entity.getBoundingBox().inflate(20))) {
                if (living != null && EntityAlgorithms.isSculkLivingEntity.test(living) || EntityAlgorithms.isLivingEntityAllyToSculkHorde(living)) {
                    living.setSecondsOnFire(60);
                    EntityAlgorithms.applyEffectToTarget(living, MobEffects.MOVEMENT_SLOWDOWN, 60, 3);
                    EntityAlgorithms.applyEffectToTarget(living, MobEffects.WEAKNESS, 60, 3);
                    EntityAlgorithms.applyEffectToTarget(living, MobEffects.POISON, 60, 3);
                }
            }
        }
    }
}
