package com.gathin.tvhome;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/** Ishar fork: the ten Plume wallpapers ship inside the APK (assets/wallpapers).
 *  On first launch they are copied into the launcher's files dir, where the
 *  existing wallpaper machinery reads them. A collection the owner already
 *  placed there is never overwritten, and Moonlit Ridge becomes the default
 *  pick only when no pick exists yet. */
final class BundledWallpapers {
    private static final String DEFAULT_PICK = "10_Moonlit_Ridge.webp";

    private BundledWallpapers() { }

    static void extract(Context ctx) {
        try {
            File dir = Config.dir(ctx);
            if (dir == null) return;
            File collection = new File(dir, "wallpapers");
            if (!WallpaperRotation.images(collection).isEmpty()) return;
            String[] names = ctx.getAssets().list("wallpapers");
            if (names == null || names.length == 0) return;
            if (!collection.isDirectory() && !collection.mkdirs()) return;
            AssetManager assets = ctx.getAssets();
            for (String name : names) {
                File out = new File(collection, name);
                if (out.exists() && out.length() > 0) continue;
                try (InputStream in = assets.open("wallpapers/" + name);
                     OutputStream os = new FileOutputStream(out)) {
                    byte[] buf = new byte[64 * 1024];
                    int n;
                    while ((n = in.read(buf)) != -1) os.write(buf, 0, n);
                }
            }
            SharedPreferences prefs = ctx.getSharedPreferences(Config.SETTINGS_NAME, Context.MODE_PRIVATE);
            if (!prefs.contains(Config.WALLPAPER_CHOICE_KEY)) {
                prefs.edit().putString(Config.WALLPAPER_CHOICE_KEY, DEFAULT_PICK).apply();
            }
        } catch (IOException | RuntimeException ignored) {
            // Wallpapers are decoration: never let them break Home.
        }
    }
}
