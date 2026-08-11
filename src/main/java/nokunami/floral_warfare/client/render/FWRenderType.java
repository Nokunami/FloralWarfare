package nokunami.floral_warfare.client.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;

import java.util.function.BiFunction;
import java.util.function.Function;

public class FWRenderType extends RenderType {

    public FWRenderType(String pName, VertexFormat pFormat, VertexFormat.Mode pMode, int pBufferSize, boolean pAffectsCrumbling, boolean pSortOnUpload, Runnable pSetupState, Runnable pClearState) {
        super(pName, pFormat, pMode, pBufferSize, pAffectsCrumbling, pSortOnUpload, pSetupState, pClearState);
    }

    public static RenderType outlineTest(ResourceLocation location) {
        return TestRenderTypes.OUTLINE.apply(location);
    }

    public static RenderType entityTranslucentEmissive(ResourceLocation pLocation, boolean pOutline) {
        return TestRenderTypes.ENTITY_TRANSLUCENT_EMISSIVE_OUTLINE.apply(pLocation, pOutline);
    }
    public static RenderType entityEmissive(ResourceLocation pLocation, boolean pOutline) {
        return TestRenderTypes.ENTITY_EMISSIV.apply(pLocation, pOutline);
    }

    // Credits: Bosses Unleashed https://github.com/min2222/Bosses-Unleashed/blob/main/src/main/java/com/min01/unleashed/misc/UnleashedRenderType.java
    public static RenderType noShading(ResourceLocation p_110489_) {
        RenderStateShard.TextureStateShard renderstateshard$texturestateshard = new RenderStateShard.TextureStateShard(p_110489_, false, false);
        return create("no_shading", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, false, true,
                RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_ENERGY_SWIRL_SHADER)
                        .setTextureState(renderstateshard$texturestateshard)
                        .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                        .setWriteMaskState(COLOR_DEPTH_WRITE)
                        .setLayeringState(VIEW_OFFSET_Z_LAYERING)
                        .createCompositeState(false));
    }

    public static RenderType noShadingNoCull(ResourceLocation p_110489_) {
        RenderStateShard.TextureStateShard renderstateshard$texturestateshard = new RenderStateShard.TextureStateShard(p_110489_, false, false);
        return create("no_shading", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, false, true,
                RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_ENERGY_SWIRL_SHADER)
                        .setTextureState(renderstateshard$texturestateshard)
                        .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                        .setWriteMaskState(COLOR_DEPTH_WRITE)
                        .setCullState(NO_CULL)
                        .setLayeringState(VIEW_OFFSET_Z_LAYERING)
                        .createCompositeState(false));
    }

    /**
     * RenderType counterpart to ElectricChainParticle.ADDITIVE. Particles use
     * ParticleRenderType (its own tiny interface with just begin()/end()), which
     * only works with the particle system's own render loop — entity render
     * layers (like ElectricArcLayer) need an actual RenderType instead, since
     * that's what MultiBufferSource.getBuffer(...) expects. The GL state is the
     * same idea in both: additive blending (colors sum instead of one layer
     * painting over another) plus a LEQUAL depth test with depth writes on
     * (rather than vanilla's disabled depth mask for translucent things), so a
     * wide faint outline pass and a narrow bright core pass sharing nearly the
     * same depth don't cause one to reject the other, and the bolt still
     * correctly occludes things (like clouds) drawn after it in the frame.
     */
    public static RenderType additive(ResourceLocation p_110489_) {
        RenderStateShard.TextureStateShard textureStateShard = new RenderStateShard.TextureStateShard(p_110489_, false, false);
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(RENDERTYPE_ENERGY_SWIRL_SHADER)
                .setTextureState(textureStateShard)
                .setTransparencyState(RenderStateShard.ADDITIVE_TRANSPARENCY)
//                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setWriteMaskState(COLOR_DEPTH_WRITE)
                .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
                .setCullState(NO_CULL)
                .setLayeringState(VIEW_OFFSET_Z_LAYERING)
                .createCompositeState(false);
        return create("electric_additive", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, false, true, compositeState);
    }

    public static RenderType cutoutNoCullZOffsetTranslucent(ResourceLocation p_110489_) {
        RenderStateShard.TextureStateShard textureStateShard = new RenderStateShard.TextureStateShard(p_110489_, false, false);
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(RENDERTYPE_ENTITY_CUTOUT_NO_CULL_Z_OFFSET_SHADER)
                .setTextureState(textureStateShard)
                .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                .setCullState(NO_CULL)
                .setLightmapState(LIGHTMAP)
                .setOverlayState(OVERLAY)
                .setLayeringState(VIEW_OFFSET_Z_LAYERING)
                .createCompositeState(true);
        return create("plant_cosmetic", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, false, true, compositeState);
    }

    protected static final RenderStateShard.TransparencyStateShard TEST_TRANSPARENCY = new RenderStateShard.TransparencyStateShard("test_transparency", () -> {
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    }, () -> {
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    });

    private static class TestRenderTypes {

        private static ShaderInstance testOutline;

        private static final ShaderStateShard FWRENDERTYPE_OUTLINE = new ShaderStateShard(() -> testOutline);
        private static final ShaderStateShard FWRENDERTYPE_TEST = new ShaderStateShard(() -> testOutline);


        private static final BiFunction<ResourceLocation, Boolean, RenderType> ENTITY_TRANSLUCENT_EMISSIVE_OUTLINE = Util.memoize((resLoc, outline) -> {
            RenderType.CompositeState rendertype$compositestate = RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_EMISSIVE_SHADER)
                    .setTextureState(new RenderStateShard.TextureStateShard(resLoc, false, false))
//                    .setCullState(NO_CULL)
                    .setOverlayState(RenderStateShard.OVERLAY)
                    .setLayeringState(RenderStateShard.NO_LAYERING)
                    .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                    .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                    .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
                    .createCompositeState(outline);
            return create("translucent_emissive_outline", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, true, true, rendertype$compositestate);
        });

        private static final BiFunction<ResourceLocation, Boolean, RenderType> ENTITY_EMISSIV = Util.memoize((resLoc, outline) -> {
            RenderType.CompositeState rendertype$compositestate = RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_EMISSIVE_SHADER)
                    .setTextureState(new RenderStateShard.TextureStateShard(resLoc, false, false))
//                    .setCullState(NO_CULL)
                    .setOverlayState(RenderStateShard.OVERLAY)
                    .setLayeringState(RenderStateShard.POLYGON_OFFSET_LAYERING)
                    .setTransparencyState(RenderStateShard.ADDITIVE_TRANSPARENCY)
                    .setDepthTestState(RenderStateShard.EQUAL_DEPTH_TEST)
                    .createCompositeState(outline);
            return create("transparent_outline", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, true, true, rendertype$compositestate);
        });

        public static Function<ResourceLocation, RenderType> OUTLINE = Util.memoize(TestRenderTypes::testOutlineRender);

        private static RenderType testOutlineRender(ResourceLocation location) {
            RenderType.CompositeState rendertype$state = RenderType.CompositeState.builder()
                    .setShaderState(FWRENDERTYPE_OUTLINE)
                    .setTextureState(new RenderStateShard.TextureStateShard(location, false, false))
                    .setTransparencyState(RenderStateShard.NO_TRANSPARENCY)
                    .setLightmapState(RenderStateShard.NO_LIGHTMAP)
                    .setOverlayState(RenderStateShard.NO_OVERLAY)
                    .createCompositeState(true);
            return create("test_outline", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, true, false, rendertype$state);
        }

        private static RenderType invertedHull(ResourceLocation location) {
            RenderType.CompositeState rendertype$state = RenderType.CompositeState.builder()
                    .setShaderState(FWRENDERTYPE_OUTLINE)
                    .setTextureState(new RenderStateShard.TextureStateShard(location, false, false))
                    .setTransparencyState(RenderStateShard.NO_TRANSPARENCY)
                    .setLightmapState(RenderStateShard.NO_LIGHTMAP)
                    .setOverlayState(RenderStateShard.NO_OVERLAY)
                    .createCompositeState(true);
            return create("test_outline", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, true, false, rendertype$state);
        }
    }
}