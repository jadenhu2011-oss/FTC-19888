package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "TeleOp 2 Players")
public class TeleOpModeOther extends LinearOpMode {

    // Chassis motors
    private DcMotor frontLeftDrive;
    private DcMotor backLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backRightDrive;

    // Shooter & intake
    private DcMotor intakeMotor;
    private DcMotor shooter1;
    private DcMotor shooter2;
    private DcMotor ballPusher;
    private Servo ballStopper;

    // Constants
    private static final double MOTOR_SPEED = 1;  // Intake motor speed

    @Override
    public void runOpMode() {
        // --- Hardware mapping ---
        // Chassis
        frontLeftDrive  = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive   = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive  = hardwareMap.get(DcMotor.class, "back_right_drive");

        frontLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        backLeftDrive.setDirection(DcMotor.Direction.FORWARD);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);

        // Shooter + Intake
        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setDirection(DcMotor.Direction.FORWARD);

        shooter1 = hardwareMap.get(DcMotor.class, "shooterMotorLeft");
        shooter2 = hardwareMap.get(DcMotor.class, "shooterMotorRight");
        ballPusher = hardwareMap.get(DcMotor.class, "pusherMotor");

        ballStopper = hardwareMap.get(Servo.class, "stopperServo");

        telemetry.addLine("Ready to start TeleOp");
        telemetry.update();

        waitForStart();

        // Shooter variables
        double shootPower2 = 0.36;
        double shootPower = 0;
        boolean xToggle = false;
        boolean shootOn = false;
        boolean triggerIndicator = false;
        boolean bumperIndicator = false;

        // Main loop
        while (opModeIsActive()) {

            // ------------------------
            // PLAYER A: CHASSIS
            // ------------------------
            final double DEADBAND = 0.08;
            final double DRIVE_SCALE = 0.8;
            final double DECAY_RATE = 0.2;

            double y  = gamepad1.left_stick_y;
            double x  = -gamepad1.left_stick_x;
            double rx = 0.6 * gamepad1.right_stick_x;

            if (Math.abs(y) < DEADBAND) y = 0;
            if (Math.abs(x) < DEADBAND) x = 0;
            if (Math.abs(rx) < DEADBAND) rx = 0;

            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);
            double flPower = (y - x + rx) / denominator;
            double blPower = (y + x + rx) / denominator;
            double frPower = (y - x - rx) / denominator;
            double brPower = (y + x - rx) / denominator;

            if (y == 0 && x == 0 && rx == 0) {
                frontLeftDrive.setPower(frontLeftDrive.getPower() * DECAY_RATE);
                backLeftDrive.setPower(backLeftDrive.getPower() * DECAY_RATE);
                frontRightDrive.setPower(frontRightDrive.getPower() * DECAY_RATE);
                backRightDrive.setPower(backRightDrive.getPower() * DECAY_RATE);
            } else {
                frontLeftDrive.setPower(DRIVE_SCALE * flPower);
                backLeftDrive.setPower(DRIVE_SCALE * blPower);
                frontRightDrive.setPower(DRIVE_SCALE * frPower);
                backRightDrive.setPower(DRIVE_SCALE * brPower);
            }

            // ------------------------
            // PLAYER B: SHOOTERS + INTAKE
            // ------------------------
            double intakePower = 0;
            double pusherPower = 0;

            if (gamepad1.a) {
                pusherPower = -0.8;
                ballStopper.setPosition(0.61);
                sleep(150);
            } else if (gamepad1.b) {
                pusherPower = 0.8;
                ballStopper.setPosition(0.79);
            } else {
                pusherPower = 0;
                ballStopper.setPosition(0.79);
            }
            ballPusher.setPower(pusherPower);

            if (gamepad1.right_trigger > 0) {
                intakePower = MOTOR_SPEED;
                ballStopper.setPosition(0.61);
            } else if (gamepad1.right_bumper) {
                intakePower = -MOTOR_SPEED;
            } else {
                intakePower = 0;
            }
            intakeMotor.setPower(intakePower);

            // Shoot power adjustments
            if (!shootOn && gamepad1.y) {
                ballStopper.setPosition(0.79);
                shootPower = shootPower2*1.2;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
            } else if (gamepad1.x) {
                ballStopper.setPosition(0.79);
                shootPower = -shootPower2*1.07;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
                sleep(1200);
                pusherPower = -0.87;
                intakePower = MOTOR_SPEED;
                intakeMotor.setPower(intakePower);
                ballPusher.setPower(pusherPower);
                shootPower = -shootPower2*1.13;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
                sleep(150);
                intakeMotor.setPower(0);
                ballPusher.setPower(0);
                sleep(500);
                intakeMotor.setPower(intakePower);
                ballPusher.setPower(pusherPower);
                sleep(200);
                intakeMotor.setPower(0);
                ballPusher.setPower(0);
                shootPower = -shootPower2*1.08;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
                sleep(500);
                intakeMotor.setPower(intakePower);
                ballPusher.setPower(pusherPower);
                sleep(500);
                shooter1.setPower(0);
                shooter2.setPower(0);
                intakeMotor.setPower(0);
                ballPusher.setPower(0);
                pusherPower = 0;
            } else {
                shootPower = 0;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
            }

            if (gamepad1.left_bumper && bumperIndicator) {
                shootPower2 -= 0.01;
                bumperIndicator = false;
            } else if (!gamepad1.left_bumper) {
                bumperIndicator = true;
            }

            if (gamepad1.left_trigger > 0 && triggerIndicator) {
                shootPower2 += 0.01;
                triggerIndicator = false;
            } else if (gamepad1.left_trigger == 0) {
                triggerIndicator = true;
            }
            double setToggle = 0;
            if (gamepad1.b && gamepad1.y){
                setToggle = -setToggle;
            }
            if (setToggle == 1){
                ballStopper.setPosition(0.61);
            } else if (setToggle == -1) {
                ballStopper.setPosition(0.79);
            }
            // TELEMETRY
            telemetry.addData("Chassis", "y: %.2f, x: %.2f, rx: %.2f", y, x, rx);
            telemetry.addData("Shooter Power", shootPower);
            telemetry.addData("Shooter Base", shootPower2);
            telemetry.addData("Intake Power", intakePower);
            telemetry.addData("Pusher Power", pusherPower);
            telemetry.update();
        }
    }
}
