package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerExtraction {
    private Servo extractorL, extractorR;

    // Tune these individually so neither servo hums or binds at the endpoints
    private static final double LEFT_DOWN = 0;
    private static final double RIGHT_DOWN = 0.2;

    private static final double LEFT_UP = 0.8;
    private static final double RIGHT_UP = 1.0;

    private double pos;

    public void init(HardwareMap hwMap) {
        extractorL = hwMap.get(Servo.class, "left_extractor_servo");
        extractorL.setDirection(Servo.Direction.REVERSE);

        extractorR = hwMap.get(Servo.class, "right_extractor_servo");
    }

    public void down() {
        extractorL.setPosition(LEFT_DOWN);
        extractorR.setPosition(RIGHT_DOWN);
        pos = RIGHT_UP;
    }

    public void up() {
        extractorL.setPosition(LEFT_UP);
        extractorR.setPosition(RIGHT_UP);
        pos = RIGHT_UP;
    }
}
