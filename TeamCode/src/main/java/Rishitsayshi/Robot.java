package Rishitsayshi;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import org.firstinspires.ftc.teamcode.*;
import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

@Disabled // Remove @Disabled ONLY when testing yours (and put @Disabled on the team's Robot.java)
public class Robot implements NextRobot {
    public final testsubsystem testa = new testsubsystem();
    public final Shooter Shooter = new Shooter();
    public final Transfer Transfer = new Transfer();
    public final MecanumDriveIMU drive = new MecanumDriveIMU();

    @Override
    public void periodic() {}

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(testa, Shooter, Transfer, drive);
    }
}