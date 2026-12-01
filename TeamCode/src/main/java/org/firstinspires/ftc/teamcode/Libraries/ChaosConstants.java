package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.math.Pose;

@Configurable
public class ChaosConstants {
    public static Pose lastPose = new Pose(0,0,0);
    public static final Pose redRightHive = new Pose(57, 52);
    public static final Pose redLeftHive = new Pose(57, 90);
    public static final Pose blueRightHive = new Pose(84,90);
    public static final Pose blueLeftHive = new Pose(84, 52);
    public enum Alliance {
        BLUE,
        RED
    }
    public enum ActiveHive{
        LEFT,
        RIGHT
    }
}
