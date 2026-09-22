package nokunami.floral_warfare.common.entity.plants.evolvedPlants;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.level.Level;
import net.tslat.smartbrainlib.api.SmartBrainOwner;
import net.tslat.smartbrainlib.api.core.BrainActivityGroup;
import net.tslat.smartbrainlib.api.core.SmartBrainProvider;
import net.tslat.smartbrainlib.api.core.behaviour.custom.look.LookAtTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.move.FollowOwner;
import net.tslat.smartbrainlib.api.core.behaviour.custom.move.MoveToWalkTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.InvalidateAttackTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.SetPlayerLookTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.SetRandomLookTarget;
import net.tslat.smartbrainlib.api.core.behaviour.custom.target.TargetOrRetaliate;
import net.tslat.smartbrainlib.api.core.sensor.ExtendedSensor;
import net.tslat.smartbrainlib.api.core.sensor.vanilla.HurtBySensor;
import net.tslat.smartbrainlib.api.core.sensor.vanilla.NearbyLivingEntitySensor;
import net.tslat.smartbrainlib.api.core.sensor.vanilla.NearbyPlayersSensor;
import nokunami.floral_warfare.common.entity.ai.brain.task.move.PlantFollowOwner;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public abstract class EvolvedPlant extends AbstractPlant implements SmartBrainOwner<EvolvedPlant> {

    public EvolvedPlant(EntityType<? extends EvolvedPlant> type, Level level) { super(type, level); }

    @Override protected Brain.@NotNull Provider<?> brainProvider() { return new SmartBrainProvider<>(this); }

    @Override
    public List<? extends ExtendedSensor<? extends EvolvedPlant>> getSensors() {
        return ObjectArrayList.of(
                new NearbyPlayersSensor<>(),
                new NearbyLivingEntitySensor<>(),
                new HurtBySensor<>()
        );
    }

    @Override
    public BrainActivityGroup<? extends EvolvedPlant> getCoreTasks() {
        return BrainActivityGroup.coreTasks(
                new LookAtTarget<>(),
                new MoveToWalkTarget<>(),
                new PlantFollowOwner<>()
        );
    }

    @Override
    public BrainActivityGroup<? extends EvolvedPlant> getIdleTasks() {
        return BrainActivityGroup.idleTasks(
                new TargetOrRetaliate<>(),
                new SetPlayerLookTarget<>(),
                new SetRandomLookTarget<>()
        );
    }

    @Override
    public BrainActivityGroup<? extends EvolvedPlant> getFightTasks() {
        return BrainActivityGroup.fightTasks(
                new InvalidateAttackTarget<>()/*,
                new FirstApplicableBehaviour<>()*/
        );
    }

    @Override protected void customServerAiStep() { tickBrain(this); }

    @Override public boolean canPerformMitosis() { return false; }
}