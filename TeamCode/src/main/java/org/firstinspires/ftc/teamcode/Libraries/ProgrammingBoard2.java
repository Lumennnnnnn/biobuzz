package org.firstinspires.ftc.teamcode.Libraries;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ProgrammingBoard2 {
    private DcMotorEx intakeWheelMotor;
    private DcMotorEx flyWheelMotor;
    private double flyWheelTicksPerRotation;
    private double intakeWheelTicksPerRotation;


    public void init(HardwareMap hwMap){
        flyWheelMotor = hwMap.get(DcMotorEx.class, "flyWheel");
        flyWheelMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        flyWheelTicksPerRotation = flyWheelMotor.getMotorType().getTicksPerRev();
        intakeWheelMotor = hwMap.get(DcMotorEx.class, "intakeWheel");
        intakeWheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeWheelTicksPerRotation = intakeWheelMotor.getMotorType().getTicksPerRev();
    }
    public void setFlyWheelMotorSpeed(double speed){
        flyWheelMotor.setPower(speed);
    }
    public void setFlyWheelMotorVelocity(double velocity) { flyWheelMotor.setVelocity(velocity);}
    public void setIntakeMotorSpeed(double speed){
        intakeWheelMotor.setPower(speed);
    }
    public double getFlyWheelMotorRotations(){
             return flyWheelMotor.getCurrentPosition() / flyWheelTicksPerRotation;
    }
    public double getFlyWheelTicksPerRotation() { return flyWheelTicksPerRotation; }
}