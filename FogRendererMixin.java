package dev.haze.mixin;

import dev.haze.Config;
import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Подменяет значения тумана перед записью в буфер шейдера. */
@Mixin(FogRenderer.class)
public class FogRendererMixin {
    private static final String TARGET = "applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V";

    @ModifyVariable(method = TARGET, at = @At("HEAD"), argsOnly = true)
    private Vector4f haze$color(Vector4f original) {
        if (!Config.fog) return original;
        float[] c = Config.COLORS[Config.color];
        return new Vector4f(c[0], c[1], c[2], original.w);
    }

    // float-аргументы по порядку: 0 = environmentalStart, 1 = environmentalEnd

    @ModifyVariable(method = TARGET, at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float haze$start(float original) {
        return Config.fog ? Config.DISTANCES[Config.density][0] : original;
    }

    @ModifyVariable(method = TARGET, at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float haze$end(float original) {
        return Config.fog ? Config.DISTANCES[Config.density][1] : original;
    }
}
