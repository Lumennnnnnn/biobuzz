package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;

@Autonomous(name = "RedStartShoot", group = "Auto")
public class RedStartShoot extends StartShootAuto{
    public RedStartShoot(){
        super.alliance = ChaosConstants.Alliance.RED;
        super.startPose = ChaosConstants.redStartShootStart;
        super.middlePose = ChaosConstants.redStartShootMiddle;
        super.endPose = ChaosConstants.redStartShootEnd;
    }
}
