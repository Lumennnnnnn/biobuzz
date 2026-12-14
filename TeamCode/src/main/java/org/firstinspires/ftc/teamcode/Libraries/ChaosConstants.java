package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

@Configurable
public class ChaosConstants {
    public static double maxDistance = 68;
    public static double minDistance = 10;
    public static double maxVelocity = 1620;
    public static double minVelocity =  1350;
    public static Pose lastPose = new Pose(0,0,0);
    public static final Pose redRightHive = new Pose(57, 52);
    public static final Pose redLeftHive = new Pose(57, 90);
    public static final Pose blueRightHive = new Pose(84,90);
    public static final Pose blueLeftHive = new Pose(84, 52);
    public static double elevatorServoSpeed = 0.1;
    public static double minFlywheelSpeed = 1000;
    public static double maxFlywheelSpeed = 2500;
    public static double minDistance = 0;
    public static double maxDistance = 72;

    public enum Alliance {
        BLUE,
        RED
    }
    public enum ActiveHive{
        LEFT,
        RIGHT
    }
    // 6000 RPM motor is 28 ticks per rotation.
    public static final double flyWheelTicksPerRotation = 28;
    // 1150 RPM motor is 145.1 ticks per rotation. https://www.gobilda.com/5203-series-yellow-jacket-planetary-gear-motor-5-2-1-ratio-24mm-length-8mm-rex-shaft-1150-rpm-3-3-5v-encoder/
    public static double intakeWheelTicksPerRotation = 145.1;

}
