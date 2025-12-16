package org.firstinspires.ftc.teamcode;

import android.util.Size;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.hardware.camera.BuiltinCameraDirection;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import java.util.ArrayList;
import java.util.List;

public class AprilTag_Detection {

    private static final boolean USE_WEBCAM = true;

    private AprilTagProcessor aprilTag;
    private VisionPortal visionPortal;
    private Telemetry telemetry;

    private List<AprilTagDetection> detectionTags = new ArrayList<>();

    public void init(HardwareMap hardwareMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        aprilTag = new AprilTagProcessor.Builder().build();

        VisionPortal.Builder builder = new VisionPortal.Builder();
        if (USE_WEBCAM) {
            builder.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
        } else {
            builder.setCamera(BuiltinCameraDirection.BACK);
        }

        builder.setCameraResolution(new Size(640, 480));
        builder.addProcessor(aprilTag);
        builder.enableLiveView(true); // shows camera on DS
        visionPortal = builder.build();
    }

    public void update() {
        detectionTags = aprilTag.getDetections();
    }

    public List<AprilTagDetection> getDetectionTags() {
        return detectionTags;
    }

    public AprilTagDetection getTagBySpecificId(int id) {
        for (AprilTagDetection tag : detectionTags) {
            if (tag.id == id) return tag;
        }
        return null;
    }

    public void printTelemetry() {
        telemetry.addData("# Tags Detected", detectionTags.size());
        for (AprilTagDetection det : detectionTags) {
            if (det.metadata != null) {
                telemetry.addLine(String.format("ID %d: %s", det.id, det.metadata.name));
                telemetry.addLine(String.format("XYZ: %.1f %.1f %.1f", det.ftcPose.x, det.ftcPose.y, det.ftcPose.z));
                telemetry.addLine(String.format("PRY: %.1f %.1f %.1f", det.ftcPose.pitch, det.ftcPose.roll, det.ftcPose.yaw));
                telemetry.addLine(String.format("RBE: %.1f %.1f %.1f", det.ftcPose.range, det.ftcPose.bearing, det.ftcPose.elevation));
            } else {
                telemetry.addLine(String.format("ID %d: Unknown", det.id));
                telemetry.addLine(String.format("Center: %.0f %.0f", det.center.x, det.center.y));
            }
        }
        telemetry.update();
    }
}
