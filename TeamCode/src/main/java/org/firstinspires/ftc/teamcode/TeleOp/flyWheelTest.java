package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Libraries.ProgrammingBoard2;

@TeleOp
public class flyWheelTest extends OpMode {
    ProgrammingBoard2 board=new ProgrammingBoard2();

    double desiredVelocity = 0;
    boolean go = false;
    @Override
    public void init() {
        board.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.dpadUpWasReleased()) {
            desiredVelocity += 0.1;
        }
        if (gamepad1.dpadDownWasReleased()) {
            desiredVelocity -= 0.1;
        }
        if (gamepad1.dpadRightWasReleased()) {
            desiredVelocity += 0.01;
        }
        if (gamepad1.dpadLeftWasReleased()) {
            desiredVelocity -= 0.01;
        }
        if (gamepad1.aWasReleased()) {
            go = !go;
        }
        desiredVelocity = Range.clip(desiredVelocity, -1,1);
        if (go) {
            board.setFlyWheelMotorVelocity(desiredVelocity);
        } else {
            board.setFlyWheelMotorVelocity(0);
        }

        if (gamepad1.b) {
            desiredVelocity = 0;
            go = false;
        }

        telemetry.addData("Desired Velocity TPS: ", desiredVelocity);
        telemetry.addData("Desired Velocity RPM: ", desiredVelocity/board.getFlyWheelTicksPerRotation()/60);
        telemetry.addData("Running:", go);
        telemetry.addData("Motor rotations", board.getFlyWheelMotorRotations());
    }
}
