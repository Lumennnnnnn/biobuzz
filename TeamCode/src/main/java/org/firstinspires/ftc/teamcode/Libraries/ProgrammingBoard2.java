package org.firstinspires.ftc.teamcode.Libraries;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ProgrammingBoard2 {
    private DcMotorEx intakeWheelMotor;
    private DcMotorEx flyWheelMotor;
    private double flyWheelTicksPerRotation;
    private double intakeWheelTicksPerRotation;


    public void init(HardwareMap hwMap) {
        flyWheelMotor = hwMap.get(DcMotorEx.class, "flyWheel");
        flyWheelMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        // 6000 RPM motor is 28 ticks per rotation.
        flyWheelTicksPerRotation = 28;
        intakeWheelMotor = hwMap.get(DcMotorEx.class, "intakeWheel");
        intakeWheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // 1150 RPM motor is 145.1 ticks per rotation. https://www.gobilda.com/5203-series-yellow-jacket-planetary-gear-motor-5-2-1-ratio-24mm-length-8mm-rex-shaft-1150-rpm-3-3-5v-encoder/
        intakeWheelTicksPerRotation = 145.1;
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