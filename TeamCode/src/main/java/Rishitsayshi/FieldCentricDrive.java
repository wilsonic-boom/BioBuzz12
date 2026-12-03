package Rishitsayshi;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Rishit Pinpoint TeleOp", group = "test")
public class FieldCentricDrive extends LinearOpMode {
    MecanumDrive drive = new MecanumDrive();

    @Override
    public void runOpMode() {
        // false = keep the pose saved from PinpointLocalisationAuto
        drive.init(hardwareMap, false);
        drive.setPose(PoseStorage.currentPose);

        waitForStart();

        while (opModeIsActive()) {
            drive.update();

            if (gamepad1.y) {
                drive.zeroDriverHeading();
            }

            double forward = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double rotate = gamepad1.right_stick_x;

            drive.driveFieldRelative(forward, strafe, rotate);
        }
    }
}
