package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@TeleOp(name = "Shooter TeleOp")
public class TeleOpShooter extends OpMode {
    private Shooter shooter;

    @Override
    public void init() {
        shooter = new Shooter(hardwareMap);
        telemetry.addLine("Shooter ready!");
        telemetry.update();
    }

    @Override
    public void loop() {
        double power = 0;
        if (gamepad1.a) {
            power = 1.0;
            telemetry.addLine("A pressed");
        }
        if (gamepad1.x) {
            power = 0.75;
            telemetry.addLine("X pressed");
        }
        if (gamepad1.y) {
            power = 0.5;
            telemetry.addLine("Y pressed");
        }
        if (gamepad1.b) {
            power = 0.25;
            telemetry.addLine("B pressed");
        }

        if (power > 0) {
            shooter.shoot(power);
            telemetry.addLine("Shooter: ON (" + (int)(power*100) + "%)");
        } else {
            shooter.stop();
            telemetry.addLine("Shooter: OFF");
        }

        telemetry.update();
    }
}

