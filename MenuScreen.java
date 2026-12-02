package dev.haze;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    public MenuScreen() { super(Text.literal("Haze Visuals")); }

    @Override
    protected void init() {
        add(0, "Туман: " + (Config.fog ? "вкл" : "выкл"), () -> Config.fog = !Config.fog);
        add(1, "Цвет: " + Config.COLOR_NAMES[Config.color], () -> Config.color = (Config.color + 1) % 3);
        add(2, "Плотность: " + Config.DENSITY_NAMES[Config.density], () -> Config.density = (Config.density + 1) % 3);
        int s = Config.SATURATION[Config.saturation];
        add(3, "Сатурация: " + (s == 0 ? "выкл" : s + "%"), () -> {
            Config.saturation = (Config.saturation + 1) % Config.SATURATION.length;
            Haze.applySaturation();
        });
    }

    private void add(int row, String label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
            action.run();
            clearAndInit();
        }).dimensions(width / 2 - 90, height / 2 - 48 + row * 24, 180, 20).build());
    }

    @Override
    public boolean shouldPause() { return false; }
}
