package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import java.util.ArrayList;
import java.util.List;

public class Shooter {
    private Telemetry telemetry;

    private DcMotor shooter;
    private double power;

    public void init(HardwareMap hwMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        // ---------- Intake & Shooting + Backboard ----------
        shooter = hwMap.get(DcMotor.class, "shooter");
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    // ---------- Shooting ----------

    public double getPower() {
        return power;
    }
    public void shoot(double newPower) {
        shooter.setPower(newPower);
        power = newPower;
    }

    public void stop() {
        shooter.setPower(0.0);
    }

    public void reverse() {
        shooter.setPower(-0.1);
    }
}