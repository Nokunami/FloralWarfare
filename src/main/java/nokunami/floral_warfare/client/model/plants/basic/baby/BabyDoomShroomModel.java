package nokunami.floral_warfare.client.model.plants.basic.baby;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.animations.BabyDoomShroomAnimation;
import nokunami.floral_warfare.client.animations.DoomShroomAnimation;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.DoomShroomModel;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;
import org.jetbrains.annotations.NotNull;

public class BabyDoomShroomModel<T extends DoomShroom> extends DoomShroomModel<T> {
	
	public BabyDoomShroomModel(EntityRendererProvider.Context context) { this(context.bakeLayer(FWModelLayers.DOOM_SHROOM_BABY)); }
	
	public BabyDoomShroomModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
		PartDefinition stemBase = bone.addOrReplaceChild("stemBase", CubeListBuilder.create(), PartPose.ZERO);
		stemBase.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 18).addBox(-4, -8, -4, 8, 8, 8), PartPose.ZERO);
		PartDefinition cap = stemBase.addOrReplaceChild("cap", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -6, -6, 12, 6, 12), PartPose.offset(0, -5.5F, 0));
		cap.addOrReplaceChild("capBlink", CubeListBuilder.create().texOffs(0, 34).addBox(-6, -6, -6, 12, 6, 12), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		if (entity.canPerformActions()) {
			boolean lookingDown = headPitch > 0;
			bone.yRot += netHeadYaw * ((float)Math.PI / 180F) * 0.1F;
			float boneXRot = headPitch * ((float)Math.PI / 180F) * -0.125F;
			if (lookingDown) boneXRot = headPitch * ((float)Math.PI / 180F) * 0.5F;
			bone.xRot += boneXRot;
			cap.xRot += headPitch * ((float)Math.PI / 180F) * (lookingDown ? 0.1F : 0.5F);
			float head = Mth.clamp(headPitch * ((float) Math.PI / 180F) * 2F, -2, 0);
			if (lookingDown) head = Mth.clamp(headPitch * ((float) Math.PI / 180F) * -2F, -2, 0);
			cap.y -= head;
//            cap.y -= Mth.clamp(headPitch * ((float) Math.PI / 180F) * 2F, -2, 0);
		}
		animate(entity.spawnAnim, BabyDoomShroomAnimation.spawn, ageInTicks);
		animate(entity.idleAnim, DoomShroomAnimation.idle, ageInTicks);
		animate(entity.dyingAnim, BabyDoomShroomAnimation.deadOrDown, ageInTicks);
		animate(entity.reviveAnim, BabyDoomShroomAnimation.revive, ageInTicks);
		animate(entity.actionAnim1, DoomShroomAnimation.explode, ageInTicks);
		animate(entity.actionAnim2, DoomShroomAnimation.attack, ageInTicks);
		animate(entity.sleepStartAnim, DoomShroomAnimation.sleepStart, ageInTicks);
		animate(entity.sleepStopAnim, DoomShroomAnimation.sleepStop, ageInTicks);
		animate(entity.sleepIdleAnim, DoomShroomAnimation.sleepIdle, ageInTicks);
	}
}