package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@Autonomous(name = "BlueStartShoot", group = "Auto")
public class BlueStartShoot extends StartShootAuto{
    public BlueStartShoot(){
        super.robot = new Robot1();
        robot.setMyAlliance(ChaosConstants.Alliance.BLUE);
        super.startPose = ChaosConstants.blueStartShootStart;
        super.endPose = ChaosConstants.blueStartShootEnd;
    }
}
