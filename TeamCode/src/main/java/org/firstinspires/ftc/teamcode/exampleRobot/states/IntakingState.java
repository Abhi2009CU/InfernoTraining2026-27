package org.firstinspires.ftc.teamcode.exampleRobot.states;

import com.jumpypants.murphy.states.State;
import com.jumpypants.murphy.tasks.Task;

import org.firstinspires.ftc.teamcode.exampleRobot.Robot;

public class IntakingState implements State {
    Task mainTask;
    Robot robotContext;
    public IntakingState(Robot robotContext) {
        this.robotContext = robotContext;
    }


    @Override
    public State step() {
        robotContext.DRIVE.driveRobotCentric(robotContext.gamepad1.left_stick_x, robotContext.gamepad1.left_stick_y, robotContext.gamepad1.right_stick_x);

        if (mainTask.step()) {
            return this; // if the task is not done, stay in this state
        }

        return new OutakingState(robotContext, getName());
    }

    @Override
    public String getName() {
        return "IntakingState";
    }
}
