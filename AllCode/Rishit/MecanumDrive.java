package Rishitsayshi;

import com.pedropathing.ivy.Command;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

import dev.nextftc.control.geometry.Pose2d;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.sensors.NextPinpoint;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.drive.DriveCommands;

public class MecanumDrive implements Mechanism {
    public final NextMotor frontLeft  = new NextMotor("front_left_motor");
    public final NextMotor frontRight = new NextMotor("front_right_motor");
    public final NextMotor backLeft   = new NextMotor("back_left_motor");
    public final NextMotor backRight  = new NextMotor("back_right_motor");
    public final NextPinpoint pinpoint = new NextPinpoint("pinpoint");

    private double driverHeadingOffset = 0.0;

    public void configure(boolean resetOdometry) {
        frontLeft.setDirection(NextMotor.Direction.REVERSE);
        backLeft.setDirection(NextMotor.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);

        GoBildaPinpointDriver dev = pinpoint.getDevice();
        dev.setOffsets(0.0, 0.0, DistanceUnit.MM);
        dev.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        dev.setEncoderDirections(
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD
        );

        if (resetOdometry) {
            pinpoint.resetPosAndIMU();
        }
    }

    @Override
    public void periodic() {
        pinpoint.update();
    }

    public Pose2d getPose() {
        return pinpoint.getPose();
    }

    public void setStartPose(double xInches, double yInches, double headingDeg) {
        pinpoint.getDevice().setPosition(
                new Pose2D(DistanceUnit.INCH, xInches, yInches, AngleUnit.DEGREES, headingDeg)
        );
    }

    private double getRawHeadingRadians() {
        double heading = pinpoint.getDevice().getPosition().getHeading(AngleUnit.RADIANS);
        return Double.isNaN(heading) ? 0.0 : heading;
    }

    public Command zeroHeading() {
        return instant(() -> driverHeadingOffset = getRawHeadingRadians());
    }

    public Command startFieldCentric(Gamepad gamepad) {
        return DriveCommands.mecanumDriveFieldCentric(
                frontLeft, frontRight, backLeft, backRight,
                gamepad,
                () -> AngleUnit.normalizeRadians(getRawHeadingRadians() - driverHeadingOffset)
        );
    }
}
