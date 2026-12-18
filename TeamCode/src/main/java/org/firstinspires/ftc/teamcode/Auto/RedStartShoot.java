package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;
@Disabled
@Autonomous(name = "RedStartShoot", group = "Auto")
public class RedStartShoot extends StartShootAuto{
    public RedStartShoot(){
        super.robot = new Robot1();
        robot.setMyAlliance(ChaosConstants.Alliance.RED);
        super.startPose = ChaosConstants.redStartShootStart;
        super.middlePose1 = ChaosConstants.redStartShootMiddle1;
        super.middlePose2 = ChaosConstants.redStartShootMiddle2;
        super.endPose = ChaosConstants.redStartShootEnd;
    }
}
