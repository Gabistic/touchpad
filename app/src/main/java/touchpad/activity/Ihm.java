/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.activity;


import android.gesture.GestureOverlayView;
import android.widget.RelativeLayout;

import lombok.Getter;
import lombok.Setter;
import touchpad.component.TouchpadView;
import touchpad.tools.Color;
import touchpad.tools.Screen;
import touchpad.tools.Variable;


@Getter
@Setter
public class Ihm extends RelativeLayout {
    private TouchpadView touchpadView;

    public Ihm() {
        super(Variable.getInstance().getContext());
    }

    // Initialisation des composants graphiques
    public void initialisation() {
        touchpadView = new TouchpadView();
        touchpadView.setSize(Screen.width / 2, Screen.width / 2);
        touchpadView.setX(Screen.width / 4f);
        touchpadView.setY(Screen.height / 3f * 2);
        touchpadView.setPencilColor(Color.ORANGE);
        touchpadView.setBackGroundColor(Color.BLANC_TRANSPARENT);
        touchpadView.setCornerRadiusColor(20);
        touchpadView.setStroke(1, 0xFF000000);
        touchpadView.setGestureStrokeType(GestureOverlayView.GESTURE_STROKE_TYPE_MULTIPLE);

        addView(touchpadView);
    }
}
