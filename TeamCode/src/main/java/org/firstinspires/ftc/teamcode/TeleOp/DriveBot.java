package org.firstinspires.ftc.teamcode.TeleOp;

import android.annotation.SuppressLint;

import com.bylazar.configurables.annotations.IgnoreConfigurable;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.Libraries.Robot1;

@Disabled
@TeleOp(name = "DriveBot", group = "TeleOp")
public class DriveBot extends OpMode {
    IMU IMU;
    DcMotor FrontLeftMotor;
    DcMotor BackLeftMotor;
    DcMotor FrontRightMotor;
    DcMotor BackRightMotor;

    @IgnoreConfigurable
    static TelemetryManager telemetryM;

    Robot1 robot = new Robot1();

    @Override
    public void init() {
        IMU = hardwareMap.get(IMU.class, "imu");
        FrontLeftMotor = hardwareMap.dcMotor.get("frontLeft");
        BackLeftMotor = hardwareMap.dcMotor.get("backLeft");
        FrontRightMotor = hardwareMap.dcMotor.get("frontRight");
        BackRightMotor = hardwareMap.dcMotor.get("backRight");
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD));
        IMU.initialize(parameters);
        BackRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        FrontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        telemetry.update();
    }

    @SuppressLint("DefaultLocale")
    @Override
    public void loop() {
        //Driving----------------
        double y = gamepad1.left_stick_y/2;   // Forward/back
        double x = gamepad1.left_stick_x/2;    // Strafe
        double rx = -gamepad1.right_stick_x/2;  // Turn



        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1); //Math

        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        // Set motor powers
        FrontLeftMotor.setPower(frontLeftPower);
        BackLeftMotor.setPower(backLeftPower);
        FrontRightMotor.setPower(frontRightPower);
        BackRightMotor.setPower(backRightPower);
        //Driving----------------


        telemetry.addData("Gamepad 1 right stick", gamepad1.right_stick_x);
        telemetry.addData("Gamepad 1 b", gamepad1.b);
        telemetry.addData("difference of left and right sticks on gamepad 1", (gamepad1.left_stick_y-gamepad1.right_stick_y));
        telemetry.addData("sum of right and left triggers on gamepad 1", gamepad1.right_trigger+gamepad1.left_trigger);
        telemetry.update();

    }
    @Override
    public void stop() {
        telemetry.addLine("Stopped");
        telemetry.update();
    }
}