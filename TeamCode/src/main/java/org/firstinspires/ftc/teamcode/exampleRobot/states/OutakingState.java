package org.firstinspires.ftc.teamcode.exampleRobot.states;

import com.jumpypants.murphy.states.State;
import com.jumpypants.murphy.tasks.SequentialTask;
import com.jumpypants.murphy.tasks.Task;

import org.firstinspires.ftc.teamcode.exampleRobot.Robot;
import org.firstinspires.ftc.teamcode.exampleRobot.subsystems.Intake;

public class OutakingState implements State {
    Robot robotContext;
    Task mainTask;
    public OutakingState(Robot robotContext, String name) {
        this.robotContext = robotContext;

        mainTask =  new SequentialTask(robotContext,
                new Intake.RunIntake(robotContext)
        );

    }

    @Override
    public State step() {
        robotContext.DRIVE.driveRobotCentric(robotContext.gamepad1.left_stick_x, robotContext.gamepad1.left_stick_y, robotContext.gamepad1.right_stick_x);

        if (mainTask.step()) {
            return this;
        }

        return new IntakingState(robotContext);
    }

    @Override
    public String getName() {
        return "OutakingState";
    }
}
