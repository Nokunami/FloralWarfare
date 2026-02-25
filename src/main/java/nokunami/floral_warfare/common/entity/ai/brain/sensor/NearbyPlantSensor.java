package nokunami.floral_warfare.common.entity.ai.brain.sensor;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.minecraft.world.entity.player.Player;
import net.tslat.smartbrainlib.api.core.sensor.ExtendedSensor;
import net.tslat.smartbrainlib.api.core.sensor.PredicateSensor;
import net.tslat.smartbrainlib.object.SquareRadius;
import net.tslat.smartbrainlib.util.BrainUtils;
import net.tslat.smartbrainlib.util.EntityRetrievalUtil;
import net.tslat.smartbrainlib.util.SensoryUtils;
import nokunami.floral_warfare.common.registries.FWSensors;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class NearbyPlantSensor <E extends LivingEntity> extends PredicateSensor<Player, E> {
    private static final List<MemoryModuleType<?>> MEMORIES;
    protected @Nullable SquareRadius radius = null;

    public NearbyPlantSensor() {
        super((player, entity) -> !player.isSpectator());
    }

    public NearbyPlantSensor<E> setRadius(double radius) {
        return this.setRadius(radius, radius);
    }

    public NearbyPlantSensor<E> setRadius(double xz, double y) {
        this.radius = new SquareRadius(xz, y);
        return this;
    }

    public List<MemoryModuleType<?>> memoriesUsed() {
        return MEMORIES;
    }

    public SensorType<? extends ExtendedSensor<?>> type() {
        return FWSensors.NEARBY_PLANT.get();
    }

    protected void doTick(ServerLevel level, E entity) {
        SquareRadius radius = this.radius;
        if (radius == null) {
            double dist = entity.getAttributeValue(Attributes.FOLLOW_RANGE);
            radius = new SquareRadius(dist, dist);
        }

        List<Player> players = EntityRetrievalUtil.getPlayers(level, radius.inflateAABB(entity.getBoundingBox()), (player) -> this.predicate().test(player, entity));
        Objects.requireNonNull(entity);
        players.sort(Comparator.comparingDouble(entity::distanceToSqr));
        List<Player> targetablePlayers = new ObjectArrayList(players);
        targetablePlayers.removeIf((pl) -> !isEntityTargetable(entity, pl));
        List<Player> attackablePlayers = new ObjectArrayList(targetablePlayers);
        attackablePlayers.removeIf((pl) -> !SensoryUtils.isEntityAttackable(entity, pl));
        BrainUtils.setMemory(entity, MemoryModuleType.NEAREST_PLAYERS, players);
        BrainUtils.setMemory(entity, MemoryModuleType.NEAREST_VISIBLE_PLAYER, targetablePlayers.isEmpty() ? null : targetablePlayers.get(0));
        BrainUtils.setMemory(entity, MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER, attackablePlayers.isEmpty() ? null : attackablePlayers.get(0));
    }

    static {
        MEMORIES = ObjectArrayList.of(MemoryModuleType.NEAREST_PLAYERS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_ATTACKABLE_PLAYER);
    }
}