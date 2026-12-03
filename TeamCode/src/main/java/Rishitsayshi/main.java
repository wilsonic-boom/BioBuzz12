package Rishitsayshi;

import com.pedropathing.ivy.commands.Commands;

import dev.nextftc.robot.Telemetry;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextTeleop(name = "Rishit TESTa")
public class main extends NextOpMode {

    private final Robot robot;
    private final CommandGamepad driver;
    private boolean RampUp = true;

    public main(Robot robot) {
        super(robot);
        this.robot = robot;

        robot.drive.configure();

        driver = new CommandGamepad(gamepad1);
        driver.y().onTrue(robot.drive.zeroHeading());
        driver.x().onTrue(Commands.instant(() -> {
            if (RampUp) {
                robot.Transfer.RampDown().schedule();
            } else {
                robot.Transfer.RampUp().schedule();
            }
            RampUp = !RampUp;
        }));
    }

    @Override
    public void start() {
        robot.Transfer.RampUp().schedule();
        robot.drive.startFieldCentric(gamepad1).schedule();
    }

    @Override
    public void periodic() {
        Telemetry.log("Status", "Running");
        Telemetry.log("Heading (deg)", String.format("%.1f", robot.drive.getHeadingDeg()));

        if (gamepad1.right_trigger > 0.8) {
            robot.Shooter.Shoot();
        }
    }
}
