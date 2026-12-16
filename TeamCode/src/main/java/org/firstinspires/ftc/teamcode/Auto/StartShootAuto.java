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
import com.pedropathing.utils.Timer;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Drawing;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.concurrent.TimeUnit;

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
    public Pose middlePose;
    public Pose endPose;
    public ChaosConstants.Alliance alliance;
    private Path parkPath(){return line(startPose, middlePose).linear(startPose, middlePose);}
    private Path parkPath2(){return line(middlePose, endPose).linear(middlePose, endPose);}
    private Path totalPath(){return Paths.path(parkPath(),parkPath2());}

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
        Drawing.init();
        robot.setMyAlliance(alliance);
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
        Op_mode_timer.get(TimeUnit.MILLISECONDS);
    }


    @Override
    public void loop() {
        follower.update();
        ChaosConstants.lastPose = follower.pose();
        switch (autoState){
            case 0://Shoots
                robot.shoot(follower.pose());
                if (state_timer.get(TimeUnit.SECONDS) > 10) {
                    next_state();
                }
                break;
            case 1://drives to park
                follow(follower, totalPath());
                if(!follower.following()){
                    next_state();
                }
                break;
        }
    }
}
