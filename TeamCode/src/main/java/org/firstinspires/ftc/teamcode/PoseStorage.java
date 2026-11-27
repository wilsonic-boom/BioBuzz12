package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;


public class PoseStorage {
    public static Pose2D currentPose = new Pose2D(
            DistanceUnit.MM, 0.0, 0.0, AngleUnit.RADIANS, 0.0
    );
}