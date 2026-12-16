package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;

@Autonomous(name = "BlueStartShoot", group = "Auto")
public class BlueStartShoot extends StartShootAuto{
    public BlueStartShoot(){
        super.alliance = ChaosConstants.Alliance.BLUE;
        super.startPose = ChaosConstants.blueStartShootStart;
        super.middlePose = ChaosConstants.blueStartShootMiddle;
        super.endPose = ChaosConstants.blueStartShootEnd;
    }
}
