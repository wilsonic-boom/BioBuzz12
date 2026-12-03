package Rishitsayshi;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Maxservo")
public class Maxservo extends LinearOpMode {

    @Override
    public void runOpMode() {
        Servo myServo = hardwareMap.get(Servo.class, "servo");
        myServo.scaleRange(0.0, 0.8);

        waitForStart();

        if (opModeIsActive()) {
            // Moves the servo to 0.8 (since 1.0 is scaled to 0.8)
            myServo.setPosition(1.0);

            // Keep the OpMode alive until you press Stop
            while (opModeIsActive()) {
                telemetry.addData("Servo Position", myServo.getPosition());
                telemetry.update();
            }
        }
    }
}