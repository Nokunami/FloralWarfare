package nokunami.floral_warfare.api.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class ModelGetter {

    public static EntityModel<?> getModelFromType(EntityType<?> type, Level clientLevel) {
        Entity dummyEntity = type.create(clientLevel);
        if (dummyEntity == null) return null;
        EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        EntityRenderer<?> renderer = dispatcher.getRenderer(dummyEntity);
        if (renderer instanceof LivingEntityRenderer<?, ?> livingRenderer)
            return livingRenderer.getModel();
        return null;
    }

    public interface ModelPartLookup { @Nullable ModelPart getPart(String name); }
}