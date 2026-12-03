package Rishitsayshi;

import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Telemetry;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "Rishit Maxservo")
public class Maxservo extends NextOpMode {

    private final NextServo myServo = new NextServo("servo");

    public Maxservo(Robot robot) {
        super(robot);
    }

    @Override
    public void start() {
        myServo.setPosition(0.8);
    }

    @Override
    public void periodic() {
        Telemetry.log("Servo Position", myServo.getPosition());
    }
}