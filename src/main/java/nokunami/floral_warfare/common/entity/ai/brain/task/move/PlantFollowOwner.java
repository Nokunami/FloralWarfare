package nokunami.floral_warfare.common.entity.ai.brain.task.move;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.tslat.smartbrainlib.api.core.behaviour.custom.move.FollowEntity;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class PlantFollowOwner<E extends AbstractPlant> extends FollowEntity<E, LivingEntity> {
    protected LivingEntity owner = null;

    public PlantFollowOwner() {
        following(this::getOwner);
        teleportToTargetAfter(12.0F);
    }

    protected LivingEntity getOwner(E entity) {
        if (owner == null) owner = entity.getOwner();
        if (owner != null && owner.isRemoved()) owner = null;
        return owner;
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, E entity) {
        return super.checkExtraStartConditions(level, entity) && !entity.isOrderedToSit() && entity.isAbleToMove();
    }
}