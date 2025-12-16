package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private DcMotor leftShooter, rightShooter;

    public Shooter(HardwareMap hardwareMap) {
        // Initialize shooter motors
        leftShooter = hardwareMap.get(DcMotor.class, "leftShooter");
        rightShooter = hardwareMap.get(DcMotor.class, "rightShooter");

        // Set directions so they spin opposite when given same power
        leftShooter.setDirection(DcMotor.Direction.FORWARD);
        rightShooter.setDirection(DcMotor.Direction.REVERSE);

        // Optional: Let motors coast when power is 0
        leftShooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightShooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    // Method to start shooting at a given power
    public void shoot(double power) {
        leftShooter.setPower(power);
        rightShooter.setPower(power);
    }

    // Method to stop the shooter
    public void stop() {
        shoot(0);
    }
}
