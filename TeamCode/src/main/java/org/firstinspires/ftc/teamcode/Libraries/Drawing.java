package org.firstinspires.ftc.teamcode.Libraries;

import com.bylazar.field.FieldManager;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.follower.Follower;
import com.bylazar.field.PanelsField;
import com.bylazar.field.Style;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathSegment;

import java.util.List;

public class Drawing {
    private final static FieldManager panelsField = PanelsField.INSTANCE.getField();
    private final static TelemetryManager panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

    private static final Style robotLook = new Style("", "#3F51B5", 0.75 );
    private static final Style historyLook = new Style("", "#4CAF50", 0.75);
    private static final int ROBOT_RADIUS = 9;


    /**
     * This prepares Panels Field for using Pedro Offsets
     */
    public static void init() {
        panelsField.setOffsets(PanelsField.INSTANCE.getPresets().getPEDRO_PATHING());
    }

    /**
     * This draws everything that will be used in the Follower's telemetryDebug() method. This takes
     * a Follower as an input, so an instance of the DashboardDrawingHandler class is not needed.
     *
     * @param follower Pedro Follower instance.
     */
    public static void drawDebug(Follower follower) {
        if (follower.currentPath() != null) {
            drawPath(follower.currentPath(), robotLook);
            Pose closestPoint = follower.closestPose();
            drawRobot(closestPoint, robotLook);
        }
        drawRobot(follower.pose(), historyLook);

        sendPacket();
    }
    public static void drawTarget(Pose pose, Style style) {
        if (pose == null || Double.isNaN(pose.x()) || Double.isNaN(pose.y()) || Double.isNaN(pose.heading())) {
            return;
        }

        panelsField.setStyle(style);
        panelsField.moveCursor(pose.x(), pose.y());
        panelsField.circle(3);
    }
    /**
     * This draws a robot at a specified Pose with a specified
     * look. The heading is represented as a line.
     *
     * @param pose  the Pose to draw the robot at
     * @param style the parameters used to draw the robot with
     */
    public static void drawRobot(Pose pose, Style style) {
        if (pose == null || Double.isNaN(pose.x()) || Double.isNaN(pose.y()) || Double.isNaN(pose.heading())) {
            return;
        }

        panelsField.setStyle(style);
        panelsField.moveCursor(pose.x(), pose.y());
        panelsField.circle(ROBOT_RADIUS);

        // TODO: Draw heading indicator
        double heading_x = Math.cos(pose.heading())*ROBOT_RADIUS + pose.x();
        double heading_y = Math.sin(pose.heading())*ROBOT_RADIUS + pose.y();
        panelsField.line(heading_x, heading_y);
        //panelsTelemetry.addData("heading_x", heading_x);
        //panelsTelemetry.addData("heading_y", heading_y);

    }

    /**
     * This draws a robot at a specified Pose. The heading is represented as a line.
     *
     * @param pose the Pose to draw the robot at
     */
    public static void drawRobot(Pose pose) {
        drawRobot(pose, robotLook);
    }

    /**
     * This draws a Path with a specified look.
     *
     * @param path  the Path to draw
     * @param style the parameters used to draw the Path with
     */
    public static void drawPath(Path path, Style style) {
        final int POINTS_PER_SEGMENT = 5;
        panelsField.setStyle(style);
        Pose p = path.get(0);
        panelsField.moveCursor(p.x(), p.y());

        List<PathSegment> segments = path.getSegments();
        for (PathSegment s : segments) {
            for (int i = 0; i < POINTS_PER_SEGMENT; i++) {
                p = s.get(i/(POINTS_PER_SEGMENT*1.0));
                panelsField.line(p.x(), p.y());
                panelsField.moveCursor(p.x(),p.y());
            }
        }
    }


    /**
     * This tries to send the current packet to FTControl Panels.
     */
    public static void sendPacket() {
        panelsField.update();
    }
}
