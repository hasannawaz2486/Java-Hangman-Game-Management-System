package com.example.hangman.animation;

import javafx.animation.FadeTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.StrokeTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.util.Duration;

public class HangmanDrawer {

    private final Pane pane;

    private Line rope;
    private Circle head;
    private Line body;
    private Line leftArm;
    private Line rightArm;
    private Line leftLeg;
    private Line rightLeg;

    public HangmanDrawer(Pane pane) {
        this.pane = pane;
        createBase();
    }

    public void reset() {
        pane.getChildren().clear();
        rope = null;
        head = null;
        body = null;
        leftArm = null;
        rightArm = null;
        leftLeg = null;
        rightLeg = null;

        createBase();
    }

    private void createBase() {
        Line base = new Line(40, 260, 220, 260);
        base.setStrokeWidth(4);

        Line pole = new Line(80, 260, 80, 30);
        pole.setStrokeWidth(4);

        Line topBar = new Line(80, 30, 180, 30);
        topBar.setStrokeWidth(4);

        rope = new Line(180, 30, 180, 70);
        rope.setStrokeWidth(4);
        rope.setStroke(Color.SADDLEBROWN);

        pane.getChildren().addAll(base, pole, topBar, rope);
    }

    public void updateState(int wrongAttempts) {
        switch (wrongAttempts) {
            case 1 -> drawHead();
            case 2 -> drawBody();
            case 3 -> drawLeftArm();
            case 4 -> drawRightArm();
            case 5 -> drawLeftLeg();
            case 6 -> {
                drawRightLeg();
                tightenRope();
            }
            default -> {
            }
        }
    }

    public void playCorrectEffect() {
        FadeTransition fade = new FadeTransition(Duration.millis(300), rope);
        fade.setFromValue(1.0);
        fade.setToValue(0.35);
        fade.setCycleCount(2);
        fade.setAutoReverse(true);
        fade.play();
    }

    public void playWinEffect() {
        FadeTransition fade = new FadeTransition(Duration.seconds(1), rope);
        fade.setFromValue(1.0);
        fade.setToValue(0.15);
        fade.play();
    }

    public void playLoseEffect() {
        if (head != null) {
            RotateTransition rotate = new RotateTransition(Duration.seconds(1), head);
            rotate.setByAngle(15);
            rotate.setCycleCount(4);
            rotate.setAutoReverse(true);
            rotate.play();
        }
        tightenRope();
    }

    private void tightenRope() {
        StrokeTransition strokeTransition = new StrokeTransition(Duration.seconds(0.4), rope,
                Color.SADDLEBROWN, Color.DARKRED);
        strokeTransition.play();

        rope.setStrokeWidth(6);
    }

    private void drawHead() {
        if (head != null) return;

        head = new Circle(180, 90, 20);
        head.setFill(Color.TRANSPARENT);
        head.setStroke(Color.WHITE);
        head.setStrokeWidth(3);

        pane.getChildren().add(head);
        popIn(head);
    }

    private void drawBody() {
        if (body != null) return;

        body = new Line(180, 110, 180, 170);
        body.setStroke(Color.WHITE);
        body.setStrokeWidth(3);

        pane.getChildren().add(body);
        fadeIn(body);
    }

    private void drawLeftArm() {
        if (leftArm != null) return;

        leftArm = new Line(180, 125, 150, 145);
        leftArm.setStroke(Color.WHITE);
        leftArm.setStrokeWidth(3);

        pane.getChildren().add(leftArm);
        fadeIn(leftArm);
    }

    private void drawRightArm() {
        if (rightArm != null) return;

        rightArm = new Line(180, 125, 210, 145);
        rightArm.setStroke(Color.WHITE);
        rightArm.setStrokeWidth(3);

        pane.getChildren().add(rightArm);
        fadeIn(rightArm);
    }

    private void drawLeftLeg() {
        if (leftLeg != null) return;

        leftLeg = new Line(180, 170, 155, 210);
        leftLeg.setStroke(Color.WHITE);
        leftLeg.setStrokeWidth(3);

        pane.getChildren().add(leftLeg);
        fadeIn(leftLeg);
    }

    private void drawRightLeg() {
        if (rightLeg != null) return;

        rightLeg = new Line(180, 170, 205, 210);
        rightLeg.setStroke(Color.WHITE);
        rightLeg.setStrokeWidth(3);

        pane.getChildren().add(rightLeg);
        fadeIn(rightLeg);
    }

    private void fadeIn(javafx.scene.Node node) {
        node.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(350), node);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();
    }

    private void popIn(javafx.scene.Node node) {
        node.setScaleX(0.2);
        node.setScaleY(0.2);

        ScaleTransition scale = new ScaleTransition(Duration.millis(300), node);
        scale.setToX(1);
        scale.setToY(1);
        scale.play();
    }
}