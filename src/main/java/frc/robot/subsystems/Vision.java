package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.VisionConstants;
import frc.utils.FMSData;
import frc.utils.LimelightHelpers;

public class Vision extends SubsystemBase {
    public Vision() {

    }

    public Pose2d getEstimatedPose() {
        double[] botpose;
        if (FMSData.allianceIsRed()) {
            botpose = LimelightHelpers.getBotPose_wpiRed(VisionConstants.kLimelightName);
        }
        else {
            botpose = LimelightHelpers.getBotPose_wpiBlue(VisionConstants.kLimelightName);
        }

        if (botpose.length < 6) {
            return new Pose2d(); // Return an empty pose if invalid
        }

        return new Pose2d(
            botpose[0],  // X position in meters
            botpose[1],  // Y position in meters
            Rotation2d.fromDegrees(botpose[5]) // Heading in degrees
        );
    }

    /** Returns the currently targeted AprilTag ID (-1 if no valid target) */
    public int getTargetedAprilTagID() {
        return (int) LimelightHelpers.getFiducialID(VisionConstants.kLimelightName);
    }

    /** Checks if the Limelight sees an AprilTag */
    public boolean hasValidTarget() {
        return LimelightHelpers.getTV(VisionConstants.kLimelightName); // True if a valid target is detected
    }
}
