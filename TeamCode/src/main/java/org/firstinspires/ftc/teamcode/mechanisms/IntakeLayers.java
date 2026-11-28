package org.firstinspires.ftc.teamcode.mechanisms;

import android.graphics.Color;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class IntakeLayers {
    private DcMotor intake;
    private DcMotor conveyor;

    private final float[] hsv = new float[3];

    public enum DetectedColor {
        RED,
        BLUE,
        YELLOW,
        UNKNOWN
    }

    public void init(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotor.class, "intake_motor");
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        intake.setDirection(DcMotor.Direction.REVERSE);

        conveyor = hardwareMap.get(DcMotor.class, "conveyor_motor");
        conveyor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        conveyor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        conveyor.setDirection(DcMotor.Direction.REVERSE);

    }

    public void intake() {
        // these values can be changed
        intake.setPower(0.6);
        conveyor.setPower(1.0);
    }

    public void stop() {
        intake.setPower(0.0);
        conveyor.setPower(0.0);
    }

    public void garden() {
        // these values can be changed
        intake.setPower(-0.6);
        conveyor.setPower(-1.0);
    }
}
