package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

@Configurable
public class ChaosConstants {
    public static Pose lastPose = new Pose(0,0,0);
    //blue poses TODO fix the poses
    public static final Pose blueRightHive = new Pose(84,90);
    public static final Pose blueLeftHive = new Pose(84, 52);
    public static final Pose resetBlue = new Pose(134, 8.5, 180);
    public static final Pose blueStartShootStart = new Pose(82.5,9,270);
    public static final Pose blueStartShootMiddle1 = new Pose(80, 18, 220);
    public static final Pose blueStartShootMiddle2 = new Pose(134, 70, 180);
    public static final Pose blueStartShootEnd = new Pose(134, 45, 180);
    //red poses
    public static final Pose redRightHive = new Pose(57, 52);
    public static final Pose redLeftHive = new Pose(57, 90);
    public static final Pose resetRed = new Pose (9, 135.5, 0);
    public static final Pose redStartShootStart = new Pose(58.5,134,90);
    public static final Pose redStartShootMiddle1 = new Pose(60, 122, 45);
    public static final Pose redStartShootMiddle2 = new Pose(9, 70, 0);
    public static final Pose redStartShootEnd = new Pose(9, 95, 0);
    //other values
    public static double elevatorServoSpeed = 0.1;
    public static double minFlywheelSpeed = 1100;
    public static double maxFlywheelSpeed = 1400;
    public static double minDistance = 1;
    public static double maxDistance = 65;
    public static double minNectarFlywheelSpeed = 1600;
    public static double maxNectarFlywheelSpeed = 1900;

    public static double deployedPollenPosition = 0.5;
    public static double retractedPollenPosition = 0.44;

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
