package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import static org.firstinspires.ftc.teamcode.Libraries.ChaosConstants.*;

@Configurable
public class Robot1 {
    double desiredFrontRight;
    double desiredFrontLeft;
    double desiredBackRight;
    double desiredBackLeft;
    double desiredFlywheelVelocity;
    double desiredNectarFlywheelVelocity;
    double desiredIntakePower;
    double desiredElevatorPower;
    double desiredTurbinePower;
    static double desiredPollenExtractorPosition = retractedPollenPosition;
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
    private DcMotorEx nectarFlywheelMotor;
    CRServo elevatorServo;
    CRServo turbine;
    Servo pollenExtractor;
    private final TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();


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
        nectarFlywheelMotor = hardwareMap.get(DcMotorEx.class, "nectarFlywheel");
        flyWheelMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        nectarFlywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flyWheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        intakeWheelMotor = hardwareMap.get(DcMotorEx.class, "intakeWheel");
        intakeWheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        intakeWheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // 1150 RPM motor is 145.1 ticks per rotation. https://www.gobilda.com/5203-series-yellow-jacket-planetary-gear-motor-5-2-1-ratio-24mm-length-8mm-rex-shaft-1150-rpm-3-3-5v-encoder/
        intakeWheelTicksPerRotation = 145.1;
        elevatorServo = hardwareMap.crservo.get("elevatorServo");
        elevatorServo.setDirection(DcMotorSimple.Direction.REVERSE);
        turbine = hardwareMap.crservo.get("turbine");
        turbine.setDirection(DcMotorSimple.Direction.REVERSE);
        pollenExtractor = hardwareMap.servo.get("pollenExtractor");
        updateTargetPose();

    }

    public void resetIMU() {
        IMU.resetYaw();
    }//this can be helpful

    public void setDesiredBackLeft(double desiredBackLeft) {     this.desiredBackLeft   = desiredBackLeft; }
    public void setDesiredBackRight(double desiredBackRight) {   this.desiredBackRight  = desiredBackRight; }
    public void setDesiredFrontLeft(double desiredFrontLeft) {   this.desiredFrontLeft  = desiredFrontLeft; }
    public void setDesiredFrontRight(double desiredFrontRight) { this.desiredFrontRight = desiredFrontRight; }

    public void actDriveMotors() { //act drive function
        FrontRightMotor.setPower(desiredFrontRight);
        FrontLeftMotor.setPower(desiredFrontLeft);
        BackRightMotor.setPower(desiredBackRight);
        BackLeftMotor.setPower(desiredBackLeft);
    }
    public void actFlywheel(){ flyWheelMotor.setVelocity(desiredFlywheelVelocity); }
    public void actNectarFlywheel(){ nectarFlywheelMotor.setVelocity(desiredNectarFlywheelVelocity);    }
    public void actIntake() { intakeWheelMotor.setPower(desiredIntakePower); }
    public void actElevator() { elevatorServo.setPower(desiredElevatorPower); }
    public void actTurbine() { turbine.setPower(desiredTurbinePower); }
    public void actPollenExtractor() {pollenExtractor.setPosition(desiredPollenExtractorPosition);}
    public void act() {
        actElevator();
        actFlywheel();
        actIntake();
        actNectarFlywheel();
        actTurbine();
        actPollenExtractor();
    }

    public Pose HiveAim(Pose currentPose){ //this aims at the hive
        double tX = -(targetHive.x() - currentPose.x());
        double tY = -(targetHive.y() - currentPose.y());
        double targetHeading = Math.atan2(tY, tX); // radians
        return new Pose(currentPose.x(), currentPose.y(), targetHeading);
    }
    public double distanceFromHive(Pose current){
        return getTargetHive().distance(current);
    }
    public Alliance getAlliance(){
        return myAlliance;
    }
    public void setMyAlliance(Alliance newAlliance){
        myAlliance = newAlliance;
        updateTargetPose();
    }
    public Pose getTargetHive() { //this lets us know what hive we're aiming at
        return targetHive;
    }
    public ActiveHive getActiveHive() {
        return activeHive;
    }
    public void swapActiveHive(){ //switches which hive we're pointed at
        if (activeHive == ActiveHive.RIGHT){
            activeHive = ActiveHive.LEFT;
        }else{
            activeHive = ActiveHive.RIGHT;
        }
        updateTargetPose();
    }
    private void updateTargetPose(){ //sets which target pose we're using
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

    public void setFlyWheelMotorVelocity(double velocity) { flyWheelMotor.setVelocity(velocity);} //sets flywheel velocity
    public void setIntakeMotorSpeed(double speed){ intakeWheelMotor.setPower(speed); } //sets the intake motor speed
    public void setIntakeMotorVelocity(double velocityTPS) { intakeWheelMotor.setVelocity(velocityTPS);}
    public double getFlyWheelMotorRotations(){ return flyWheelMotor.getCurrentPosition() / flyWheelTicksPerRotation; }
    public double getFlyWheelTicksPerRotation() { return flyWheelTicksPerRotation; }
    public double getIntakeWheelTicksPerRotation() { return intakeWheelTicksPerRotation; }
    public void setElevatorServo(double speed){ elevatorServo.setPower(speed); }
    public void setDesiredIntakePower(double power){ desiredIntakePower = power; }
    public double getDesiredIntakePower(){    return desiredIntakePower; }
    public void setDesiredElevatorPower(double power){ desiredElevatorPower = power; }
    public void setDesiredTurbinePower(double power) { desiredTurbinePower = power; }
    public double getDesiredTurbinePower() { return desiredTurbinePower; }
    public double getDesiredElevatorPower() { return desiredElevatorPower; }
    public void setDesiredFlywheelVelocity(double velocity){ desiredFlywheelVelocity = velocity; }
    public void setDesiredNectarFlywheelVelocity(double velocity){ desiredNectarFlywheelVelocity = velocity; }
    public double getDesiredFlywheelVelocity(){ return desiredFlywheelVelocity; }
    public double getDesiredNectarFlywheelVelocity(){ return desiredNectarFlywheelVelocity; }
    public void DeployPollenExtractor() {  desiredPollenExtractorPosition = deployedPollenPosition; }
    public void RetractPollenExtractor() { desiredPollenExtractorPosition = retractedPollenPosition;  }
    public double getDesiredPollenExtractorPosition() { return desiredPollenExtractorPosition; }

    public void shoot(Pose current) {
        double distance = current.distance(getTargetHive());
        // Run the transfer servo
        desiredElevatorPower = elevatorServoSpeed;
        // Run the flywheel at the correct speed
        desiredFlywheelVelocity = Range.scale(distance, ChaosConstants.minDistance, ChaosConstants.maxDistance, ChaosConstants.minFlywheelSpeed, ChaosConstants.maxFlywheelSpeed);
        panelsTelemetry.addData("TargetFlywheelSpeed:", desiredFlywheelVelocity);
    }

    public void stopShooting() {
        desiredElevatorPower = 0.0;
        desiredFlywheelVelocity = 0.0;

    }

    public void shootNectar(Pose current){
        double distance = current.distance(getTargetHive());
        //run the transfer servo
        desiredTurbinePower = turbineServoSpeed;
        // Run the flywheel at the correct speed
        desiredNectarFlywheelVelocity = Range.scale(distance, ChaosConstants.minDistance, ChaosConstants.maxDistance, ChaosConstants.minNectarFlywheelSpeed, ChaosConstants.maxNectarFlywheelSpeed);
        panelsTelemetry.addData("TargetNectarFlywheelSpeed:", desiredNectarFlywheelVelocity);
    }

    public void stopShootingNectar(){
        desiredTurbinePower = 0.0;
        desiredNectarFlywheelVelocity = 0.0;
    }


    public Pose closestFlowerPose(Pose pose) {
        // Find the closest flower to pose
        double minDistanceToFlower = 1000;
        Pose minPoseToFlower = new Pose(0,0,0);
        for (Pose f : flowers) {
            double myDistance = f.distance(pose);
            if (myDistance < minDistanceToFlower) {
                minPoseToFlower = f;
                minDistanceToFlower = myDistance;
            }
        }
        return minPoseToFlower;
    }

    public void pickhive(Pose pose) {
        if (myAlliance == Alliance.BLUE) {
            if (pose.y() < 72) {
                activeHive = ActiveHive.LEFT;
            } else {
                activeHive = ActiveHive.RIGHT;

            }
        } else {
            if (pose.y() < 72) {
                activeHive = ActiveHive.RIGHT;
            } else {
                activeHive = ActiveHive.LEFT;
            }
        }
        updateTargetPose();
    }
}