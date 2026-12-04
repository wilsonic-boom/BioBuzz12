package org.firstinspires.ftc.teamcode.vision;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.teamcode.vision.HiveCellClassifier;
import java.util.List;

@TeleOp(name = "BioBuzz Hive Detector", group = "Vision")
public class HiveDetectorOpMode extends LinearOpMode {

    private AprilTagProcessor aprilTag;
    private VisionPortal visionPortal;
    private HiveCellClassifier.Alliance currentAlliance = HiveCellClassifier.Alliance.BLUE;
    private boolean lastAState = false;

    // Memory variables to track where we last saw the scorable hive
    private String lastKnownScorableSide = "UNKNOWN";
    private boolean lastSeenSide1 = false;

    @Override
    public void runOpMode() {
        aprilTag = new AprilTagProcessor.Builder()
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .build();

        visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .addProcessor(aprilTag)
                .build();

        // Allaince selectoing
        while (!isStarted() && !isStopRequested()) {
            boolean currentAState = gamepad1.a;
            if (currentAState && !lastAState) {
                if (currentAlliance == HiveCellClassifier.Alliance.BLUE) {
                    currentAlliance = HiveCellClassifier.Alliance.RED;
                } else {
                    currentAlliance = HiveCellClassifier.Alliance.BLUE;
                }
            }
            lastAState = currentAState;

            telemetry.addData("Current Alliance", currentAlliance);
            telemetry.addLine("Press A to toggle");
            telemetry.update();
            sleep(20);
        }

        while (opModeIsActive()) {
            List<AprilTagDetection> currentDetections = aprilTag.getDetections();

            boolean redDetected = false;
            boolean blueDetected = false;

            for (AprilTagDetection detection : currentDetections) {
                if (detection instanceof AprilTagClusterDetection) {
                    AprilTagClusterDetection cluster = (AprilTagClusterDetection) detection;
                    String clusterName = cluster.metadata.name;

                    if (clusterName.contains("RED")) redDetected = true;
                    if (clusterName.contains("BLUE")) blueDetected = true;
                }
            }

            // Determine which side we are currently looking at using the opp alliance tags too
            boolean currentlyOnSide1 = (currentAlliance == HiveCellClassifier.Alliance.BLUE && redDetected) || (currentAlliance == HiveCellClassifier.Alliance.RED && blueDetected);

            boolean currentlyOnSide2 = (currentAlliance == HiveCellClassifier.Alliance.BLUE && blueDetected) || (currentAlliance == HiveCellClassifier.Alliance.RED && redDetected);

            if (currentlyOnSide1) {
                lastSeenSide1 = true;
                lastKnownScorableSide = "SIDE 1";
            } else if (currentlyOnSide2) {
                lastSeenSide1 = false;
                lastKnownScorableSide = "SIDE 2";
            }

            // --- DRIVER OUTPUT ---
            if (currentAlliance == HiveCellClassifier.Alliance.BLUE) {
                if (blueDetected) {
                    telemetry.addData("Status:", "Current side scorable");
                } else if (redDetected) {
                    telemetry.addData("Status:", "Go to side 2");
                } else {
                    // if no tags seen...
                    if (lastKnownScorableSide.equals("SIDE 2")) {
                        telemetry.addData("Status:", "No tags seen got to side 1");
                    } else if (lastKnownScorableSide.equals("SIDE 1")) {
                        telemetry.addData("Status:", "No tags seen got to side 2");
                    } else {
                        telemetry.addData("Status:", "No tags whoopsies");
                    }
                }
            } else {
                // Same logic for Red Alliance
                if (redDetected) {
                    telemetry.addData("Status:", "Current side scorable");
                } else if (blueDetected) {
                    telemetry.addData("Status:", "Go to side 2");
                } else {
                    if (lastKnownScorableSide.equals("SIDE 2")) {
                        telemetry.addData("Status:", "No tags seen got to side 1");
                    } else if (lastKnownScorableSide.equals("SIDE 1")) {
                        telemetry.addData("Status:", "No tags seen got to side 2");
                    } else {
                        telemetry.addData("Status:", "No tags whoopsies");
                    }
                }
            }

            telemetry.addData("Memory:", lastKnownScorableSide);
            telemetry.update();
            sleep(20);
        }

        visionPortal.close();
    }
}
