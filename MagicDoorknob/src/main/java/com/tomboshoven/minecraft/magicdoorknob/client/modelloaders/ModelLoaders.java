package com.tomboshoven.minecraft.magicdoorknob.client.modelloaders;

import com.mojang.serialization.MapCodec;
import com.tomboshoven.minecraft.magicdoorknob.MagicDoorknobMod;
import com.tomboshoven.minecraft.magicdoorknob.client.modelloaders.textured.TexturedBlockModelDefinition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.model.block.CustomBlockModelDefinition;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Collection of custom model loaders.
 */
public final class ModelLoaders {
    private static final DeferredRegister<MapCodec<? extends CustomBlockModelDefinition>> BLOCK_STATE_MODEL_DISPATCHER_TYPE = DeferredRegister.create(NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_DISPATCHER_TYPE, MagicDoorknobMod.MOD_ID);

    static {
        BLOCK_STATE_MODEL_DISPATCHER_TYPE.register("textured", () -> TexturedBlockModelDefinition.CODEC);
    }

    private ModelLoaders() {
    }

    public static void register(IEventBus eventBus) {
        BLOCK_STATE_MODEL_DISPATCHER_TYPE.register(eventBus);
    }
}
