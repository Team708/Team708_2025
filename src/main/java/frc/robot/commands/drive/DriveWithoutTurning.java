package frc.robot.commands.drive;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;

public class DriveWithoutTurning extends Command{
    private final Drivetrain m_drivetrain;
    private double m_speed;
    private double m_direction;
    private double m_distance;

    private Pose2d m_initialPose;
    private Rotation2d m_rotation2d;

    private double m_x;
    private double m_y;
    private double m_dr;

    private boolean m_close;

    public DriveWithoutTurning(Drivetrain drivetrain, double speed, double direction, double distance) {
        m_drivetrain = drivetrain;
        addRequirements(m_drivetrain);

        m_speed = speed;
        m_direction = direction;
        m_distance = distance;
        m_close = false;
        m_rotation2d = Rotation2d.fromDegrees(m_direction);
    }

    @Override
    public void initialize() {
        m_initialPose = m_drivetrain.getPose();
        m_x = m_speed * m_rotation2d.getCos();
        m_y = m_speed * m_rotation2d.getSin();

        SmartDashboard.putNumber("Auto X speed", m_x);
        SmartDashboard.putNumber("Auto Y speed", m_y);
    }

    @Override
    public void execute() {
        // m_drivetrain.drive(m_x, m_y, 0.0, true);
        m_drivetrain.drive(m_x, m_y, 0.0, false);
    }

    @Override
    public boolean isFinished() {
        double m_dx = m_drivetrain.getPose().getX() - m_initialPose.getX();
        double m_dy = m_drivetrain.getPose().getY() - m_initialPose.getY();
        m_dr = m_distance - Math.sqrt(
                                Math.pow(m_dx, 2) + 
                                Math.pow(m_dy, 2));
        if ((Math.floor(Math.abs(m_dr)) <= 1) && !m_close ){
            m_close = true;
        }

        return (m_close && (Math.abs(m_dr) < 0.1));
    }

    @Override
    public void end(boolean interrupted) {
        m_drivetrain.drive(0.0, 0.0, 0.0, true);
    }
}
