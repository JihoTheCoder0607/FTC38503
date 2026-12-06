//package org.firstinspires.ftc.teamcode;
//
//import com.pedropathing.api.Paths;
//import com.pedropathing.api.PoseFactory;
//import com.pedropathing.follower.Follower;
//import static com.pedropathing.ivy.commands.Commands.*;
//
//import com.pedropathing.ivy.Command;
//import com.pedropathing.ivy.Scheduler;
//import com.pedropathing.math.Pose;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//
//import static com.pedropathing.ivy.Scheduler.schedule;
//import static com.pedropathing.ivy.groups.Groups.race;
//import static com.pedropathing.ivy.groups.Groups.sequential;
//import static com.pedropathing.ivy.pedro.PedroCommands.follow;
//
//import static com.pedropathing.api.Paths.*;
//import com.pedropathing.paths.Path;
//
//import org.firstinspires.ftc.teamcode.mechanisms.FlowerExtraction;
//import org.firstinspires.ftc.teamcode.mechanisms.IntakeLayers;
//import org.firstinspires.ftc.teamcode.mechanisms.Shooter;
//import org.firstinspires.ftc.teamcode.pedro.Constants;
//
//@Autonomous
//public class AutoDownSide1Blue extends OpMode {
//    private Follower follower;
//    private final PoseFactory poseFactory = PoseFactory.degrees();
//
//    private final Pose start = poseFactory.of(141.5-.7958, 141.5-83.0314, 180);
//    private final Pose point1 = poseFactory.of(141.5-58.9583, 141.5-117.9167, 90);
//    private final Pose point2Start = poseFactory.of(141.5-58.9583, 141.5-117.9167, 90);
//    private final Pose point2 = poseFactory.of(141.5-11.7917, 141.5-106.125, 180);
//
//    public Path path1() {
//        return Paths.line(start, point1).linear(start, point1);
//    }
//
//    public Path path2() {
//        return Paths.line(point2Start, point2).linear(point2Start, point2);
//    }
//
//    FlowerExtraction flowerExtraction = new FlowerExtraction();
//
//
//    // ---------- Shooter ----------
//    Shooter shooter = new Shooter();
//
//    private Command autoRoutine() {
//        return sequential(
//                follow(follower, path1()),
//                // Add mechanism commands here.
//                waitMs(5000),
//                race(
//                        infinite(() -> shooter.shoot(1.0)),
//                        waitMs(5000)
//                ),
//                follow(follower, path2())
//        );
//    }
//
//    @Override
//    public void init() {
//        Scheduler.reset();
//
//        follower = Constants.create(hardwareMap);
//        follower.setPose(start);
//        follower.update();
//
//        flowerExtraction.init(hardwareMap);
//
//        shooter.init(hardwareMap, telemetry);
//    }
//
//    @Override
//    public void start() {
//        schedule(autoRoutine());
//    }
//
//    @Override
//    public void loop() {
//        follower.update();
//        Scheduler.execute();
//        // add your other methods needed in the loop here
//
//        telemetry.addData("X", follower.pose().x());
//        telemetry.addData("Y", follower.pose().y());
//        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
//        telemetry.addData("Follower Mode", follower.mode());
//        telemetry.update();
//    }
//}