/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.activity;

import android.os.Message;
import android.util.Log;

import touchpad.tools.ActivityReceiver;
import touchpad.tools.Variable;

public class Receiver extends ActivityReceiver {
    @Override
    public void handleMessage(Message mail) {
        Activity activity = (Activity) Variable.getInstance().getContext();
        touchpad.tools.Message message = (touchpad.tools.Message) mail.obj;

        switch ((Event) message.getObject()) {

            case TOAST_CHARACTER:
                activity.toast((Character) message.getContent());
                break;

            default:
                Log.d("SWITCH CASE", "Any match for " + message.getObject());
        }
    }
}
