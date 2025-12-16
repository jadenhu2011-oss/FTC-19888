package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import java.util.List;

@TeleOp(name = "TeleOp 2 Players")
public class TeleOpModeJaden extends LinearOpMode {

    private DcMotor frontLeftDrive, backLeftDrive, frontRightDrive, backRightDrive;
    private DcMotor intakeMotor, shooter1, shooter2, ballPusher;
    private Servo ballStopper;

    private static final double MOTOR_SPEED = 1;
    private AprilTag_Detection aprilTag = new AprilTag_Detection();

    @Override
    public void runOpMode() {

        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");

        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        shooter1 = hardwareMap.get(DcMotor.class, "shooterMotorLeft");
        shooter2 = hardwareMap.get(DcMotor.class, "shooterMotorRight");
        ballPusher = hardwareMap.get(DcMotor.class, "pusherMotor");
        ballStopper = hardwareMap.get(Servo.class, "stopperServo");

        aprilTag.init(hardwareMap, telemetry);

        telemetry.addLine("Ready to start TeleOp");
        telemetry.update();
        waitForStart();

        double shootPower2 = 0.36;
        double shootPower = 0;

        while (opModeIsActive()) {

            // ---- DRIVE CODE (unchanged) ---- //

            double y = gamepad1.left_stick_y;
            double x = -gamepad1.left_stick_x;
            double rx = -0.6 * gamepad1.right_stick_x;

            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.0);
            frontLeftDrive.setPower((y - x + rx) / denominator * 0.8);
            backLeftDrive.setPower((y + x + rx) / denominator * 0.8);
            frontRightDrive.setPower((y - x - rx) / denominator * 0.8);
            backRightDrive.setPower((y + x - rx) / denominator * 0.8);

            // ---- INTAKE + PUSHER ---- //

            double intakePower = 0;
            double pusherPower = 0;
            if (gamepad1.right_trigger > 0) {
                intakePower = MOTOR_SPEED;
                ballStopper.setPosition(0.61);
            } else if (gamepad1.right_bumper) {
                intakePower = -MOTOR_SPEED;
            }
            intakeMotor.setPower(intakePower);

            if (gamepad1.a) {
                pusherPower = -0.8;
                ballStopper.setPosition(0.61);
            } else if (gamepad1.b) {
                pusherPower = 0.8;
                ballStopper.setPosition(0.79);
            }
            ballPusher.setPower(pusherPower);

            // ---- SHOOTER ---- //

            if (gamepad1.y) {
                ballStopper.setPosition(0.79);
                shootPower = shootPower2 * 1.2;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
            }

            // ---- AUTO-AIM + SHOOT ---- //
            else if (gamepad1.x) {

                aprilTag.update(); // update camera

                // Print full telemetry
                aprilTag.printTelemetry();

                AprilTagDetection target20 = aprilTag.getTagBySpecificId(20);
                AprilTagDetection target24 = aprilTag.getTagBySpecificId(24);

                // Auto-aim for target20
                if (target20 != null) autoAim(target20);
                else if (target24 != null) autoAim(target24);

                // Shooting sequence
                ballStopper.setPosition(0.79);
                shootPower = -shootPower2 * 1.07;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
                sleep(1200);

                pusherPower = -0.87;
                intakePower = MOTOR_SPEED;
                intakeMotor.setPower(intakePower);
                ballPusher.setPower(pusherPower);

                shootPower = -shootPower2 * 1.13;
                shooter1.setPower(shootPower);
                shooter2.setPower(-shootPower);
                sleep(200);

                intakeMotor.setPower(0);
                ballPusher.setPower(0);

                telemetry.addData("Shooter", shootPower);
                telemetry.update();
            }
        }
    }

    private void autoAim(AprilTagDetection target) {
        double targetMin = -1;
        double targetMax = 1;
        double lastYaw = target.ftcPose.yaw;

        while (opModeIsActive()) {
            aprilTag.update();
            AprilTagDetection tag = aprilTag.getTagBySpecificId(target.id);
            if (tag != null) lastYaw = tag.ftcPose.yaw;

            double yaw = lastYaw;
            if (yaw >= targetMin && yaw <= targetMax) {
                frontLeftDrive.setPower(0);
                backLeftDrive.setPower(0);
                frontRightDrive.setPower(0);
                backRightDrive.setPower(0);
                break;
            }

            double rotateSpeed = 0.4;
            if (yaw > targetMax) {
                frontLeftDrive.setPower(rotateSpeed);
                backLeftDrive.setPower(rotateSpeed);
                frontRightDrive.setPower(-rotateSpeed);
                backRightDrive.setPower(-rotateSpeed);
            } else if (yaw < targetMin) {
                frontLeftDrive.setPower(-rotateSpeed);
                backLeftDrive.setPower(-rotateSpeed);
                frontRightDrive.setPower(rotateSpeed);
                backRightDrive.setPower(rotateSpeed);
            }
            sleep(25);
        }
    }
}
