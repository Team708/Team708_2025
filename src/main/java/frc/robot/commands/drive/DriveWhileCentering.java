package frc.robot.commands.drive;

import java.util.function.Supplier;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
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
    private final PIDController m_pidController;

    public DriveWhileCentering(Drivetrain drivetrain, Supplier<Double> xSpeed, Supplier<Double> ySpeed) {
        m_drivetrain = drivetrain;
        m_xSpeed = xSpeed;
        m_ySpeed = ySpeed;
        m_pidController = new PIDController(5, 0, 0);
        m_pidController.enableContinuousInput(-180,180);
        //m_pidController.setTolerance(2);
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
        double targetAngle = Math.toDegrees(Math.atan2(m_dy, m_dx));
        double rotationSpeed = m_pidController.calculate(currentAngle,targetAngle);
        // SmartDashboard.putNumber("Angle", currentAngle);
        // SmartDashboard.putNumber("Target Angle", targetAngle);
        double scaledSpeed = MathUtil.clamp(rotationSpeed / 180.0, -1.0, 1.0);
        // SmartDashboard.putNumber("Scaled DWC", scaledSpeed);

        m_drivetrain.drive(m_xSpeed.get(), m_ySpeed.get(), scaledSpeed, m_drivetrain.getFieldRelative());
    }

    @Override
    public boolean isFinished() {
        return false;
    }

}
