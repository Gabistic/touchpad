/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.tools;

import android.os.Handler;

public class ActivityReceiver extends Handler {

    public void sendMessage(Enum object) {
        obtainMessage(0, new Message(object, null)).sendToTarget();
    }

    public void sendMessage(Enum object, Object content) {
        obtainMessage(0, new Message(object, content)).sendToTarget();
    }

    public void sendMessage(Enum object, Object content, Object content2) {
        obtainMessage(0, new Message(object, content, content2)).sendToTarget();
    }
}
