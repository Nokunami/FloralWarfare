package nokunami.floral_warfare.client.model.blocks;

import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.function.Function;

public abstract class FWBlockEntityModel<T extends BlockEntity> extends Model {

    public FWBlockEntityModel(Function<ResourceLocation, RenderType> renderType) { super(renderType); }

    public abstract void setupAnim(T block, float ageInTicks, float partialTick);
}
