/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.tools;

import android.gesture.GesturePoint;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Stroke {
    private List<GesturePoint> gesturePoints = new ArrayList<>();
    private float translationY;

    public Stroke(float[] points, float translationY) {
        if (points.length > 2) {
            for (int i = 0; i < points.length / 2 - 1; i++) {
                gesturePoints.add(new GesturePoint(points[i * 2], points[i * 2 + 1], 0L));
            }
        } else {
            gesturePoints.add(new GesturePoint(points[0], points[1], 0L));
        }
        this.translationY = translationY;
    }

    public boolean isLinear() {
        boolean isLinear = false;

        Line droite = new Line(gesturePoints.get(0), gesturePoints.get(gesturePoints.size() - 1), translationY);
        Segment segment = new Segment(gesturePoints.get(0), gesturePoints.get(gesturePoints.size() - 1));

        if (droite.isClosedTo(this, segment.length() / 5)) {
            isLinear = true;
        }

        return isLinear;
    }

    public boolean isPoint() {
        return Math.abs(getLeft().x - getRight().x) < 50 && Math.abs(getTop().y - getBottom().y) < 50;
    }

    public Line extractLine() {
        return new Line(gesturePoints.get(0), gesturePoints.get(gesturePoints.size() - 1), translationY);
    }

    public GesturePoint getStart() {
        return this.gesturePoints.get(0);
    }

    public GesturePoint getEnd() {
        return this.gesturePoints.get(gesturePoints.size() - 1);
    }

    public GesturePoint getLeft() {
        GesturePoint leftGesturePoint = gesturePoints.get(0);
        for (GesturePoint point : gesturePoints) {
            if (point.x < leftGesturePoint.x) {
                leftGesturePoint = point;
            }
        }
        return leftGesturePoint;
    }

    public GesturePoint getRight() {
        GesturePoint rightGesturePoint = gesturePoints.get(0);
        for (GesturePoint point : gesturePoints) {
            if (point.x > rightGesturePoint.x) {
                rightGesturePoint = point;
            }
        }
        return rightGesturePoint;
    }

    public GesturePoint getTop() {
        GesturePoint topGesturePoint = gesturePoints.get(0);
        for (GesturePoint point : gesturePoints) {
            if (point.y < topGesturePoint.y) {
                topGesturePoint = point;
            }
        }
        return topGesturePoint;
    }

    public GesturePoint getBottom() {
        GesturePoint topGesturePoint = gesturePoints.get(0);
        for (GesturePoint point : gesturePoints) {
            if (point.y > topGesturePoint.y) {
                topGesturePoint = point;
            }
        }
        return topGesturePoint;
    }
}
