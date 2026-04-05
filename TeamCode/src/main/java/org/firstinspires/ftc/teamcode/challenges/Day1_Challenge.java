package org.firstinspires.ftc.teamcode.challenges;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

public class Day1_Challenge extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {

        Servo leftServo, rightServo;
        leftServo = hardwareMap.get(Servo.class, "leftServo");
        rightServo = hardwareMap.get(Servo.class, "rightServo");


        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.left_bumper || gamepad1.x) {
                leftServo.setPosition(1);
            } else{
                leftServo.setPosition(0);
            }
            if (gamepad1.right_bumper || gamepad1.x) {
                rightServo.setPosition(1);
            } else{
                rightServo.setPosition(0);
            }
        }
    }
}