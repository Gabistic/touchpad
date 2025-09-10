/*
 * Copyright (c) 2021.
 *
 * Gabistic Premier
 */

package touchpad.tools;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

public class Screen {
    public static int width;
    public static int height;

    static {
        DisplayMetrics dm = new DisplayMetrics();
        Display display = ((WindowManager) Variable.getInstance().getContext().getSystemService(Context.WINDOW_SERVICE)).getDefaultDisplay();
        display.getMetrics(dm);
        width = dm.widthPixels;
        height = dm.heightPixels;
    }
}
