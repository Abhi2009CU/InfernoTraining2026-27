package org.firstinspires.ftc.teamcode.exampleRobot.subsystems;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.jumpypants.murphy.tasks.Task;
import com.jumpypants.murphy.util.RobotContext;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.exampleRobot.Robot;

public class Shooter {
    private static Motor OutakeMotor;
    public Shooter(HardwareMap hardwareMap) {
        OutakeMotor = hardwareMap.get(Motor.class, "LaunchMotor");
    }

    public static class ShootTask extends Task {
        Robot robotcontext;
        public ShootTask(Robot robotContext) {
            super(robotContext);
            this.robotcontext = robotContext;
        }

        @Override
        protected void initialize(RobotContext robotContext) {
            new setShooterSpeed((Robot) robotContext, 1); // set shooter speed to max
        }

        @Override
        protected boolean run(RobotContext robotContext) {
            return false; // task is complete
        }
    }

    public static class setShooterSpeed extends Task {
        Robot robotContext;
        double s;

        public setShooterSpeed(Robot robotContext, double speed) {
            super(robotContext);
            this.robotContext = robotContext;
            this.s = speed;
        }

        @Override
        protected void initialize(RobotContext robotContext) {
            OutakeMotor.set(s);
        }

        @Override
        protected boolean run(RobotContext robotContext) {
            return false; // task is complete
        }
    }
}
