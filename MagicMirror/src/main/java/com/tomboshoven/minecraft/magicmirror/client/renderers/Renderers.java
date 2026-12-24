package com.tomboshoven.minecraft.magicmirror.client.renderers;

import com.tomboshoven.minecraft.magicmirror.MagicMirrorMod;
import com.tomboshoven.minecraft.magicmirror.blocks.entities.BlockEntities;
import com.tomboshoven.minecraft.magicmirror.blocks.entities.MagicMirrorCoreBlockEntity;
import com.tomboshoven.minecraft.magicmirror.blocks.entities.MagicMirrorPartBlockEntity;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Manager of all renderers in the mod.
 */
public final class Renderers {
    private static final DeferredRegister<BlockEntityRendererProvider<?, ?>> BLOCK_ENTITY_RENDERERS = DeferredRegister.create(ClientRegistries.BLOCK_ENTITY_RENDERER, MagicMirrorMod.MOD_ID);

    static {
        BLOCK_ENTITY_RENDERERS.<BlockEntityRendererProvider<MagicMirrorCoreBlockEntity, BlockEntityMagicMirrorRendererBase.RenderState>>register(BlockEntities.MAGIC_MIRROR_CORE.getId().getPath(), () -> BlockEntityMagicMirrorCoreRenderer::new);
        BLOCK_ENTITY_RENDERERS.<BlockEntityRendererProvider<MagicMirrorPartBlockEntity, BlockEntityMagicMirrorRendererBase.RenderState>>register(BlockEntities.MAGIC_MIRROR_PART.getId().getPath(), () -> BlockEntityMagicMirrorPartRenderer::new);
    }

    private Renderers() {
    }

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY_RENDERERS.register(eventBus);
        OffModelRenderers.register(eventBus);
    }
}
