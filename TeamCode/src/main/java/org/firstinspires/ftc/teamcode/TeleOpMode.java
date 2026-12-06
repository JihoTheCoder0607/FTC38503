package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.mechanisms.IntakeLayers;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;

@TeleOp(name = "Main TeleOp")
public class TeleOpMode extends OpMode {

    // ---------- Mechanisms ----------
    MecanumDrive drive = new MecanumDrive();
    IntakeLayers intakeLayers = new IntakeLayers();
    Shooter shooter = new Shooter();

    // ---------- State Variables ----------
    boolean manualGarden = false;
    boolean forceStop = false;
    boolean shooting = false;
    double power = 0.70;

    // ---------- Edge Detection (Toggles) ----------
    boolean lastLBState = false;
    boolean lastRBState = false;
    boolean lastXState = false;
    boolean lastAState = false;
    boolean lastDLState = false;
    boolean lastDRState = false;


    @Override
    public void init() {
        drive.init(hardwareMap);
        intakeLayers.init(hardwareMap);
        shooter.init(hardwareMap, telemetry);
        telemetry.addLine("Initialized all mechanisms");
    }

    @Override
    public void start() {
        manualGarden = false;
        forceStop = false;
        shooting = false;
        intakeLayers.intake();
    }

    @Override
    public void loop() {
        // ---------- 1. Drivetrain (Gamepad 1) ----------
        double forward = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double rotate = gamepad1.right_stick_x;
        drive.drive(forward, strafe, rotate);

        // ---------- 2. Toggle Inputs (Gamepad 2) ----------
        // Left Bumper: Toggle Manual Garden
        if (gamepad2.left_bumper && !lastLBState) {
            manualGarden = !manualGarden;
            if (manualGarden) forceStop = false;
        }
        lastLBState = gamepad2.left_bumper;

        // Right Bumper: Toggle Force Stop
        if (gamepad2.right_bumper && !lastRBState) {
            forceStop = !forceStop;
            if (forceStop) {
                manualGarden = false;
            }
        }
        lastRBState = gamepad2.right_bumper;

        // A Button: Toggle Shooter (Only if not force-stopped)
        if (gamepad2.a && !lastAState) {
            shooting = !shooting;
        }
        lastAState = gamepad2.a;

        // D-Pad Left/Right: Adjust Shooter Power (Rounded to avoid float drift)
        if (gamepad2.dpad_left && !lastDLState) {
            power = Math.max(0.0, Math.round((power - 0.05) * 100.0) / 100.0);
        }
        lastDLState = gamepad2.dpad_left;

        if (gamepad2.dpad_right && !lastDRState) {
            power = Math.min(1.0, Math.round((power + 0.05) * 100.0) / 100.0);
        }
        lastDRState = gamepad2.dpad_right;

        // ---------- 3. Unified Intake & Shooter State Machine ----------
        boolean storing = gamepad2.right_trigger > 0.5;
        String intakeStatus;
        String shooterStatus;

        // Intake Control
        if (forceStop) {
            intakeLayers.stop();
            intakeStatus = "STOPPED";
        } else if (manualGarden) {
            intakeLayers.garden();
            intakeStatus = "GARDEN";
        } else if (storing) {
            intakeLayers.store();
            intakeStatus = "STORING";
        } else {
            intakeLayers.intake();
            intakeStatus = "INTAKING";
        }

        // Shooter Control
        if (gamepad2.b) { // Hold B to manually reverse
            shooter.reverse();
            shooterStatus = "MANUAL REVERSE";
        }
        else if (shooting) {
            shooter.shoot(power);
            shooterStatus = "SHOOTING";
        }
        else if (forceStop) {
            shooter.stop();
            shooterStatus = "STOPPED";
        } else if (manualGarden || storing) {
            shooter.reverse();
            shooterStatus = "REVERSE (TEMP)";
        } else {
            shooter.stop();
            shooterStatus = "OFF";
        }


        // ---------- 4. Driver Station Telemetry ----------
        telemetry.addData("Intake State", intakeStatus);
        telemetry.addData("Shooter State", shooterStatus);
        telemetry.addData("Shooter Power", "%.2f", power);
        telemetry.update();
    }
}
