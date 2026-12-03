package Rishitsayshi;

import com.pedropathing.ivy.Command;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.sensors.NextIMU;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.drive.DriveCommands;

public class MecanumDriveIMU implements Mechanism {
    public final NextMotor frontLeft  = new NextMotor("front_left_motor");
    public final NextMotor frontRight = new NextMotor("front_right_motor");
    public final NextMotor backLeft   = new NextMotor("back_left_motor");
    public final NextMotor backRight  = new NextMotor("back_right_motor");
    public final NextIMU imu = new NextIMU("imu");

    public void configure() {
        frontLeft.setDirection(NextMotor.Direction.REVERSE);
        backLeft.setDirection(NextMotor.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);

        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
        )));
        imu.resetYaw();
    }

    public Command startFieldCentric(Gamepad gamepad) {
        return DriveCommands.mecanumDriveFieldCentric(
                frontLeft, frontRight, backLeft, backRight,
                gamepad,
                () -> imu.getYawPitchRollAngles().getYaw(AngleUnit.RADIANS)
        );
    }

    public Command zeroHeading() {
        return instant(() -> imu.resetYaw());
    }

    public double getHeadingDeg() {
        return imu.getYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }
}
