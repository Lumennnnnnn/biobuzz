package org.firstinspires.ftc.teamcode.TeleOp;

import com.bylazar.configurables.annotations.Configurable;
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

import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.*;
import org.firstinspires.ftc.teamcode.Libraries.Drawing;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.Locale;

@Configurable
@TeleOp(name = "X-Wing", group = "Test")
public class XWing extends OpMode {
    Robot1 robot = new Robot1();
    private Follower follower;
    public static double desiredVelocity = 0;
    public static double desiredIntakeSpeed = 0;
    public static double desiredElevatorPower = 0;
    boolean go = false;
    double speed = 0;
    boolean intakeOn = false;
    static boolean readyToShoot = false;
    boolean manual = false;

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
        if (gamepad1.left_stick_x>0.01||gamepad1.left_stick_y>0.01||gamepad1.right_stick_x>0.01||gamepad1.left_stick_y<0.01||gamepad1.left_stick_x<0.01||gamepad1.right_stick_x<0.01) {
            DrivePowers powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x,
                    follower.pose().heading()
            );
            follower.manual(powers);
        }
        if(gamepad1.a){
            follower.hold(robot.HiveAim(follower.pose()));
            panelsTelemetry.addData("pointing at target hive", follower.pose());
        }

        if (gamepad2.dpadUpWasReleased()) {
            desiredVelocity += 100;
        }
        if (gamepad2.dpadDownWasReleased()) {
            desiredVelocity -= 100;
        }
        if (gamepad2.dpadRightWasReleased()) {
            desiredVelocity += 10;
        }
        if (gamepad2.dpadLeftWasReleased()) {
            desiredVelocity -= 10;
        }
        if (gamepad2.aWasReleased()) {
            go = !go;
            readyToShoot = false;
        }
        if (gamepad2.aWasPressed()) {
            readyToShoot = true;
        }
        desiredVelocity = Range.clip(desiredVelocity, -2500,2500);
        if (manual) {
            if (go) {
                robot.setFlyWheelMotorVelocity(desiredVelocity);
            } else {
                robot.setFlyWheelMotorVelocity(0);
            }
            if (gamepad2.b) {
                desiredVelocity = 0;
                go = false;
            }
        }else {
            if (gamepad2.leftBumperWasPressed()){
                robot.setFlyWheelMotorVelocity(robot.calcPowerForFlywheel(follower.pose()));
            }
        }
        if (gamepad2.rightBumperWasPressed()){
            manual = !manual;
        }

        desiredIntakeSpeed = gamepad2.left_trigger;
        robot.setIntakeMotorSpeed(desiredIntakeSpeed);

        desiredElevatorPower = gamepad2.right_trigger;
        if (gamepad2.right_trigger> 0.01) {
            robot.setElevatorServo(0.1);
        }else {
            robot.setElevatorServo(0.0);
        }

        if (gamepad1.xWasReleased()){ //this switches our alliance between red and blue for testing.
            if(robot.getAlliance() == Alliance.RED){
                robot.setMyAlliance(Alliance.BLUE);
            } else {
                robot.setMyAlliance(Alliance.RED);
            }
        }
        if (gamepad1.yWasReleased()){
            robot.swapActiveHive();
        }

        if (readyToShoot) {
            robot.shoot(follower.pose());
        } else {
            robot.stopShooting();
        }

        telemetry.addData("Alliance Color", robot.getAlliance());
        telemetry.addData("Target Hive", robot.getTargetHive());
        telemetry.addData("Active Hive", robot.getActiveHive());
        panelsTelemetry.addData("Alliance Color", robot.getAlliance());
        panelsTelemetry.addData("Target Hive", robot.getTargetHive());
        panelsTelemetry.addData("Active Hive", robot.getActiveHive());

        Pose currentPose = follower.pose();
        String currentPoseString = String.format(Locale.ENGLISH, "%.2f X, %.2f Y, %.2f Θ", currentPose.x(),currentPose.y(),Math.toDegrees(currentPose.heading()));
        telemetry.addData("Current Pose: ", currentPoseString);
        telemetry.addData("Elevator Servo power: ", desiredElevatorPower);
        telemetry.addData("Intake Speed: ", desiredIntakeSpeed);
        telemetry.addData("Flywheel velocity: ", desiredVelocity);
        telemetry.addData("distance to hive",currentPose.distance(robot.getTargetHive()));

        panelsTelemetry.addData("Current Pose: ", currentPoseString);
        panelsTelemetry.addData("Elevator Servo power: ", desiredElevatorPower);
        panelsTelemetry.addData("Intake Speed: ", desiredIntakeSpeed);
        panelsTelemetry.addData("Flywheel velocity: ", desiredVelocity);
        panelsTelemetry.addData("distance to hive",robot.distanceFromHive(follower.pose()));
        panelsTelemetry.update(telemetry);
        telemetry.update();

        follower.update();
        Drawing.drawDebug(follower);
        Drawing.drawTarget(robot.getTargetHive(),new Style("#46066b","#999017",0.5));
    }

    @Override
    public void stop() {
        panelsTelemetry.update();
    }

}
