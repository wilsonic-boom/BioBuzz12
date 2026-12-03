package Rishitsayshi;

import dev.nextftc.robot.Telemetry;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "Rishit TESTa")
public class main extends NextOpMode {

    private final Robot robot;
    boolean RampUp = true;

    public main(Robot robot) {
        super(robot);
        this.robot = robot;
    }

    @Override
    public void start() {
        robot.Transfer.RampUp().schedule();
    }

    @Override
    public void periodic() {
        if (gamepad1.yWasPressed()) {
            robot.drive.zeroDriverHeading();
        }

        double forward = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double rotate = gamepad1.right_stick_x;

        // Actually drive the robot!
        robot.drive.driveFieldRelative(forward, strafe, rotate);

        Telemetry.log("Status", "Running");
        Telemetry.log("Heading (deg)", String.format("%.1f", robot.drive.getHeadingDeg()));

        if (gamepad1.xWasPressed()) {
            if (RampUp) {
                robot.Transfer.RampDown().schedule();
            } else {
                robot.Transfer.RampUp().schedule();
            }
            RampUp = !RampUp;
        }

        if (gamepad1.right_trigger > 0.8) {
            robot.Shooter.Shoot();
        }
    }
}