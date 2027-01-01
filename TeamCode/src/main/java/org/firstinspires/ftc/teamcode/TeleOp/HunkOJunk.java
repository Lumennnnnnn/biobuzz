package org.firstinspires.ftc.teamcode.TeleOp;

import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.elevatorServoSpeed;
import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.fmt;
import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.intakePower;
import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.lastPose;
import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.turbineServoSpeed;

import com.bylazar.field.Style;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Drawing;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.Locale;

@TeleOp(name = "Hunk O Junk")
public class HunkOJunk extends OpMode {
    Robot1 robot = new Robot1();
    private Follower follower;
    static boolean readyToShoot = false;
    static boolean readyToShootNectar = false;
    static boolean deployPollenExtractor = false;
    static double y1p = 900;
    static double y2p = 1000;
    static double y1n = 2400;
    static double y2n = 2500;

    private final TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

    @Override
    public void start() {
        follower.setPose(lastPose);
        follower.update();
    }

    @Override
    public void init() {
        robot.init(hardwareMap);
        follower = Constants.create(hardwareMap);
        Drawing.init();
        panelsTelemetry.update();
    }

    @Override
    public void loop() {
        robot.pickhive(follower.pose());
        //Gamepad 1 set actions
        if (gamepad1.left_stick_x>0.01||gamepad1.left_stick_y>0.01||gamepad1.right_stick_x>0.01||gamepad1.left_stick_y<0.01||gamepad1.left_stick_x<0.01||gamepad1.right_stick_x<0.01) {
            if (robot.getAlliance() == ChaosConstants.Alliance.RED) {
                DrivePowers powers = ManualDrive.fieldCentric(
                        -gamepad1.left_stick_y,
                        -gamepad1.left_stick_x,
                        -gamepad1.right_stick_x,
                        follower.pose().heading()
                );
                follower.manual(powers);
            }else{
                DrivePowers powers = ManualDrive.fieldCentric(
                        gamepad1.left_stick_y,
                        gamepad1.left_stick_x,
                        -gamepad1.right_stick_x,
                        follower.pose().heading()
                );
                follower.manual(powers);
            }
        }
        if (gamepad1.left_trigger > 0.01) {
            if (gamepad1.left_stick_x>0.01||gamepad1.left_stick_y>0.01||gamepad1.right_stick_x>0.01||gamepad1.left_stick_y<0.01||gamepad1.left_stick_x<0.01||gamepad1.right_stick_x<0.01) {
                if (robot.getAlliance() == ChaosConstants.Alliance.RED) {
                    DrivePowers powers = ManualDrive.fieldCentric(
                            -gamepad1.left_stick_y/2,
                            -gamepad1.left_stick_x/2,
                            -gamepad1.right_stick_x/2,
                            follower.pose().heading()
                    );
                    follower.manual(powers);
                }else{
                    DrivePowers powers = ManualDrive.fieldCentric(
                            gamepad1.left_stick_y/2,
                            gamepad1.left_stick_x/2,
                            -gamepad1.right_stick_x/2,
                            follower.pose().heading()
                    );
                    follower.manual(powers);
                }
            }
        }
        if(gamepad1.a){
            follower.hold(robot.HiveAim(follower.pose()));
            panelsTelemetry.addData("pointing at target hive", follower.pose());
        }
        if (gamepad1.xWasReleased()){
            robot.swapActiveHive();
        }

        if (gamepad1.backWasReleased()){
            if(robot.getAlliance() == ChaosConstants.Alliance.RED){
                follower.setPose(ChaosConstants.resetRed);
            } else {
                follower.setPose(ChaosConstants.resetBlue);
            }
        }
        if (gamepad1.rightBumperWasReleased()) {
            deployPollenExtractor = !deployPollenExtractor;
            if (deployPollenExtractor) {
                robot.DeployPollenExtractor();
            } else {
                robot.RetractPollenExtractor();
            }
        }

        //Gamepad 2 set actions
        if (gamepad2.bWasReleased()) {
            readyToShoot = !readyToShoot;
        }
        if (readyToShoot) {
            robot.shoot(follower.pose());
        } else {
            robot.stopShooting();
        }
        if (gamepad2.x){
            robot.setDesiredElevatorPower(-elevatorServoSpeed);
        }
        if (gamepad2.aWasReleased()){
            readyToShootNectar = !readyToShootNectar;
        }
        if (readyToShootNectar) {
            robot.shootNectar(follower.pose());
        } else {
            robot.stopShootingNectar();
        }
        if (gamepad2.y){
            robot.setDesiredTurbinePower(-turbineServoSpeed);
        }
        if (!gamepad2.right_bumper) {
            robot.setDesiredIntakePower(Range.scale(gamepad2.left_trigger, 0.0, 1.0, 0.0, 0.6));
        } else {
            robot.setDesiredIntakePower(gamepad2.left_trigger);
        }

        if (gamepad1.dpadUpWasReleased()) {
            y1p += 100;
            y2p += 100;
        }
        if (gamepad1.dpadDownWasReleased()) {
            y1p -= 100;
            y2p -= 100;
        }
        if (gamepad1.dpadRightWasReleased()) {
            y1n += 100;
            y2n += 100;
        }
        if (gamepad1.dpadLeftWasReleased()) {
            y1n -= 100;
            y2n -= 100;
        }
        if (gamepad2.left_stick_y > 0.01) {//backup manual flywheel control
            robot.setDesiredFlywheelVelocity(Range.scale(gamepad2.left_stick_y, 0,1,y1p,y2p));
        }
        if (gamepad2.right_stick_y > 0.01) {
            robot.setDesiredNectarFlywheelVelocity(Range.scale(gamepad2.right_stick_y, 0,1,y1n,y2n));
        }

        //more gamepad 1 functions
        if (gamepad1.y) {
            // Go to the closest flower
            follower.hold(robot.closestFlowerPose(follower.pose()));
            // And deploy the Pollen Extractor
            robot.DeployPollenExtractor();
            // And spin the intake
            robot.setDesiredIntakePower(intakePower);
        }
        if (gamepad1.yWasReleased()) {
            robot.RetractPollenExtractor();
            //robot.setDesiredIntakePower(0); // Not needed because it will listen to the unpressed trigger button
        }

        //act functions
        robot.act();

        //telemetry...if you couldn't tell
        panelsTelemetry.addData("Target Hive", robot.getTargetHive());
        panelsTelemetry.addLine(String.format(Locale.US, "Alliance Color: %s, Active Hive: %s", robot.getAlliance(), robot.getActiveHive()));

        Pose currentPose = follower.pose();
        String currentPoseString = String.format(Locale.ENGLISH, "%.2f X, %.2f Y, %.2f Θ", currentPose.x(),currentPose.y(),Math.toDegrees(currentPose.heading()));
        panelsTelemetry.addData("Current Pose: ", currentPoseString);
        panelsTelemetry.addData("Elevator Servo power: ", robot.getDesiredElevatorPower());
        panelsTelemetry.addData("Turbine Servo power: ", robot.getDesiredTurbinePower());
        panelsTelemetry.addData("Intake Speed: ", fmt(robot.getDesiredIntakePower()));
        panelsTelemetry.addData("Flywheel velocity: ", fmt(robot.getDesiredFlywheelVelocity()));
        panelsTelemetry.addData("Nectar Flywheel velocity: ", fmt(robot.getDesiredNectarFlywheelVelocity()));
        panelsTelemetry.addData("Distance to hive",fmt(robot.distanceFromHive(follower.pose())));
        panelsTelemetry.addData("Pollen Extractor Position", robot.getDesiredPollenExtractorPosition());
        panelsTelemetry.update(telemetry);

        follower.update();
        Drawing.drawDebug(follower);
        Drawing.drawTarget(robot.getTargetHive(),new Style("#46066b","#999017",0.5));
    }
}
