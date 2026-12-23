package org.firstinspires.ftc.teamcode.Auto;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.bylazar.configurables.annotations.IgnoreConfigurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Drawing;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.TimeUnit;

public class StartShootAuto extends OpMode {
    Robot1 robot = new Robot1();
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private Timer state_timer;
    private Timer Op_mode_timer;
    private int autoState = 0;
    @IgnoreConfigurable
    static TelemetryManager telemetryM;
    private final TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    public Pose startPose;
    public Pose endPose;
    //paths
    private Path parkPath(){return line(startPose, middlePose1).linear(startPose, middlePose1);}
    private Path parkPath2(){return line(middlePose1, middlePose2).linear(middlePose1, middlePose2);}
    private Path parkPath3(){return line(middlePose2, endPose).linear(middlePose2, endPose);}
    private Path totalPath(){return Paths.path(parkPath(), parkPath2(), parkPath3());}
    private Command autoRoutine() {
        return sequential(
                // Add mechanism commands here.
                Shoot,
                Commands.waitMs(3000),
                follow(follower, totalPath())
        );
    }
    private Path parkPath(){return line(startPose, endPose).linear(startPose, endPose);}


    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        robot.init(hardwareMap);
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
    }


    @Override
    public void loop() {
        follower.update();
        ChaosConstants.lastPose = follower.pose();
        Drawing.drawDebug(follower);
        switch (autoState){
            case 0://Shoots
                robot.shoot(follower.pose());
                robot.act();
                if (state_timer.get(TimeUnit.SECONDS) > 10) {
                    robot.stopShooting();
                    robot.act();
                    next_state();
                }
                break;
            case 1://drives to park
                follower.follow(parkPath());
                next_state();
                break;
        }
    }
}
