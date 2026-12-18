package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
@Disabled
@Autonomous(name = "BlueStartShoot", group = "Auto")
public class BlueStartShoot extends StartShootAuto{
    public BlueStartShoot(){
        super.robot = new Robot1();
        robot.setMyAlliance(ChaosConstants.Alliance.BLUE);
        super.startPose = ChaosConstants.blueStartShootStart;
        super.middlePose1 = ChaosConstants.blueStartShootMiddle1;
        super.middlePose2 = ChaosConstants.blueStartShootMiddle2;
        super.endPose = ChaosConstants.blueStartShootEnd;
    }
}
