package frc.robot.commands.drive;


import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.commands.PathfindThenFollowPath;
import com.pathplanner.lib.commands.PathfindingCommand;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.PathFindingConstants;
import frc.robot.subsystems.Vision;
import frc.robot.subsystems.drive.Drivetrain;

public class SnapToReef extends Command {
    private Drivetrain m_drivetrain;
    private Vision m_vision;
    private int m_targetID;
    private int m_leftOrRight;

    public SnapToReef(Drivetrain drivetrain, Vision vision, int leftOrRight) {
        m_drivetrain = drivetrain;
        m_vision = vision;
        m_targetID = m_vision.getTargetedAprilTagID();
        m_leftOrRight = leftOrRight;
    }

    @Override
    public void initialize() {
        Pose2d targetPose;
        if (m_targetID == -1) {
            return;
        }
        if (m_leftOrRight == PathFindingConstants.kLeft) {
            targetPose = PathFindingConstants.kLeftReefMap.get(m_targetID);
        }
        else {
            targetPose = PathFindingConstants.kRightReefMap.get(m_targetID);
        }
        Command pathfindingCommand = AutoBuilder.pathfindToPose(
            targetPose,
            PathFindingConstants.constraints,
            0.0 // Goal end velocity in meters/sec
        );
        pathfindingCommand.schedule();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
