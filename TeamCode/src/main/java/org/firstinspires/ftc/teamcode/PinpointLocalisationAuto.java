package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@Autonomous(name = "Localisation Test Auto", group = "test")
public class PinpointLocalisationAuto extends LinearOpMode {
    MecanumDrive drive = new MecanumDrive();

    @Override
    public void runOpMode() {
        // true = reset & calibrate Pinpoint at the start of Auto
        drive.init(hardwareMap, true);

        // Optional: tell Pinpoint where on the field you placed the robot before Start
        // (e.g., if placed rotated 90 degrees instead of 0)
        Pose2D startPose = new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0);
        drive.setPose(startPose);

        waitForStart();

        while (opModeIsActive()) {
            drive.update();

            // Save continuously so even if Auto ends early, TeleOp has the latest pose
            PoseStorage.currentPose = drive.getPose();

            // ... your Auto actions go here ...

            telemetry.addData("Auto X (in)", "%.1f", PoseStorage.currentPose.getX(DistanceUnit.INCH));
            telemetry.addData("Auto Y (in)", "%.1f", PoseStorage.currentPose.getY(DistanceUnit.INCH));
            telemetry.addData("Auto Heading (deg)", "%.1f", PoseStorage.currentPose.getHeading(AngleUnit.DEGREES));
            telemetry.update();
        }
    }
}