package frc.robot.commands.drive;

import java.util.function.Supplier;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;
import frc.utils.FMSData;
import frc.robot.Constants.DriveConstants;

public class DriveWhileCentering extends Command {
    private final Drivetrain m_drivetrain;
    private final PIDController m_pidController;
    private Pose2d m_targetPose;
    private double m_rotateSpeed;
    private double m_dx;
    private double m_dy;
    private final Supplier<Double> m_xSpeed;
    private final Supplier<Double> m_ySpeed;
    private Rotation2d m_robotToTarget;

    public DriveWhileCentering(Drivetrain drivetrain, Supplier<Double> xSpeed, Supplier<Double> ySpeed) {
        m_drivetrain = drivetrain;
        m_pidController = new PIDController(
                DriveConstants.kCenteringP,
                DriveConstants.kCenteringI,
                DriveConstants.kCenteringD)
                ;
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
        m_robotToTarget = new Rotation2d(m_dx, m_dy);
        SmartDashboard.putNumber("Angle to Face Target", m_robotToTarget.getDegrees());
        SmartDashboard.putNumber("Angle of Robot Pose", m_drivetrain.getPose().getRotation().getDegrees());
        SmartDashboard.putNumber("Auto Rotate Speed", autoRotateSpeed());
        m_drivetrain.drive(m_xSpeed.get(), m_ySpeed.get(), 0, true);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    private double autoRotateSpeed() {
        return Math.atan2(m_dx, m_dy)/ Math.PI;
    }

    

}
