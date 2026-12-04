package Rishitsayshi;

import dev.nextftc.robot.Telemetry;
import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;

@NextAutonomous(name = "Localisation Test Auto", group = "test")
public class PinpointLocalisationAuto extends NextOpMode {

    private final MecanumDrive drive = new MecanumDrive();

    public PinpointLocalisationAuto(Robot robot) {
        super(robot);
        drive.configure(true);
        drive.setStartPose(0, 0, 0);
    }

    @Override
    public void periodic() {
        drive.periodic();
        PoseStorage.currentPose = drive.getPose();
        Telemetry.log("Auto Pose", PoseStorage.currentPose);
    }
}
