package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

@Configurable
public class ChaosConstants {
    public static Pose lastPose = new Pose(0,0,0);
    //blue poses TODO fix the auto poses
    public static final Pose blueRightHive = new Pose(84,90);
    public static final Pose blueLeftHive = new Pose(84, 52);
    public static final Pose resetBlue = new Pose(134, 8.5, Math.toRadians(180));
    public static final Pose blueStartShootStart = new Pose(86,134,Math.toRadians(90));
    public static final Pose blueStartShootEnd = new Pose(133, 47, Math.toRadians(180));
    public static final Pose blueCornerStart = new Pose(134, 8.5, Math.toRadians(180));
    public static final Pose blueCornerShoot = new Pose(86,21, Math.toRadians(270));
    public static final Pose blueCornerEnd = new Pose(131, 30, Math.toRadians(180));
    //red poses
    public static final Pose redRightHive = new Pose(57, 52);
    public static final Pose redLeftHive = new Pose(57, 90);
    public static final Pose resetRed = new Pose (9, 135.5, Math.toRadians(0));
    public static final Pose redStartShootStart = new Pose(55,9,Math.toRadians(270));
    public static final Pose redStartShootEnd = new Pose(9, 90, Math.toRadians(0));
    public static final Pose redCornerStart = new Pose(9, 135.5, Math.toRadians(0));
    public static final Pose redCornerShoot = new Pose(58,120, Math.toRadians(90));
    public static final Pose redCornerEnd = new Pose(12, 110, Math.toRadians(0));
    // Flower positions
    public static final Pose flower1 = new Pose(94, 19, Math.toRadians(270));
    public static final Pose flower2 = new Pose(16, 49, Math.toRadians(180));
    public static final Pose flower3 = new Pose(48, 125, Math.toRadians(90));
    public static final Pose flower4 = new Pose(124, 94, Math.toRadians(0));
    public static List<Pose> flowers = List.of(flower1,flower2,flower3,flower4);
            //other values
    public static double elevatorServoSpeed = 0.1;
    public static double turbineServoSpeed = 0.1;
    public static double minFlywheelSpeed = 1100;
    public static double maxFlywheelSpeed = 1400;
    public static double minDistance = 1;
    public static double maxDistance = 65;
    public static double minNectarFlywheelSpeed = 1600;
    public static double maxNectarFlywheelSpeed = 1900;

    public static double deployedPollenPosition = 0.57;
    public static double retractedPollenPosition = 0.1;
    public static double intakePower = 0.6;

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
    public static String fmt(double d) {
        return String.format(Locale.US, "%05.2f", d);
    }
}
