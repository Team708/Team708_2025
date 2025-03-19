package frc.robot.commands.drive;

import java.util.function.Supplier;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;
import frc.utils.FMSData;
import frc.robot.Constants.DriveConstants;

public class DriveWhileCentering extends Command {
    private final Drivetrain m_drivetrain;
    private Pose2d m_targetPose;
    private double m_dx;
    private double m_dy;
    private final Supplier<Double> m_xSpeed;
    private final Supplier<Double> m_ySpeed;

    public DriveWhileCentering(Drivetrain drivetrain, Supplier<Double> xSpeed, Supplier<Double> ySpeed) {
        m_drivetrain = drivetrain;
        m_xSpeed = xSpeed;
        m_ySpeed = ySpeed;
        addRequirements(drivetrain);
    }

    @Override
    public void initialize() {
        if (FMSData.allianceIsRed()) {
            m_targetPose = DriveConstants.kRedReefPosition;
        } 
        else {
            m_targetPose = DriveConstants.kBlueReefPosition;
        }
    }

    @Override
    public void execute() {
        m_dx = m_targetPose.getX() - m_drivetrain.getPose().getX();
        m_dy = m_targetPose.getY() - m_drivetrain.getPose().getY();
        double currentAngle = m_drivetrain.getPose().getRotation().getDegrees();
        double targetAngle = Math.atan2(m_dy, m_dx);
        double angleDiff =  (((targetAngle - currentAngle + 180) % 360 + 360) % 360 - 180) / 180.0;
        if (Math.abs(angleDiff) <= .15) {
            angleDiff = 0;
        }
        // SmartDashboard.putNumber("anglediff jd", angleDiff);

        m_drivetrain.drive(m_xSpeed.get(), m_ySpeed.get(), angleDiff, m_drivetrain.getFieldRelative());
    }

    @Override
    public boolean isFinished() {
        return false;
    }

}
