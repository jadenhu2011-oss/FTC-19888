package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name="Mecanum Drive", group="Linear OpMode")
public class MecanumDrive19888 extends LinearOpMode {

    private DcMotor frontLeftDrive;
    private DcMotor backLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backRightDrive;

    @Override
    public void runOpMode() {

        frontLeftDrive  = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive   = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive  = hardwareMap.get(DcMotor.class, "back_right_drive");

        // Reverse the right side so all wheels push forward correctly
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addLine("Status: Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double y  = -gamepad1.left_stick_y; // forward/back
            double x  =  gamepad1.left_stick_x; // strafe
            double rx =  gamepad1.right_stick_x; // rotation

            // Normalization to keep values between -1 and 1
            double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);

            double flPower = (y + x + rx) / denominator;
            double blPower = (y - x + rx) / denominator;
            double frPower = (y - x - rx) / denominator;
            double brPower = (y + x - rx) / denominator;

            frontLeftDrive.setPower(0.45 * flPower);
            backLeftDrive.setPower(0.45 * -blPower);
            frontRightDrive.setPower(0.45 * frPower);
            backRightDrive.setPower(0.45 * -brPower);

            telemetry.addData("FL", flPower);
            telemetry.addData("BL", blPower);
            telemetry.addData("FR", frPower);
            telemetry.addData("BR", brPower);
            telemetry.update();
        }
    }
}
