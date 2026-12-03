package Rishitsayshi;

import dev.nextftc.robot.Telemetry;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "Rishit Pinpoint TeleOp", group = "test")
public class FieldCentricDrive extends NextOpMode {

    private final MecanumDrive drive = new MecanumDrive();
    private final CommandGamepad driver;

    public FieldCentricDrive(Robot robot) {
        super(robot);
        drive.configure(false);

        driver = new CommandGamepad(gamepad1);
        driver.y().onTrue(drive.zeroHeading());
    }

    @Override
    public void start() {
        drive.startFieldCentric(gamepad1).schedule();
    }

    @Override
    public void periodic() {
        drive.periodic();
        Telemetry.log("TeleOp Pose", drive.getPose());
    }
}
