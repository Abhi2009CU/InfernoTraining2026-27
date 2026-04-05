package org.firstinspires.ftc.teamcode.exampleRobot.subsystems;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.jumpypants.murphy.tasks.Task;
import com.jumpypants.murphy.util.RobotContext;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.exampleRobot.Robot;

public class Intake {

    private static Motor IntakeMotor;
    public Intake(HardwareMap hardwareMap) {
        IntakeMotor = hardwareMap.get(Motor.class, "intake");
    }

    private static int MAXPWR = 1, STOPPWR = 0, REVERSEPWR = -1;

    public static class RunIntake extends Task {
        Robot robotContext;
        public RunIntake(Robot robotContext) {
            super(robotContext);
            this.robotContext = robotContext;
        }

        @Override
        protected void initialize(RobotContext robotContext) {
        }

        @Override
        protected boolean run(RobotContext robotContext) {

            if (robotContext.GAMEPAD1.a) {
                IntakeMotor.set(MAXPWR);
            } else if (robotContext.GAMEPAD1.b) {
                IntakeMotor.set(REVERSEPWR);
            } else {
                IntakeMotor.set(STOPPWR);
            }

//            IntakeMotor.set(
//                    Math.max(1, Math.min(-1, robotContext.GAMEPAD1.left_trigger - robotContext.GAMEPAD1.right_trigger))
//            ); //left trigger is forward, right trigger is reverse

            return !robotContext.GAMEPAD1.dpadUpWasPressed(); //if pressed dpad up, return false (stop), else continue
        }
    }
}
