package io.github.i218.scalablesablecompat.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.LightChunkGetter;
import net.minecraft.world.level.lighting.LevelLightEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Sable builds the light engine of a sub-level plot from the light engine of its level:
 * {@code new LevelLightEngine(chunkSource, parent.blockEngine != null, parent.skyEngine != null)}.
 * ScalableLux replaces the level's engine and leaves both fields {@code null}, so the plot gets
 * an engine with no light layers and every block on a sub-level reads light 0.
 * <p>
 * This takes the layers from the dimension instead, exactly as vanilla does for a level:
 * block light always, sky light when the dimension has it. With the vanilla engine the result
 * is the same as before.
 */
@Pseudo
@Mixin(targets = "dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot", remap = false)
public abstract class ServerLevelPlotLightMixin {
    @WrapOperation(method = "<init>", at = @At(value = "NEW",
            target = "(Lnet/minecraft/world/level/chunk/LightChunkGetter;ZZ)Lnet/minecraft/world/level/lighting/LevelLightEngine;"))
    private LevelLightEngine scalable_sable_compat$layersFromDimension(LightChunkGetter getter, boolean block, boolean sky,
                                                                       Operation<LevelLightEngine> original) {
        if (getter instanceof ChunkSource source && source.getLevel() instanceof Level level) {
            return original.call(getter, true, level.dimensionType().hasSkyLight());
        }
        return original.call(getter, block, sky);
    }
}
