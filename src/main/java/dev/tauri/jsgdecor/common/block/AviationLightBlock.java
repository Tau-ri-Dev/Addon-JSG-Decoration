package dev.tauri.jsgdecor.common.block;

import dev.tauri.jsgcore.common.block.ITickableBEBlock;
import dev.tauri.jsgcore.common.block.JSGTabbedBlock;
import dev.tauri.jsgcore.common.registry.helper.RegistryObjectWrapper;
import dev.tauri.jsgdecor.common.blockentity.AviationLightBE;
import dev.tauri.jsgdecor.common.registry.JSGDecorTabs;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.function.Supplier;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class AviationLightBlock extends JSGTabbedBlock implements ITickableBEBlock {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    protected final DyeColor color;

    public AviationLightBlock(DyeColor color) {
        super(Properties.copy(Blocks.GLASS).mapColor(color)
                .emissiveRendering((state, level, pos) -> state.getOptionalValue(LIT).orElse(false))
                .lightLevel(state -> state.getOptionalValue(LIT).orElse(false) ? 15 : 0)
        );
        this.color = color;
        registerDefaultState(defaultBlockState().setValue(LIT, false));
    }

    @Override
    public List<Supplier<RegistryObjectWrapper<CreativeModeTab>>> getTabs() {
        return List.of(() -> JSGDecorTabs.JSGD_FUNCTIONAL_TAB);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        super.createBlockStateDefinition(pBuilder);
        pBuilder.add(LIT);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new AviationLightBE(pPos, pState);
    }

    @Override
    @SuppressWarnings("deprecation")
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return Shapes.box(3 / 16.0, 0, 3 / 16.0, 13 / 16.0, 10 / 16.0, 13 / 16.0);
    }
}
