package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.pedro.Constants;
@Configurable
public class Robot1 {
    double desiredFrontRight;
    double desiredFrontLeft;
    double desiredBackRight;
    double desiredBackLeft;
    private double flyWheelTicksPerRotation;
    private double intakeWheelTicksPerRotation;
    private ChaosConstants.Alliance myAlliance;
    Pose targetHive = new Pose(0,0);
    private ChaosConstants.ActiveHive activeHive;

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
        // 6000 RPM motor is 28 ticks per rotation.
        flyWheelTicksPerRotation = 28;
        intakeWheelMotor = hardwareMap.get(DcMotorEx.class, "intakeWheel");
        intakeWheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // 1150 RPM motor is 145.1 ticks per rotation. https://www.gobilda.com/5203-series-yellow-jacket-planetary-gear-motor-5-2-1-ratio-24mm-length-8mm-rex-shaft-1150-rpm-3-3-5v-encoder/
        intakeWheelTicksPerRotation = 145.1;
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
    public ChaosConstants.Alliance getAlliance(){
        return myAlliance;
    }
    public void setMyAlliance(ChaosConstants.Alliance newAlliance){
        myAlliance = newAlliance;
        updateTargetPose();
    }
    public Pose getTargetHive() {
        return targetHive;
    }
    public void swapActiveHive(){
        if (activeHive == ChaosConstants.ActiveHive.RIGHT){
            activeHive = ChaosConstants.ActiveHive.LEFT;
        }else{
            activeHive = ChaosConstants.ActiveHive.RIGHT;
        }
        updateTargetPose();
    }
    private void updateTargetPose(){
        if(myAlliance == ChaosConstants.Alliance.BLUE){
            if(activeHive == ChaosConstants.ActiveHive.LEFT){
                targetHive = ChaosConstants.blueLeftHive;
            }else {
                targetHive = ChaosConstants.blueRightHive;
            }
        }else {
            if(activeHive == ChaosConstants.ActiveHive.RIGHT){
                targetHive = ChaosConstants.redRightHive;
            }else{
                targetHive = ChaosConstants.redLeftHive;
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