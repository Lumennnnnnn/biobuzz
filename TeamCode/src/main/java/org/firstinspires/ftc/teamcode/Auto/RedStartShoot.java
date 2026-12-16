package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@Autonomous(name = "RedStartShoot", group = "Auto")
public class RedStartShoot extends StartShootAuto{
    public RedStartShoot(){
        super.robot = new Robot1();
        robot.setMyAlliance(ChaosConstants.Alliance.RED);
        super.startPose = ChaosConstants.redStartShootStart;
        super.controlPose = ChaosConstants.redStartShootControl;
        super.middlePose = ChaosConstants.redStartShootMiddle;
        super.endPose = ChaosConstants.redStartShootEnd;
    }
}
