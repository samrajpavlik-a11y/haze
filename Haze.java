package dev.haze;

import dev.haze.mixin.GameRendererAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class Haze implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyBinding menu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Haze menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyBinding.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menu.wasPressed()) client.setScreen(new MenuScreen());
        });
    }

    public static void applySaturation() {
        MinecraftClient client = MinecraftClient.getInstance();
        int value = Config.SATURATION[Config.saturation];
        if (value == 0) {
            client.gameRenderer.clearPostProcessor();
        } else {
            ((GameRendererAccessor) client.gameRenderer)
                    .haze$setPostProcessor(Identifier.of("haze", "saturation_" + value));
        }
    }
}
