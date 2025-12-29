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
import nokunami.floral_warfare.common.entity.living.plants.enlighten.Plantern;
import nokunami.floral_warfare.compat.ModCheck;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class FWSculkHordeCompat {

    public static void sculkHordePurifierFunctions(Plantern plantern, Level level, BlockPos pos, Entity entity) {
        if (ModCheck.SculkHorde) {
            if (!level.isClientSide) {
                Random random = new Random();
                if (random.nextInt(200) == 0) {
                    tellServerToSpawnCursors(plantern, level, pos, entity);
                    areaOfEffect(plantern, level);
                }
            }
        }
    }

    public static void tellServerToSpawnCursors(Plantern plantern, Level level, BlockPos pos, Entity entity) {
        if (ModCheck.SculkHorde) {
            if (!level.isClientSide()) {
                level.getServer().tell(new TickTask(level.getServer().getTickCount() + 1, () -> {
                    if (entity == null || !entity.isAlive()) {
                        CursorSurfacePurifierEntity cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(100);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(4);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursor(cursor);
                    }
                }));
            }
        }
    }

    public static void areaOfEffect(Plantern plantern, Level level) {
        if (ModCheck.SculkHorde) {
            for (LivingEntity entity : EntityAlgorithms.getLivingEntitiesInBoundingBox((ServerLevel) level, plantern.getBoundingBox().inflate(10.0F))) {
                if (entity != null && EntityAlgorithms.isSculkLivingEntity.test(entity) || EntityAlgorithms.isLivingEntityAllyToSculkHorde(entity)) {
                    entity.setSecondsOnFire(60);
                    EntityAlgorithms.applyEffectToTarget(entity, MobEffects.MOVEMENT_SLOWDOWN, 60, 3);
                    EntityAlgorithms.applyEffectToTarget(entity, MobEffects.WEAKNESS, 60, 3);
                    EntityAlgorithms.applyEffectToTarget(entity, MobEffects.POISON, 60, 3);
                }
            }
        }
    }
}
