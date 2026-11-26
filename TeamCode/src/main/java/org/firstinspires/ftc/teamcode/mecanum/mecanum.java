package org.firstinspires.ftc.teamcode.mecanum;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.sensors.NextPinpoint;
import dev.nextftc.robot.Mechanism;

public class mecanum implements Mechanism {
    // declares 4 motors and IMU, although i have no idea what they are named in the control
    // hub so i just made some up.

    public final NextMotor frontLeft = new NextMotor("front_left");
    public final NextMotor frontRight = new NextMotor("front_right");
    public final NextMotor backLeft = new NextMotor("back_left");
    public final NextMotor backRight = new NextMotor("back_right");

    public final NextPinpoint pinpoint = new NextPinpoint("pinpoint");
    // i think we are using gobilda pinpoint? for field centric drive.

    public mecanum() {
        frontLeft.setDirection(NextMotor.Direction.REVERSE);
        backLeft.setDirection(NextMotor.Direction.REVERSE);
        pinpoint.resetPosAndIMU();
        // reverse left motors because motors are placed in opposite directions
        // resets pinpoint position and IMU so the starting heading is 0 in its start position.
    }

    @Override
    public void periodic() {
        pinpoint.update(); // update so the data stays fresh
    }

    public double getHeading() {
        return pinpoint.getPose().heading.toDouble(); // returns heading in radians, used by field centric.
    }
}