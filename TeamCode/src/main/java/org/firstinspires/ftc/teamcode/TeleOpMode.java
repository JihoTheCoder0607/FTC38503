package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.mechanisms.FlowerExtraction;
import org.firstinspires.ftc.teamcode.mechanisms.IntakeLayers;
import org.firstinspires.ftc.teamcode.mechanisms.IntakeLayers.DetectedColor;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;

@TeleOp
public class TeleOpMode extends OpMode {
    // ---------- Drivetrain ----------
    MecanumDrive drive = new MecanumDrive();
    double forward, strafe, rotate;

    // ---------- Intake ----------
    IntakeLayers intakeLayers = new IntakeLayers();
    DetectedColor enemyColor = DetectedColor.RED;
    boolean manualGarden = false;
    boolean lastLBState = false;

    boolean lastRightBumperState = false;
    boolean forceStop = false;

    // ---------- Flower Extraction ----------
    FlowerExtraction flowerExtraction = new FlowerExtraction();
    boolean extractorDown = false;
    boolean lastXState = false;


    // ---------- shooter ----------
    Shooter shooter = new Shooter();
    boolean shooting = false;
    boolean lastAState = false;

    boolean lastDLState = false;
    boolean lastDRState = false;

    @Override
    public void init() {
        drive.init(hardwareMap);
        intakeLayers.init(hardwareMap);
        flowerExtraction.init(hardwareMap);
        shooter.init(hardwareMap, telemetry);
        telemetry.addLine("Initialized all mechanisms");
    }

    @Override
    public void start() {
        intakeLayers.intake();
        flowerExtraction.up();
    }

    @Override
    public void loop() {
        // ---------- Drivetrain ----------
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;
        drive.drive(forward, strafe, rotate);

        // ---------- Intake ----------

        if (gamepad1.left_bumper && !lastLBState) {
            manualGarden = !manualGarden;
        }
        lastLBState = gamepad1.left_bumper;
        if (gamepad1.right_bumper && !lastRightBumperState) {
            forceStop = !forceStop;
        }
        lastRightBumperState = gamepad1.right_bumper;

        if (forceStop) {
            intakeLayers.stop();
        } else if (manualGarden) {
            intakeLayers.garden();
        } else {
            intakeLayers.intake();
        }

        // ---------- Flower extraction ----------
        if (gamepad1.x && !lastXState) {
            if (extractorDown) {
                flowerExtraction.up();
            } else {
                flowerExtraction.down();
            }
            extractorDown = !extractorDown;
        }
        lastXState = gamepad1.x;


        // ---------- Shooter ----------

        if (gamepad1.a && !lastAState) {
            shooting = !shooting;
        }
        lastAState = gamepad1.a;
        if (shooting) {
            if (gamepad1.dpad_left && !lastDLState) {
                shooter.setBackboard(Math.max(0, shooter.getBackboard()-0.05));
            }
            if (gamepad1.dpad_right && !lastDRState) {
                shooter.setBackboard(Math.min(1.0, shooter.getBackboard() + 0.05));
            }

            shooter.shoot(enemyColor, shooter.getDetectedColor(telemetry));
        }
        else {
            shooter.stop();
        }
        lastDLState = gamepad1.dpad_left;
        lastDRState = gamepad1.dpad_right;
        telemetry.addData("Backboard Position", shooter.getBackboard());
    }
}
