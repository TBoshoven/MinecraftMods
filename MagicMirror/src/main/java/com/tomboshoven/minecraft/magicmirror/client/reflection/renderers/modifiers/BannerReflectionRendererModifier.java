package com.tomboshoven.minecraft.magicmirror.client.reflection.renderers.modifiers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.tomboshoven.minecraft.magicmirror.client.reflection.renderers.ReflectionRendererBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.Holder;
import net.minecraft.util.CommonColors;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

public class BannerReflectionRendererModifier<E extends Entity> extends ReflectionRendererModifier<E> {
    // Texture coordinates of the rendered banner in the banner texture
    private static final float BANNER_TEXTURE_START_U = 0, BANNER_TEXTURE_END_U = 22f / 64f;
    private static final float BANNER_TEXTURE_START_V = 0, BANNER_TEXTURE_END_V = 41f / 64f;

    private final DyeColor baseColor;
    private final BannerPatternLayers bannerPatternLayers;

    public BannerReflectionRendererModifier(ReflectionRendererBase<E> baseRenderer, DyeColor baseColor, BannerPatternLayers bannerPatternLayers) {
        super(baseRenderer);

        this.baseColor = baseColor;
        this.bannerPatternLayers = bannerPatternLayers;
    }

    @Override
    public void submit(float facing, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        super.submit(facing, submitNodeCollector, cameraRenderState);

        PoseStack poseStack = new PoseStack();
        AtlasManager atlasManager = Minecraft.getInstance().getAtlasManager();
        SpriteId baseSpriteId = Sheets.BANNER_BASE;
        RenderType baseRenderType = baseSpriteId.renderType(RenderTypes::bannerPattern);
        TextureAtlasSprite baseSprite = atlasManager.get(baseSpriteId);

        submitNodeCollector.submitCustomGeometry(poseStack, baseRenderType, (pose, vertexConsumer) -> submitLayer(vertexConsumer, baseSprite, baseColor));

        for (BannerPatternLayers.Layer layer : bannerPatternLayers.layers()) {
            Holder<BannerPattern> bannerPattern = layer.pattern();
            SpriteId layerSpriteId = Sheets.getBannerSprite(bannerPattern);
            RenderType layerRenderType = layerSpriteId.renderType(RenderTypes::bannerPattern);
            TextureAtlasSprite layerSprite = atlasManager.get(layerSpriteId);

            submitNodeCollector.submitCustomGeometry(poseStack, layerRenderType, (pose, vertexConsumer) -> submitLayer(vertexConsumer, layerSprite, layer.color()));
        }
    }

    private static void submitLayer(VertexConsumer vertexConsumer, TextureAtlasSprite sprite, DyeColor color) {
        int rgb = CommonColors.TEXTURE_TINT_COLORS.pick(color);

        // Draw a simple quad
        // Perspective is 90 degrees, so width should be distance for a perfect fit
        float startU = sprite.getU(BANNER_TEXTURE_START_U);
        float startV = sprite.getV(BANNER_TEXTURE_START_V);
        float endU = sprite.getU(BANNER_TEXTURE_END_U);
        float endV = sprite.getV(BANNER_TEXTURE_END_V);
        vertexConsumer.addVertex(0, 0, -16).setColor(rgb).setUv(startU, startV).setOverlay(OverlayTexture.NO_OVERLAY).setLight(0x00f000f0).setNormal(0, 0, 1);
        vertexConsumer.addVertex(1, 0, -16).setColor(rgb).setUv(endU, startV).setOverlay(OverlayTexture.NO_OVERLAY).setLight(0x00f000f0).setNormal(0, 0, 1);
        vertexConsumer.addVertex(1, 1, -16).setColor(rgb).setUv(endU, endV).setOverlay(OverlayTexture.NO_OVERLAY).setLight(0x00f000f0).setNormal(0, 0, 1);
        vertexConsumer.addVertex(0, 1, -16).setColor(rgb).setUv(startU, endV).setOverlay(OverlayTexture.NO_OVERLAY).setLight(0x00f000f0).setNormal(0, 0, 1);
    }
}
