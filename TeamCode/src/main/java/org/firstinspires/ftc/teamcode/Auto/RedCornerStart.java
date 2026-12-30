package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@Autonomous(name = "RedCornerStart", group = "Auto")
public class RedCornerStart extends CornerStart{
    public RedCornerStart(){
        super.robot = new Robot1();
        robot.setMyAlliance(ChaosConstants.Alliance.RED);
        super.startPose = ChaosConstants.redCornerStart;
        super.shootPose = ChaosConstants.redCornerShoot;
        super.endPose = ChaosConstants.redCornerEnd;
    }
}