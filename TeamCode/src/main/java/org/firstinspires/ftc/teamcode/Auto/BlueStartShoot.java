package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@Autonomous(name = "BlueStartShoot", group = "Auto")
public class BlueStartShoot extends StartShootAuto{
    public BlueStartShoot(){
        super.robot = new Robot1();
        robot.setMyAlliance(ChaosConstants.Alliance.BLUE);
        super.startPose = ChaosConstants.blueStartShootStart;
        super.controlPose = ChaosConstants.blueStartShootControl;
        super.middlePose = ChaosConstants.blueStartShootMiddle;
        super.endPose = ChaosConstants.blueStartShootEnd;
    }
}
