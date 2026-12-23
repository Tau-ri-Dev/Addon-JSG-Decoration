package dev.tauri.jsgdecor.common.blockentity;

import dev.tauri.jsgcore.common.blockentity.ITickable;
import dev.tauri.jsgcore.common.blockentity.JSGBlockEntity;
import dev.tauri.jsgdecor.common.block.AviationLightBlock;
import dev.tauri.jsgdecor.common.registry.JSGDecorBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class AviationLightBE extends JSGBlockEntity implements ITickable {
    public static final int LIT_TIME = 60; // ticks

    public AviationLightBE(BlockPos pPos, BlockState pBlockState) {
        super(JSGDecorBlockEntities.AVIATION_LIGHT.get(), pPos, pBlockState);
    }

    @Override
    public void tick(@NotNull Level level) {
        if (level.isClientSide()) return;
        var pos = getBlockPos();
        var state = level.getBlockState(pos);
        var hash = pos.asLong();
        var randInt = RandomSource.create(hash).nextInt(LIT_TIME);
        if (((level.getGameTime() - randInt) % LIT_TIME) != 0) return;
        level.setBlock(pos, state.cycle(AviationLightBlock.LIT), 3);
    }
}
