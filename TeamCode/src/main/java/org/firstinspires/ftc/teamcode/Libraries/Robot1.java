package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.*;

import org.firstinspires.ftc.teamcode.pedro.Constants;
@Configurable
public class Robot1 {
    double desiredFrontRight;
    double desiredFrontLeft;
    double desiredBackRight;
    double desiredBackLeft;
    private static Alliance myAlliance = Alliance.BLUE; // Default to Blue
    Pose targetHive = new Pose(0,0);
    private static ActiveHive activeHive = ActiveHive.LEFT;

    IMU IMU;
    DcMotor FrontLeftMotor;
    DcMotor BackLeftMotor;
    DcMotor FrontRightMotor;
    DcMotor BackRightMotor;
    private DcMotorEx intakeWheelMotor;
    private DcMotorEx flyWheelMotor;

    public void init(HardwareMap hardwareMap) { //init, runs during the init phase of teleop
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
        flyWheelMotor = hardwareMap.get(DcMotorEx.class, "flyWheel");
        flyWheelMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        intakeWheelMotor = hardwareMap.get(DcMotorEx.class, "intakeWheel");
        intakeWheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void resetIMU() {
        IMU.resetYaw();
    }//this can be helpful

    public void setDesiredBackLeft(double desiredBackLeft) {
        this.desiredBackLeft = desiredBackLeft;
    }

    public void setDesiredBackRight(double desiredBackRight) {
        this.desiredBackRight = desiredBackRight;
    }

    public void setDesiredFrontLeft(double desiredFrontLeft) {
        this.desiredFrontLeft = desiredFrontLeft;
    }

    public void setDesiredFrontRight(double desiredFrontRight) {
        this.desiredFrontRight = desiredFrontRight;
    }

    public void motorTest(DcMotor motor, double power) {
        motor.setPower(power);
    }

    public void actMotors() {
        FrontRightMotor.setPower(desiredFrontRight);
        FrontLeftMotor.setPower(desiredFrontLeft);
        BackRightMotor.setPower(desiredBackRight);
        BackLeftMotor.setPower(desiredBackLeft);
    }
    public Pose HiveAim(Pose currentPose){
        double targetHeading = Math.atan2(targetHive.y(), targetHive.x()); // radians
        return new Pose(currentPose.x(), currentPose.y(), targetHeading);
    }
    public Alliance getAlliance(){
        return myAlliance;
    }
    public void setMyAlliance(Alliance newAlliance){
        myAlliance = newAlliance;
        updateTargetPose();
    }
    public Pose getTargetHive() {
        return targetHive;
    }
    public void swapActiveHive(){
        if (activeHive == ActiveHive.RIGHT){
            activeHive = ActiveHive.LEFT;
        }else{
            activeHive = ActiveHive.RIGHT;
        }
        updateTargetPose();
    }
    private void updateTargetPose(){
        if(myAlliance == Alliance.BLUE){
            if(activeHive == ActiveHive.LEFT){
                targetHive = blueLeftHive;
            }else {
                targetHive = blueRightHive;
            }
        }else {
            if(activeHive == ActiveHive.RIGHT){
                targetHive = redRightHive;
            }else{
                targetHive = redLeftHive;
            }
        }
    }
    public void setFlyWheelMotorSpeed(double speed){
        flyWheelMotor.setPower(speed);
    }
    public void setFlyWheelMotorVelocity(double velocity) { flyWheelMotor.setVelocity(velocity);}
    public void setIntakeMotorSpeed(double speed){ intakeWheelMotor.setPower(speed); }
    public void setIntakeMotorVelocity(double velocityTPS) { intakeWheelMotor.setVelocity(velocityTPS);}
    public double getFlyWheelMotorRotations(){
        return flyWheelMotor.getCurrentPosition() / flyWheelTicksPerRotation;
    }
    public double getFlyWheelTicksPerRotation() { return flyWheelTicksPerRotation; }
    public double getIntakeWheelTicksPerRotation() { return intakeWheelTicksPerRotation; }
}