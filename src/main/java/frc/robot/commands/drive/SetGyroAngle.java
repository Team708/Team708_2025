package frc.robot.commands.drive;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.subsystems.drive.Drivetrain;

public class SetGyroAngle extends InstantCommand {
    private Drivetrain m_drivetrain;
    private double m_angle;

    public SetGyroAngle(Drivetrain drivetrain, double angle) {
        m_drivetrain = drivetrain;
        m_angle = angle;
    }

    @Override
    public void initialize() {
        m_drivetrain.setGyro(m_angle);
    }
}
