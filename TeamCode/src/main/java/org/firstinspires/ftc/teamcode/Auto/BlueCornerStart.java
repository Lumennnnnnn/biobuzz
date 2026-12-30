package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Libraries.ChaosConstants;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@Autonomous(name = "BlueCornerStart", group = "Auto")
public class BlueCornerStart extends CornerStart{
    public BlueCornerStart(){
        super.robot = new Robot1();
        robot.setMyAlliance(ChaosConstants.Alliance.BLUE);
        super.startPose = ChaosConstants.blueCornerStart;
        super.shootPose = ChaosConstants.blueCornerShoot;
        super.endPose = ChaosConstants.blueCornerEnd;
    }
}