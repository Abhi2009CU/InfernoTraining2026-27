package org.firstinspires.ftc.teamcode.exampleRobot;

import com.arcrobotics.ftclib.drivebase.MecanumDrive;
import com.jumpypants.murphy.util.RobotContext;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.exampleRobot.subsystems.Intake;
import org.firstinspires.ftc.teamcode.exampleRobot.subsystems.Shooter;


public class Robot extends RobotContext {
    public static Telemetry telemetry;
    public static Gamepad gamepad1, gamepad2;
    public static MecanumDrive DRIVE;
    public static Intake INTAKE;
    public static Shooter SHOOTER;

    public Robot(Telemetry telemetry, Gamepad gamepad1, Gamepad gamepad2, MecanumDrive DRIVE, Intake INTAKE, Shooter SHOOTER) {
        super(telemetry, gamepad1, gamepad2);
        this.telemetry = telemetry;
        this.gamepad1 = gamepad1;
        this.gamepad2 = gamepad2;
        this.DRIVE = DRIVE;
        this.INTAKE = INTAKE;
        this.SHOOTER = SHOOTER;
    }
}
