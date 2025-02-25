package frc.robot.commands.drive;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;

public class DriveToDistance extends Command{
    private final Drivetrain m_drivetrain;
    private double m_driveSpeed = 0;
    private double m_direction = 0;
    private double m_distance = 0;
    
    private double m_rotateSpeed = 0;
    private double m_angle = 0;
    private double m_initialAngle = 0;

    private Pose2d m_initialPose;
    private Rotation2d m_rotation2d;

    private double m_xSpeed = 0;
    private double m_ySpeed = 0;
    private double m_dx = 0;
    private double m_dy = 0;

    public DriveToDistance(Drivetrain drivetrain, double driveSpeed, double direction, double distance) {
        m_drivetrain = drivetrain;
        addRequirements(m_drivetrain);

        m_driveSpeed = driveSpeed;
        m_direction = direction;
        m_distance = distance;

        m_rotateSpeed = 0;
        m_angle = 0;

        m_rotation2d = Rotation2d.fromDegrees(m_direction);
    }

    public DriveToDistance(Drivetrain drivetrain, double driveSpeed, double direction, double distance,
                            double rotateSpeed, double angle) {
        m_drivetrain = drivetrain;
        addRequirements(m_drivetrain);

        m_driveSpeed = driveSpeed;
        m_direction = direction;
        m_distance = distance;

        m_rotateSpeed = rotateSpeed;
        m_angle = angle;

        m_rotation2d = Rotation2d.fromDegrees(m_direction);
    }

    @Override
    public void initialize() {
        m_initialPose = m_drivetrain.getPose();
        m_initialAngle = -m_drivetrain.getAngle();

        m_xSpeed = m_driveSpeed * m_rotation2d.getCos();
        m_ySpeed = m_driveSpeed * m_rotation2d.getSin();

        if(m_angle < 0) {
            m_rotateSpeed = -m_rotateSpeed;
        }
    }
    

    @Override
    public void execute() {
        SmartDashboard.putBoolean("Auto At Distance", atDistance());
        if(atDistance()) {
            m_xSpeed = 0;
            m_ySpeed = 0;
        }
        SmartDashboard.putBoolean("Auto At Rotation", atRotation());
        if(atRotation()) {
            m_rotateSpeed = 0;
        }
        m_drivetrain.drive(m_xSpeed, m_ySpeed, m_rotateSpeed, true);
    }

    @Override
    public boolean isFinished() {
        return (atDistance() && atRotation());
    }

    @Override
    public void end(boolean interrupted) {
        m_drivetrain.drive(0, 0, 0, true);
    }

    private double distanceTraveled() {
        SmartDashboard.putNumber("Distance Traveled", distanceTraveled());
        m_dx = m_drivetrain.getPose().getX() - m_initialPose.getX();
        m_dy = m_drivetrain.getPose().getY() - m_initialPose.getY();

        return Math.sqrt(
                    Math.pow(m_dx, 2) + 
                    Math.pow(m_dy, 2));
    }

    private double angleRotated() {
        SmartDashboard.putNumber("Angle Rotated", angleRotated());
        return -m_drivetrain.getAngle() - m_initialAngle;
    }

    private boolean atDistance() {
        return distanceTraveled() > m_distance;
    }

    private boolean atRotation() {
        return Math.abs(angleRotated()) > Math.abs(m_angle);
    }
}
