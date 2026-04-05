package org.firstinspires.ftc.teamcode.exampleRobot.opmodes;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.jumpypants.murphy.states.StateMachine;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.exampleRobot.Robot;
import org.firstinspires.ftc.teamcode.exampleRobot.states.IntakingState;
import org.firstinspires.ftc.teamcode.exampleRobot.subsystems.Intake;
import org.firstinspires.ftc.teamcode.exampleRobot.subsystems.Shooter;

public class MainTeleOp extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        StateMachine stateMachine = null;

        while (opModeInInit()) {
            Robot robotContext = new Robot(
                    telemetry,
                    gamepad1,
                    gamepad2,
                    new com.arcrobotics.ftclib.drivebase.MecanumDrive(
                            hardwareMap.get(Motor.class, "frontLeft"),
                            hardwareMap.get(Motor.class, "backLeft"),
                            hardwareMap.get(Motor.class, "frontRight"),
                            hardwareMap.get(Motor.class, "backRight")
                    ),

                    new Intake(hardwareMap),
                    new Shooter(hardwareMap)
            );

            stateMachine = new StateMachine(new IntakingState(robotContext), robotContext);
        }


        while (opModeIsActive()) {
//            robotContext.DRIVE.driveRobotCentric(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x);
            stateMachine.step();
        }
    }
}
