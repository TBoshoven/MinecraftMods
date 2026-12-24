package com.tomboshoven.minecraft.magicmirror.blocks.entities;

import com.tomboshoven.minecraft.magicmirror.MagicMirrorMod;
import com.tomboshoven.minecraft.magicmirror.blocks.Blocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Collection of all block entities in the mod.
 */
public final class BlockEntities {
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MagicMirrorMod.MOD_ID);

    /**
     * Core that has all the actual logic.
     */
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MagicMirrorCoreBlockEntity>> MAGIC_MIRROR_CORE =
            BLOCK_ENTITIES.register("magic_mirror_core", () -> new BlockEntityType<>(MagicMirrorCoreBlockEntity::new, Blocks.MAGIC_MIRROR_CORE.get()));
    /**
     * Parts that defer logic to the core.
     */
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MagicMirrorPartBlockEntity>> MAGIC_MIRROR_PART =
            BLOCK_ENTITIES.register("magic_mirror_part", () -> new BlockEntityType<>(MagicMirrorPartBlockEntity::new, Blocks.MAGIC_MIRROR_PART.get()));

    private BlockEntities() {
    }

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
