package nokunami.floral_warfare.compat.sculkHorde;

import com.github.sculkhorde.common.entity.infection.CursorSurfacePurifierEntity;
import com.github.sculkhorde.core.ModConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.TickTask;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.Plantern;

import java.util.concurrent.TimeUnit;

public class FWSculkHordeCompat {

    public static void tellServerToSpawnCursors(Plantern plantern, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide()) {
            level.getServer().tell(new TickTask(level.getServer().getTickCount() + 1, () -> {
                if (entity instanceof CursorSurfacePurifierEntity cursor)
                    if (!cursor.isAlive()) {
//                        cursor = new CursorSurfacePurifierEntity(level);
                        cursor.setPos(pos.getX(), pos.getY() - 1, pos.getZ());
                        cursor.setMaxTransformations(100);
                        cursor.setMaxRange(ModConfig.SERVER.infestation_purifier_range.get());
                        cursor.setSearchIterationsPerTick(2);
                        cursor.setMaxLifeTimeMillis(TimeUnit.MINUTES.toMillis(10L));
                        cursor.setTickIntervalMilliseconds(20L);
                        level.addFreshEntity(cursor);
                        plantern.setCursorSpawned(true);
                    }
            }));
        }
    }
}
