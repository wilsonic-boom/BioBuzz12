package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.mechanisms.MecanumDriveIMU;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class Robot implements NextRobot {
    public final testsubsystem testa = new testsubsystem();
    public final Shooter Shooter = new Shooter();
    public final Transfer Transfer = new Transfer();
    public final MecanumDriveIMU drive = new MecanumDriveIMU();

    public void periodic() {}
    public Set<Mechanism> getMechanisms() {

        return Set.of(testa,Shooter,Transfer);
    }
}