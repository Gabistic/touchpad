/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.tools;


import android.gesture.GesturePoint;
import android.graphics.Point;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Segment {
    private GesturePoint pointA;
    private GesturePoint pointB;

    public Segment(GesturePoint pointA, GesturePoint pointB) {
        this.pointA = pointA;
        this.pointB = pointB;
    }

    public float length() {
        return (float)Math.sqrt(Math.pow(Math.abs(pointA.x - pointB.x), 2) + Math.pow(Math.abs(pointA.y - pointB.y), 2));
    }

    public static float length(Point pointA, Point pointB) {
        return (float)Math.sqrt(Math.pow(Math.abs(pointA.x - pointB.x), 2) + Math.pow(Math.abs(pointA.y - pointB.y), 2));
    }

    public GesturePoint getCenter() {
        return new GesturePoint((pointA.x+ pointB.x)/2,(pointA.y+ pointB.y)/2,0L);
    }

    public static boolean areSecants(Segment segment1,Segment segment2,float translationY){
        Line line1 =new Line(segment1.getPointA(),segment1.getPointB(),translationY);
        Line line2 =new Line(segment2.getPointA(),segment2.getPointB(),translationY);

        return (line1.isUnderLine(line2.getStart()) && line1.isOverLine(line2.getEnd()) && line2.isUnderLine(line1.getStart()) && line2.isOverLine(line1.getEnd()))
                || (line1.isUnderLine(line2.getStart()) && line1.isOverLine(line2.getEnd()) && line2.isUnderLine(line1.getEnd()) && line2.isOverLine(line1.getStart()))
                || (line1.isOverLine(line2.getStart()) && line1.isUnderLine(line2.getEnd()) && line2.isUnderLine(line1.getStart()) && line2.isOverLine(line1.getEnd()))
                || (line1.isOverLine(line2.getStart()) && line1.isUnderLine(line2.getEnd()) && line2.isUnderLine(line1.getEnd()) && line2.isOverLine(line1.getStart()));
    }
}
