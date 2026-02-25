package nokunami.floral_warfare.client.model;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

public abstract class FWHierarchicalModel<T extends Entity> extends HierarchicalModel<T> implements IFloralWarfareModel<T> {

    @Override
    public void resetPosRot(float partialTicks, T entity) {
        root().getAllParts().forEach(ModelPart::resetPose);
    }

    public abstract void extraAnim(T entity, FWModelProperties properties);
}
