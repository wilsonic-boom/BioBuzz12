package org.firstinspires.ftc.teamcode.vision;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.opencv.ColorBlobLocatorProcessor;
import org.firstinspires.ftc.vision.opencv.ColorRange;
import org.firstinspires.ftc.vision.opencv.ColorSpace;

import org.opencv.core.RotatedRect;
import org.opencv.core.Scalar;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.imgproc.Imgproc;

import java.util.ArrayList;
import java.util.List;

public class PollenDetector {

    private ColorBlobLocatorProcessor colorLocator;
    private VisionPortal visionPortal;

    // CALIBRATION SETTINGS

    // HSV colour thresholds
    private static final Scalar MIN_HSV =
            new Scalar(20, 100, 80);

    private static final Scalar MAX_HSV =
            new Scalar(35, 255, 255);

    // Blob area thresholds
    private static final double MIN_AREA = 300;
    private static final double MAX_AREA = 20000;

    // Maximum width-to-height ratio
    private static final double MAX_ASPECT_RATIO = 1.8;

    // DETECTION DATA

    public static class PollenTarget {

        public final double x;
        public final double y;
        public final double area;
        public final double aspectRatio;

        public PollenTarget(
                double x,
                double y,
                double area,
                double aspectRatio) {

            this.x = x;
            this.y = y;
            this.area = area;
            this.aspectRatio = aspectRatio;
        }
    }

    private int rawBlobCount = 0;

    public int getRawBlobCount() {
        return rawBlobCount;
    }

    // INITIALISATION

    public void init(WebcamName camera) {

        ColorRange yellowRange = new ColorRange(
                ColorSpace.HSV,
                MIN_HSV,
                MAX_HSV
        );

        colorLocator =
                new ColorBlobLocatorProcessor.Builder()
                        .setTargetColorRange(yellowRange)
                        .setContourMode(
                                ColorBlobLocatorProcessor.ContourMode.EXTERNAL_ONLY)
                        .setDrawContours(true)
                        .build();

        visionPortal = new VisionPortal.Builder()
                .setCamera(camera)
                .addProcessor(colorLocator)
                .build();
    }


    // GET DETECTED POLLEN


    public List<PollenTarget> getDetectedPollen() {

        List<ColorBlobLocatorProcessor.Blob> blobs =
                colorLocator.getBlobs();

        List<PollenTarget> targets = new ArrayList<>();

        rawBlobCount = blobs.size();

        for (ColorBlobLocatorProcessor.Blob blob : blobs) {

            double area = blob.getContourArea();

            RotatedRect box = blob.getBoxFit();

            double width = box.size.width;
            double height = box.size.height;

            if (width <= 0 || height <= 0) {
                continue;
            }

            // Calculate aspect ratio
            double aspectRatio =
                    Math.max(width, height) /
                            Math.min(width, height);

            // Calculate circularity
            MatOfPoint2f contour2f = new MatOfPoint2f(
                    blob.getContour().toArray()
            );

            double perimeter = Imgproc.arcLength(contour2f, true);

            contour2f.release();

            if (perimeter <= 0) {
                continue;
            }

            double circularity =
                    (4 * Math.PI * area) /
                            (perimeter * perimeter);

            // Filter by size, shape and circularity
            if (area >= MIN_AREA &&
                    area <= MAX_AREA &&
                    aspectRatio <= MAX_ASPECT_RATIO &&
                    circularity >= 0.65) {

                targets.add(new PollenTarget(
                        box.center.x,
                        box.center.y,
                        area,
                        aspectRatio
                ));
            }
        }

        return targets;
    }


    // CLEANUP

    public void close() {

        if (visionPortal != null) {
            visionPortal.close();
        }
    }
}