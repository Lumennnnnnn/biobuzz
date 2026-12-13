package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Libraries.ProgrammingBoard2;
import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@TeleOp
public class servoTransferTest extends OpMode {
    Robot1 robot = new Robot1();

    double speed = 0;
    boolean go = false;
    @Override
    public void init() {
        robot.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasReleased()) {
            speed += 0.1;
        }
        if (gamepad1.dpadDownWasReleased()) {
            speed -= 0.1;
        }
        if (gamepad1.dpadRightWasReleased()) {
            speed += 0.01;
        }
        if (gamepad1.dpadLeftWasReleased()) {
            speed -= 0.01;
        }
        if (gamepad1.aWasReleased()) {
            go = !go;
        }
        speed = Range.clip(speed, -2500,2500);
        if (go) {
            robot.setFlyWheelMotorVelocity(2100);
            robot.setElevatorServo(speed);
        } else {
            robot.setFlyWheelMotorVelocity(0);
            robot.setElevatorServo(0);
        }

        if (gamepad1.b) {
            speed = 0;
            go = false;
        }
        telemetry.addData("Desired Velocity: ", speed);
        telemetry.addData("Running:", go);
    }
}
