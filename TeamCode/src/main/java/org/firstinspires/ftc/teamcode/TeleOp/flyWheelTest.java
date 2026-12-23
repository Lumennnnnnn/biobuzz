package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Libraries.ProgrammingBoard2;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@TeleOp
public class flyWheelTest extends OpMode {
    Robot1 robot=new Robot1();

    double desiredVelocity = 1400;
    boolean go = false;
    boolean doNectar = false;
    @Override
    public void init() {
        robot.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasReleased()) {
            desiredVelocity += 10;
        }
        if (gamepad1.dpadDownWasReleased()) {
            desiredVelocity -= 10;
        }
        if (gamepad1.dpadRightWasReleased()) {
            desiredVelocity += 1;
        }
        if (gamepad1.dpadLeftWasReleased()) {
            desiredVelocity -= 1;
        }
        if (gamepad1.aWasReleased()) {
            go = !go;
        }
        desiredVelocity = Range.clip(desiredVelocity, -2500,2500);
        if (go) {
            if (doNectar) {
                robot.setDesiredNectarFlywheelVelocity(desiredVelocity);
                robot.setDesiredTurbinePower(0.1);
            } else {
                robot.setDesiredFlywheelVelocity(desiredVelocity);
                robot.setDesiredElevatorPower(0.1);
            }
        } else {
            robot.setDesiredFlywheelVelocity(0);
            robot.setDesiredNectarFlywheelVelocity(0);
            robot.setDesiredTurbinePower(0);
            robot.setDesiredElevatorPower(0);
        }

        if (gamepad1.b) {
            desiredVelocity = 1400;
            go = false;
        }
        if (gamepad1.y){
            robot.setDesiredTurbinePower(-0.1);
        }
        if (gamepad1.leftBumperWasReleased()){
            doNectar = !doNectar;
        }
        if (gamepad1.x){
            robot.setDesiredElevatorPower(-0.1);
        }

        robot.setDesiredIntakePower(gamepad1.left_trigger);

        robot.act();

        telemetry.addData("Desired Velocity TPS: ", desiredVelocity);
        telemetry.addData("Desired Velocity RPM: ", desiredVelocity/robot.getFlyWheelTicksPerRotation()*60);
        telemetry.addData("Running:", go);
        telemetry.addData("Nectar?", doNectar);
        telemetry.addData("Motor rotations", robot.getFlyWheelMotorRotations());
    }
}
