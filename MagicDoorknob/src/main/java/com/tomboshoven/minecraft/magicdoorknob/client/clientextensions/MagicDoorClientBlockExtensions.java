package com.tomboshoven.minecraft.magicdoorknob.client.clientextensions;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class MagicDoorClientBlockExtensions extends MagicDoorwayClientBlockExtensions {
    @Override
    public boolean playBreakSound(BlockState state, Level level, BlockPos pos) {
        level.playLocalSound(
                pos,
                SoundEvents.WOODEN_DOOR_CLOSE,
                SoundSource.BLOCKS,
                1.f,
                .8f,
                false
        );
        return true;
    }
}
