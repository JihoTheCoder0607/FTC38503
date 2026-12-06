package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.mechanisms.FlowerExtraction;
import org.firstinspires.ftc.teamcode.mechanisms.IntakeLayers;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;

@TeleOp
public class TestOpMode extends OpMode {

    // ---------- Intake ----------
    IntakeLayers intakeLayers = new IntakeLayers();
    boolean manualGarden = false;
    boolean lastLBState = false;

    boolean lastRightBumperState = false;
    boolean forceStop = false;

//    // ---------- Flower Extraction ----------
//    FlowerExtraction flowerExtraction = new FlowerExtraction();
//    boolean extractorDown = false;
//    boolean lastXState = false;


    // ---------- shooter ----------
    Shooter shooter = new Shooter();
    boolean shooting = false;
    boolean lastAState = false;

    @Override
    public void init() {
        intakeLayers.init(hardwareMap);
//        flowerExtraction.init(hardwareMap);
        shooter.init(hardwareMap, telemetry);
        telemetry.addLine("Initialized all mechanisms");
    }

    @Override
    public void start() {
        intakeLayers.intake();
//        flowerExtraction.up();
    }

    @Override
    public void loop() {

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
//        if (gamepad1.x && !lastXState) {
//            if (extractorDown) {
//                flowerExtraction.up();
//            } else {
//                flowerExtraction.down();
//            }
//            extractorDown = !extractorDown;
//        }
//        lastXState = gamepad1.x;


        // ---------- Shooter ----------

        if (gamepad1.a && !lastAState) {
            shooting = !shooting;
        }
        lastAState = gamepad1.a;
        if (shooting) {
            shooter.shoot(0.65);
        }
        else {
            shooter.stop();
        }
    }
}
