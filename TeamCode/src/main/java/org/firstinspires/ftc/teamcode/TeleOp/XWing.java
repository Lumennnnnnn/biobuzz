package org.firstinspires.ftc.teamcode.TeleOp;

import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.Paths;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Drawing;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "X-Wing", group = "Test")
public class XWing extends OpMode {
    Robot1 robot = new Robot1();
    private Follower follower;
    double desiredVelocity = 0;
    boolean go = false;

    private final TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

    @Override
    public void start() {
        follower.setPose(ChaosConstants.lastPose);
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
            desiredVelocity += 10;
        }
        if (gamepad2.dpadDownWasReleased()) {
            desiredVelocity -= 10;
        }
        if (gamepad2.dpadRightWasReleased()) {
            desiredVelocity += 1;
        }
        if (gamepad2.dpadLeftWasReleased()) {
            desiredVelocity -= 1;
        }
        if (gamepad2.aWasReleased()) {
            go = !go;
        }
        desiredVelocity = Range.clip(desiredVelocity, -2500,2500);
        if (go) {
            robot.setFlyWheelMotorVelocity(desiredVelocity);
        } else {
            robot.setFlyWheelMotorVelocity(0);
        }
        if (gamepad2.b) {
            desiredVelocity = 0;
            go = false;
        }
        if (gamepad2.backWasReleased()){
            if(robot.getAlliance() == ChaosConstants.Alliance.RED){
                robot.setMyAlliance(ChaosConstants.Alliance.BLUE);
            } else {
                robot.setMyAlliance(ChaosConstants.Alliance.RED);
            }
        }
        if (gamepad2.yWasReleased()){
            robot.swapActiveHive();
        }

        telemetry.addData("Alliance Color", robot.getAlliance());
        telemetry.addData("Target Hive", robot.getTargetHive());
        telemetry.update();

        panelsTelemetry.addData("Alliance Color", robot.getAlliance());
        panelsTelemetry.addData("Target Hive", robot.getTargetHive());
        panelsTelemetry.addData("X", follower.pose().x());
        panelsTelemetry.addData("Y", follower.pose().y());
        panelsTelemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        panelsTelemetry.update();

        follower.update();
        Drawing.drawDebug(follower);
    }

    @Override
    public void stop() {
        panelsTelemetry.update();
    }

}
