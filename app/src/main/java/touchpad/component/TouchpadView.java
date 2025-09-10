/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.component;


import static touchpad.activity.Event.TOAST_CHARACTER;

import android.gesture.Gesture;
import android.gesture.GestureOverlayView;
import android.gesture.GestureOverlayView.OnGestureListener;
import android.gesture.GesturePoint;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

import org.apache.commons.collections4.CollectionUtils;

import java.util.Objects;

import touchpad.tools.Character;
import touchpad.tools.Line;
import touchpad.tools.Segment;
import touchpad.tools.Stroke;
import touchpad.tools.Variable;

public class TouchpadView extends GestureOverlayView implements OnGestureListener {
    private final GradientDrawable gradientDrawable = new GradientDrawable();
    private Stroke stroke1;
    private Stroke stroke2;
    private Stroke stroke3;
    private final CountDownTimer countDownTimer;

    public TouchpadView() {
        super(Variable.getInstance().getContext());
        addOnGestureListener(this);
        setBackground(gradientDrawable);
        this.countDownTimer = new CountDownTimer(420, 1) {
            @Override
            public void onTick(long l) {

            }

            @Override
            public void onFinish() {
                Variable.getInstance().getReceiver().sendMessage(TOAST_CHARACTER, ' ');
            }
        };
    }

    public void setSize(int width, int height) {
        setLayoutParams(new RelativeLayout.LayoutParams(width, height));
    }

    public void setPencilColor(int color) {
        addOnGesturePerformedListener(new OnGesturePerformedListener() {

            @Override
            public void onGesturePerformed(GestureOverlayView overlay, Gesture gesture) {
                //Just for changing color
            }
        });
        setUncertainGestureColor(color);
        setGestureColor(color);
    }

    public void setBackGroundColor(int color) {
        gradientDrawable.setColor(color);
    }

    public void setCornerRadiusColor(int cornerRadius) {
        gradientDrawable.setCornerRadius(cornerRadius);
        gradientDrawable.setStroke(1, Color.BLACK);
    }

    public void setStroke(int width, int color) {
        gradientDrawable.setStroke(width, color);
    }

    @Override
    public void onGesture(GestureOverlayView overlay, MotionEvent event) {
        //Just for overriding onGestureEnded
    }

    @Override
    public void onGestureCancelled(GestureOverlayView overlay, MotionEvent event) {
        //Just for overriding onGestureEnded
    }

    @Override
    public void onGestureStarted(GestureOverlayView overlay, MotionEvent event) {
        countDownTimer.cancel();
    }

    @Override
    public void onGestureEnded(GestureOverlayView overlay, MotionEvent event) {
        java.lang.Character operator;

        if (overlay.getGesture().getStrokesCount() == 1) {
            stroke1 = new Stroke(overlay.getGesture().getStrokes().get(0).points, getHeight());
            stroke2 = null;
        }

        if (overlay.getGesture().getStrokesCount() == 2) {
            stroke2 = new Stroke(overlay.getGesture().getStrokes().get(1).points, getHeight());
            stroke3 = null;
        }

        if (overlay.getGesture().getStrokesCount() == 3) {
            stroke3 = new Stroke(overlay.getGesture().getStrokes().get(2).points, getHeight());
        }

        operator = recognizeCharacter(stroke1, stroke2, stroke3);

        if (operator != null) {
            Variable.getInstance().getReceiver().sendMessage(TOAST_CHARACTER, operator);
        } else {
            countDownTimer.start();
        }
    }


    private java.lang.Character recognizeCharacter(Stroke stroke1, Stroke stroke2, Stroke stroke3) {
        java.lang.Character character = null;

        // S'il y a 1 trait
        if (!Objects.isNull(stroke1) && Objects.isNull(stroke2) && Objects.isNull(stroke3) && CollectionUtils.isNotEmpty(stroke1.getGesturePoints())) {
            character = recognizeDrawWithOneStroke(stroke1);
        } // S'il y a 2 traits
        else if (!Objects.isNull(stroke1) && !Objects.isNull(stroke2) && Objects.isNull(stroke3) && CollectionUtils.isNotEmpty(stroke2.getGesturePoints())) {
            character = recognizeDrawWithTwoStrokes(stroke1, stroke2);
        } else if (!Objects.isNull(stroke1) && !Objects.isNull(stroke2) && !Objects.isNull(stroke3) && CollectionUtils.isNotEmpty(stroke3.getGesturePoints())) {
            character = recognizeDrawWithThreeStrokes(stroke1, stroke2, stroke3);
        }


        return character;
    }

    private java.lang.Character recognizeDrawWithOneStroke(Stroke stroke1) {
        java.lang.Character character = null;

        Line line1 = stroke1.extractLine();

        Segment segment1 = new Segment(line1.getStart(), line1.getEnd());
        Line part1 = new Line(stroke1.getStart(), stroke1.getTop(), 0L);
        Line part2 = new Line(stroke1.getTop(), stroke1.getEnd(), 0L);
        Line part3 = new Line(stroke1.getStart(), stroke1.getBottom(), 0L);
        Line part4 = new Line(stroke1.getBottom(), stroke1.getEnd(), 0L);

        if (line1.isHorizontal()) {

            if (line1.isClosedTo(stroke1, segment1.length() / 5)) {
                if (line1.getStart().y > getHeight() / 3) {
                    character = Character.MINUS;
                } else {
                    character = Character.CONCATENATION;
                }
            }

            if (part1.inclinationBetween(25, 75) && part2.inclinationBetween(-75, -25)
                    && (Math.abs(stroke1.getTop().y - stroke1.getStart().y) > Math.abs(stroke1.getEnd().x - stroke1.getStart().x) / 3) &&
                    (Math.abs(segment1.getCenter().x - stroke1.getTop().x) < Math.abs(stroke1.getEnd().x - stroke1.getStart().x) / 3)) {
                character = Character.POWER;
            }
        } else if (line1.getInclination() > 30) {
            if (part3.inclinationBetween(-75, -25) && part4.inclinationBetween(25, 85) && (Math.abs(stroke1.getBottom().y - stroke1.getStart().y) < Math.abs(stroke1.getBottom().y - stroke1.getEnd().y)) &&
                    (segment1.getCenter().x > stroke1.getBottom().x)) {
                character = Character.RADICAL;
            } else if (line1.inclinationBetween(20, 70) && line1.isClosedTo(stroke1, segment1.length() / 5)) {
                character = Character.DIVISION;
            }
        }
        return character;
    }

    private java.lang.Character recognizeDrawWithTwoStrokes(Stroke stroke1, Stroke stroke2) {
        java.lang.Character character = null;

        Line line1 = stroke1.extractLine();
        Line line2 = stroke2.extractLine();

        Segment segment1 = new Segment(line1.getStart(), line1.getEnd());
        Segment segment2 = new Segment(line2.getStart(), line2.getEnd());

        if (Segment.areSecants(segment1, segment2, getHeight())) {

            if ((line1.isHorizontal() && line2.isVertical()) ||
                    (line1.isVertical() && line2.isHorizontal())) {
                character = Character.ADDITION;
            } else if ((Math.abs(line1.getInclination() - 45) < 25 && Math.abs(line2.getInclination() + 45) < 25) ||
                    (Math.abs(line2.getInclination() - 45) < 25 && Math.abs(line1.getInclination() + 45) < 25)) {
                character = Character.MULTIPLICATION;
            }
        } else if (line1.getStart().y < line1.getEnd().y && line1.getEnd().y < line2.getStart().y
                && line1.getEnd().y < line2.getEnd().y &&
                line1.isVertical() && segment2.length() < segment1.length() / 5
                && Math.abs(line1.getEnd().x - line2.getStart().x) < segment1.length() / 10
                && Math.abs(line1.getEnd().x - line2.getEnd().x) < segment1.length() / 10) {
            character = Character.RADICAL;
        }
        return character;
    }

    private java.lang.Character recognizeDrawWithThreeStrokes(Stroke stroke1, Stroke stroke2, Stroke stroke3) {
        java.lang.Character character = null;

        Line line1 = stroke1.extractLine();
        Line line2 = stroke2.extractLine();

        if ((stroke1.isPoint() && line2.inclinationBetween(20, 70) && stroke3.isPoint()
                &&
                ((line2.isOverLine(new GesturePoint(stroke1.getStart().x, getHeight() - stroke1.getStart().y, 0L))
                        && line2.isUnderLine(new GesturePoint(stroke3.getStart().x, getHeight() - stroke3.getStart().y, 0L))) ||
                        line2.isUnderLine(new GesturePoint(stroke1.getStart().x, getHeight() - stroke1.getStart().y, 0L))
                                && line2.isOverLine(new GesturePoint(stroke3.getStart().x, getHeight() - stroke3.getStart().y, 0L)))
        )
                ||
                ((line1.inclinationBetween(20, 70) && stroke2.isPoint() && stroke3.isPoint())
                        &&
                        ((line1.isOverLine(new GesturePoint(stroke2.getStart().x, getHeight() - stroke2.getStart().y, 0L))
                                && line1.isUnderLine(new GesturePoint(stroke3.getStart().x, getHeight() - stroke3.getStart().y, 0L))) ||
                                line1.isUnderLine(new GesturePoint(stroke2.getStart().x, getHeight() - stroke2.getStart().y, 0L))
                                        && line1.isOverLine(new GesturePoint(stroke3.getStart().x, getHeight() - stroke3.getStart().y, 0L)))
                )) {
            character = Character.MODULO;
        }

        return character;
    }
}
