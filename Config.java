package dev.haze;

/** Настройки (пока не сохраняются между запусками). */
public final class Config {
    public static boolean fog = true;
    public static int color = 0;
    public static int density = 1;
    public static int saturation = 0; // 0 = выкл

    public static final String[] COLOR_NAMES = {"Фиолетовый", "Розовый", "Голубой"};
    public static final float[][] COLORS = {{0.55f, 0.35f, 0.85f}, {0.95f, 0.50f, 0.75f}, {0.40f, 0.70f, 0.95f}};

    public static final String[] DENSITY_NAMES = {"Лёгкий", "Средний", "Густой"};
    public static final float[][] DISTANCES = {{32f, 192f}, {8f, 96f}, {0f, 48f}};

    public static final int[] SATURATION = {0, 130, 160, 200};
}
