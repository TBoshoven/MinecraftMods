package com.tomboshoven.minecraft.magicmirror.client.reflection;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.textures.FilterMode;
import net.minecraft.client.renderer.texture.TextureResources;

import java.util.Objects;

/**
 * Simple wrapper around a render target to a texture, so we can use it with the texture manager.
 */
public class ReflectionTexture implements AutoCloseable {
    private static int textureCount;

    /**
     * The frame buffer which is used for rendering the reflection to and subsequently rendering it into the world.
     */
    private final RenderTarget renderTarget;

    ReflectionTexture(int width, int height) {
        renderTarget = new TextureTarget(String.format("reflection%d", textureCount++), width, height, GpuFormat.RGBA8_UNORM, GpuFormat.D32_FLOAT);
    }

    @Override
    public void close() {
        renderTarget.destroyBuffers();
    }

    TextureResources colorResources() {
        return new TextureResources(Objects.requireNonNull(renderTarget.getColorTexture()), Objects.requireNonNull(renderTarget.getColorTextureView()), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
    }

    TextureResources depthResources() {
        return new TextureResources(Objects.requireNonNull(renderTarget.getDepthTexture()), Objects.requireNonNull(renderTarget.getDepthTextureView()), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
    }
}
