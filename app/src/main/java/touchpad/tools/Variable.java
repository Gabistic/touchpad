/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.tools;

import android.app.Application;
import android.content.Context;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Variable extends Application {
    private static Variable instance;

    private Context context;
    private ActivityReceiver receiver;

    public static synchronized Variable getInstance() {
        if (instance == null) {
            instance = new Variable();
        }
        return instance;
    }

    public void onCreate() {
        super.onCreate();
    }

}
