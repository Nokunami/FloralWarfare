package nokunami.floral_warfare.client.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.api.client.IFloralWarfareModel;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public abstract class FWHierarchicalModel<T extends Entity> extends HierarchicalModel<T> implements IFloralWarfareModel<T> {
    private final ModelPart root;

    public FWHierarchicalModel(ModelPart rootPart) { root = rootPart; }

    @Override public @NotNull ModelPart root() { return root; }

    public void extraAnim(T entity, FWModelProperties properties) {
        root().getAllParts().forEach(ModelPart::resetPose);
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();
    }

    public List<ModelPart> blinkParts() { return ImmutableList.of(); }

    public void blink(T entity, float partialTick) {
        if (!blinkParts().isEmpty() && entity instanceof AbstractPlant plant) {
            blinkParts().forEach(p -> p.visible = plant.blink);
        }
    }
}