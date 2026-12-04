package org.firstinspires.ftc.teamcode.vision;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.opencv.ColorBlobLocatorProcessor;
import org.firstinspires.ftc.vision.opencv.ColorRange;
import org.firstinspires.ftc.vision.opencv.ColorSpace;
import org.opencv.core.RotatedRect;
import org.opencv.core.Scalar;

import java.util.ArrayList;
import java.util.List;

@TeleOp(name = "Pollen Detector", group = "Vision")
public class PollenDetectorOpMode extends LinearOpMode {

    private PollenDetector pollenDetector;

    @Override
    public void runOpMode() {

        pollenDetector = new PollenDetector();

        pollenDetector.init(
                hardwareMap.get(WebcamName.class, "Webcam 1")
        );

        telemetry.addLine("Looking for pollen...");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            List<PollenDetector.PollenTarget> targets =
                    pollenDetector.getDetectedPollen();

            telemetry.addData(
                    "Raw blobs",
                    pollenDetector.getRawBlobCount()
            );

            telemetry.addData(
                    "Accepted pollen",
                    targets.size()
            );

            for (int i = 0; i < targets.size(); i++) {

                PollenDetector.PollenTarget target =
                        targets.get(i);

                telemetry.addLine(String.format(
                        "Pollen %d: X=%.0f Y=%.0f Area=%.0f Ratio=%.2f",
                        i + 1,
                        target.x,
                        target.y,
                        target.area,
                        target.aspectRatio
                ));
            }

            telemetry.update();

            sleep(20);
        }

        pollenDetector.close();
    }
}
