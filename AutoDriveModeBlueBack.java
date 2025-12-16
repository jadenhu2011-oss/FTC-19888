package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name="Auto Drive blueBack", group="Robot")
public class AutoDriveModeBlueBack extends LinearOpMode{
    private DcMotor shooterMotorLeft;
    private DcMotor shooterMotorRight;
    private DcMotor frontLeftDrive;
    private DcMotor backLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backRightDrive;
    private DcMotor pusherMotor;
    private DcMotor intakeMotor;
    private Servo ballStopper;

    @Override
    public void runOpMode() {

        shooterMotorLeft = hardwareMap.get(DcMotor.class, "shooterMotorLeft");
        shooterMotorRight = hardwareMap.get(DcMotor.class, "shooterMotorRight");
        pusherMotor = hardwareMap.get(DcMotor.class, "pusherMotor");

        frontLeftDrive  = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive   = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive  = hardwareMap.get(DcMotor.class, "back_right_drive");

        // Motor directions
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setDirection(DcMotor.Direction.FORWARD);

        ballStopper = hardwareMap.get(Servo.class, "stopperServo");

        // Brake mode for precise stopping
        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addLine("Ready to start Autonomous");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            /*
            sleep(1500);
            //driveForward(0.5, 1400);
            frontLeftDrive.setPower(-0.6);
            frontRightDrive.setPower(-0.6);
            backLeftDrive.setPower(-1.0);
            backRightDrive.setPower(-1.0);
            sleep(1700);

            stopMotors();
            sleep(100);

            // --- Step 3: Shoot ---
            shooterMotorLeft.setPower(0.35);
            shooterMotorRight.setPower(-0.35);
            sleep(2000);               // spin up shooter

            pusherMotor.setPower(-0.35);
            sleep(250);

            pusherMotor.setPower(0);
            shooterMotorLeft.setPower(0.455);
            shooterMotorRight.setPower(-0.455);
            sleep(2500);
            stopMotors();

            sleep(100);
            pusherMotor.setPower(-0.35);
            sleep(2000);
            pusherMotor.setPower(0);
            shooterMotorLeft.setPower(0);
            shooterMotorRight.setPower(0);
            sleep(500);
*/


            sleep(1500);
            // –––––– THIS IS FOR DRIVING TO FRONT THEN SHOOTING –––––––
            // --- Step 1: Drive forward ---
            shooterMotorLeft.setPower(-0.35);
            shooterMotorRight.setPower(-0.35);
            driveForward(0.5, 1400);  // half power, 0.2 second
            stopMotors();
            sleep(800);
            // --- Step 2: Rotate left ---
            turnLeft(0.4, 350);       // rotate left for 0.5 second
            stopMotors();

            // --- Step 3: Shoot ---
            ballStopper.setPosition(0.61);
            sleep(1000);
            ballStopper.setPosition(0.79);
            intakeMotor.setPower(0);
            pusherMotor.setPower(0);
            sleep(800);
            shooterMotorLeft.setPower(-0.36);
            shooterMotorRight.setPower(-0.36);
            intakeMotor.setPower(1);
            pusherMotor.setPower(-0.8);
            sleep(200);
            intakeMotor.setPower(0);
            pusherMotor.setPower(0);
            sleep(800);
            intakeMotor.setPower(1);
            pusherMotor.setPower(-0.8);
            sleep(200);
            intakeMotor.setPower(0);
            pusherMotor.setPower(0);
            shooterMotorLeft.setPower(-0.35);
            shooterMotorRight.setPower(-0.35);
            sleep(700);
            intakeMotor.setPower(1);
            pusherMotor.setPower(-0.8);
            sleep(600);
            shooterMotorLeft.setPower(0);
            shooterMotorRight.setPower(0);
            intakeMotor.setPower(0);
            pusherMotor.setPower(0);
            pusherMotor.setPower(0);


            // --- Step 4: Strafe left ---
            turnLeft(0.5, 350);
            stopMotors();
            sleep(1000);
            driveForward(0.5, 500);
            // strafe left for 0.8 second
            frontLeftDrive.setPower(0);
            frontRightDrive.setPower(0);
            backLeftDrive.setPower(0);
            backRightDrive.setPower(0);


            telemetry.addLine("Autonomous Complete");
            telemetry.update();


        }
    }

    // --- Helper methods ---
    private void driveForward(double power, long timeMs) {
        frontLeftDrive.setPower(power);
        frontRightDrive.setPower(power);
        backLeftDrive.setPower(power);
        backRightDrive.setPower(power);
        sleep(timeMs);
    }

    private void turnLeft(double power, long timeMs) {
        frontLeftDrive.setPower(power);
        backLeftDrive.setPower(power);
        frontRightDrive.setPower(-power);
        backRightDrive.setPower(-power);
        sleep(timeMs);
    }

    private void stopMotors() {
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backLeftDrive.setPower(0);
        backRightDrive.setPower(0);
    }
}
