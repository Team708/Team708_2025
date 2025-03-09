package frc.robot.commands.drive;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;

public class TurnToDegrees extends Command{
    private final Drivetrain m_drivetrain;
    private final double m_angle;
    private double m_speed;
    private double m_initialAngle;
    /**
     * 
     * @param drivetrain
     * @param speed Absolute power to your motor
     * @param angle CW is -, CCW is +
     * 
     */
    public TurnToDegrees(Drivetrain drivetrain, double speed, double angle) {
        m_drivetrain = drivetrain;
        m_angle = angle;
        m_speed = speed;
        addRequirements(m_drivetrain);
    }

    @Override
    public void initialize() {
        m_initialAngle = m_drivetrain.getAngle();
        if(m_angle < 0) {
            m_speed = -m_speed;
        }
    }

    @Override
    public void execute() {
        m_drivetrain.drive(0, 0, m_speed, false);
    }

    @Override
    public boolean isFinished() {
        double m_dAngle = m_drivetrain.getAngle() - m_initialAngle;

        if(m_angle < 0) {
            return m_dAngle > -m_angle;
        }
        else {
            return m_dAngle < -m_angle;
        }

    }

   @Override
    public void end(boolean interrupted) {
        m_drivetrain.drive(0.0, 0.0, 0.0, true);
    }
}
