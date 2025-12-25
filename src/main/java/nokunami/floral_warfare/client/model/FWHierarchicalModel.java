package nokunami.floral_warfare.client.model;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.world.entity.Entity;

public abstract class FWHierarchicalModel<T extends Entity> extends HierarchicalModel<T> implements IFloralWarfareModel<T> {

    public abstract void extraAnim(T entity, float limbSwing, float limbSwingAmount, float bodyRot, float bodyRotAmount, float fall, float partialTicks, float ageInTicks);
}
