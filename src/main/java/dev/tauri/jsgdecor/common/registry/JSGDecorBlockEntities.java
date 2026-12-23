package dev.tauri.jsgdecor.common.registry;

import dev.tauri.jsgcore.common.registry.helper.RegistryHelper;
import dev.tauri.jsgcore.common.registry.helper.RegistryObjectWrapper;
import dev.tauri.jsgdecor.JSGDecor;
import dev.tauri.jsgdecor.common.block.BrazierType;
import dev.tauri.jsgdecor.common.blockentity.AviationLightBE;
import dev.tauri.jsgdecor.common.blockentity.BrazierBE;
import net.minecraft.Util;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class JSGDecorBlockEntities {
    public static final Map<BrazierType, RegistryObjectWrapper<BlockEntityType<BrazierBE>>> BRAZIERS = BrazierType.registerBEs();
    public static final RegistryObjectWrapper<BlockEntityType<AviationLightBE>> AVIATION_LIGHT = JSGDecor.REGISTRY_HELPER.be().register("aviation_obstruction_light", RegistryHelper.beSupplier(
            AviationLightBE::new,
            Util.make(new ArrayList<>(), list -> Arrays.stream(DyeColor.values())
                    .forEach(color -> list.add(() -> JSGDecorBlocks.AVIATION_LIGHTS.get(color).get())))
    ));

    public static void init() {
        JSGDecor.REGISTRY_HELPER.beRenderers(() -> Util.make(new ArrayList<>(), (list) -> {
            BrazierType.registerBERs(list::add);
        }));
    }
}
