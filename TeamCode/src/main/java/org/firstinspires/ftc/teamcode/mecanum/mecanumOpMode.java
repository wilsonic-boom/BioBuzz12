//
//package org.firstinspires.ftc.teamcode.opmodes;
//
//import dev.nextftc.robot.drive.DriveCommands;
//import dev.nextftc.robot.opmode.NextOpMode;
//import dev.nextftc.robot.opmode.NextTeleop;
//
//import org.firstinspires.ftc.teamcode.NextRobot.NEXTrobot;
//
//@NextTeleop(name = "MecanumDrive")
//public class mecanumOpMode extends NextOpMode {
//
//    private final NEXTrobot robot;
//
//    public mecanumOpMode(NEXTrobot robot) {
//        super(robot);
//        this.robot = robot;
//    }
//
//    @Override
//    public void start() {
//        DriveCommands.mecanumDriveFieldCentric(
//                robot.drive.frontLeft,
//                robot.drive.frontRight,
//                robot.drive.backLeft,
//                robot.drive.backRight,
//                gamepad1,
//                () -> robot.drive.getHeading()
//        ).schedule();
//    }
//}
