package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name="Auto Drive blueFront", group="Robot")
public class AutoDriveModeBlueFront extends LinearOpMode {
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

        // --- Hardware map ---
        shooterMotorLeft = hardwareMap.get(DcMotor.class, "shooterMotorLeft");
        shooterMotorRight = hardwareMap.get(DcMotor.class, "shooterMotorRight");
        pusherMotor = hardwareMap.get(DcMotor.class, "pusherMotor");

        frontLeftDrive  = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive   = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive  = hardwareMap.get(DcMotor.class, "back_right_drive");

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setDirection(DcMotor.Direction.FORWARD);

        ballStopper = hardwareMap.get(Servo.class, "stopperServo");
        // --- Motor directions ---
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
        shooterMotorRight.setDirection(DcMotor.Direction.REVERSE); // so both spin same way

        // --- Brake mode ---
        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addLine("Ready to start Autonomous");
        telemetry.update();

        waitForStart();

        if (opModeIsActive()) {
            sleep(1500);

            // --- Step 1: Drive backward ---
            shooterMotorLeft.setPower(-0.35);
            shooterMotorRight.setPower(-0.35);
            driveBackward(0.5, 1000);
            stopMotors();

            // --- Step 3: Shoot ---
            shootSequence();

            turnLeft(0.5, 800);
            intakeMotor.setPower(1);
            pusherMotor.setPower(-0.8);
            sleep(200);
            driveBackward(0.5, 700);
            stopMotors();
            sleep(200);
            intakeMotor.setPower(0);
            pusherMotor.setPower(0);
            driveForward(0.5, 700);
            stopMotors();
            sleep(200);
            turnLeft(0.5, 500);
            sleep(200);
            shootSequence();
            
            // --- Step 3: Move into position ---
            turnLeft(0.5, 350);
            stopMotors();
            sleep(1000);
            driveForward(0.5, 500);
            stopMotors();

            telemetry.addLine("Autonomous Complete");
            telemetry.update();
        }
    }

    // --- Helper methods ---
    private void driveBackward(double power, long timeMs) {
        frontLeftDrive.setPower(-power);
        frontRightDrive.setPower(-power);
        backLeftDrive.setPower(-power);
        backRightDrive.setPower(-power);
        sleep(timeMs);
    }

    private void turnLeft(double power, long timeMs) {
        frontLeftDrive.setPower(power);
        backLeftDrive.setPower(power);
        frontRightDrive.setPower(-power);
        backRightDrive.setPower(-power);
        sleep(timeMs);
    }

    private void turnRight(double power, long timeMs) {
        frontLeftDrive.setPower(-power);
        backLeftDrive.setPower(-power);
        frontRightDrive.setPower(power);
        backRightDrive.setPower(power);
        sleep(timeMs);
    }

    private void driveForward(double power, long timeMs) {
        frontLeftDrive.setPower(power);
        backLeftDrive.setPower(power);
        frontRightDrive.setPower(power);
        backRightDrive.setPower(power);
        sleep(timeMs);
    }

    private void stopMotors() {
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backLeftDrive.setPower(0);
        backRightDrive.setPower(0);
    }

    private void shootSequence(){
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
        intakeMotor.setPower(0);
        pusherMotor.setPower(0);
        pusherMotor.setPower(0);
    }
}
