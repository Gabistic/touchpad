/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.tools;

import android.gesture.GesturePoint;

public class Line {
    private GesturePoint start;
    private GesturePoint end;

    // Y= aX+b
    private double a;
    private double b;

    float translationY;

    public Line(GesturePoint start, GesturePoint end, float translationY) {
        this.translationY = translationY;
        setStart(start);
        setEnd(end);

        if (end.x != start.x) {
            this.a = ((translationY - end.y) - (translationY - start.y)) / (end.x - start.x);
            this.b = (translationY - start.y) - this.a * start.x;
        } else {
            this.a = Integer.MAX_VALUE;
            this.b = start.x;
        }
    }

    public double distanceAuPoint(GesturePoint gesturePoint) {
        return this.a != Integer.MAX_VALUE ? Math.abs(a * gesturePoint.x - (translationY - gesturePoint.y) + b) / Math.sqrt(1 + a * a)
                : Math.abs(this.b - gesturePoint.x);
    }

    public boolean isClosedTo(Stroke stroke, double sensibility) {
        for (GesturePoint point : stroke.getGesturePoints()) {
            if (distanceAuPoint(point) > sensibility) {
                return false;
            }
        }

        return true;
    }

    public double getInclination() {
        return Math.toDegrees(Math.atan(this.a));
    }

    public boolean inclinationBetween(double inclinaisonMin,double inclinaisonMax) {
        return getInclination() > inclinaisonMin && getInclination() < inclinaisonMax;
    }

    public Boolean isHorizontal() {
        Boolean isHorizontal = Boolean.FALSE;

        if (Math.abs(getInclination()) < 10) {
            isHorizontal = Boolean.TRUE;
        }

        return isHorizontal;
    }

    public Boolean isVertical() {
        Boolean isVertical = Boolean.FALSE;

        if (Math.abs(getInclination()) > 80) {
            isVertical = Boolean.TRUE;
        }

        return isVertical;
    }

    public boolean isUnderLine(GesturePoint point) {
        return point.y < getA() * point.x + getB();
    }

    public boolean isOverLine(GesturePoint point) {
        return point.y > getA() * point.x + getB();
    }

    @Override
    public String toString() {
        return a + "X+" + b;
    }

    public double getA() {
        return a;
    }

    public void setA(Integer a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(Integer b) {
        this.b = b;
    }

    public GesturePoint getStart() {
        return start;
    }

    public void setStart(GesturePoint start) {
        this.start = new GesturePoint(start.x,translationY-start.y,0L);
    }

    public GesturePoint getEnd() {
        return end;
    }

    public void setEnd(GesturePoint end) {
        this.end = new GesturePoint(end.x,translationY-end.y,0L);
    }
}
