package org.firstinspires.ftc.teamcode.Auto;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.bylazar.configurables.annotations.IgnoreConfigurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Drawing;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class StartShootAuto extends OpMode {
    Robot1 robot;
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private Timer state_timer;
    private Timer Op_mode_timer;
    private int autoState = 0;
    @IgnoreConfigurable
    static TelemetryManager telemetryM;
    private final TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    public Pose startPose;
    public Pose controlPose;
    public Pose middlePose1;
    public Pose middlePose2;
    public Pose endPose;
    private Path parkPath(){return line(startPose, middlePose1).linear(startPose, middlePose1);}
    private Path parkPath2(){return line(middlePose1, middlePose2).linear(middlePose1, middlePose2);}
    private Path parkPath3(){return line(middlePose2, endPose).linear(middlePose2, endPose);}
    private Path totalPath(){return Paths.path(parkPath(), parkPath2(), parkPath3());}
    private Command autoRoutine() {
        return sequential(
                // Add mechanism commands here.
                follow(follower, totalPath())
        );
    }

    @Override
    public void init() {
        robot.init(hardwareMap);
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        Drawing.init();
        state_timer = new Timer();
        Op_mode_timer = new Timer();
        Op_mode_timer.reset();
    }
    public void next_state(){
        autoState += 1;
        state_timer.reset();
    }
    @Override
    public void start() {
        Op_mode_timer.reset();
        autoState = 0;
        Op_mode_timer.seconds();
        schedule(autoRoutine());
    }


    @Override
    public void loop() {
        ChaosConstants.lastPose = follower.pose();
        follower.update();//maybe this will work
        telemetry.addData("AutoState", autoState);
        telemetry.addData("State Timer", state_timer);
        telemetry.update();
        switch (autoState){
            case 0://Shoots
                robot.setFlyWheelMotorVelocity(1300);
                robot.setElevatorServo(0.1);
                if (state_timer.seconds() > 10) {
                    robot.stopShooting();
                    robot.actAllShooting();
                    next_state();
                }
                break;
            case 1://drives to park TODO fix this
                telemetry.addData("We are in state one", autoState);
                Scheduler.execute();
                if (state_timer.seconds() > 10) {
                    next_state();
                }
                break;
        }
    }
}
