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
    private double m_targetRotation;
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
        SmartDashboard.putNumber("dx", m_dx);
        SmartDashboard.putNumber("dy", m_dy);
        m_dx = m_targetPose.getX() - m_drivetrain.getPose().getX();
        m_dy = m_targetPose.getY() - m_drivetrain.getPose().getY();
        m_robotToTarget = new Rotation2d(m_dx, m_dy);
        SmartDashboard.putNumber("Calculate Measurement", m_drivetrain.getPose().getRotation().getRadians());
        SmartDashboard.putNumber("Calculate Setpoint",  m_robotToTarget.getRadians());
        m_targetRotation =  m_pidController.calculate(m_drivetrain.getPose().getRotation().getDegrees(), m_robotToTarget.getDegrees());
        SmartDashboard.putNumber("Auto Rotate Target", m_targetRotation);
        m_drivetrain.drive(m_xSpeed.get(), m_ySpeed.get(), m_targetRotation, true);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

}
