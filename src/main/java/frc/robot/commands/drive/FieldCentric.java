package frc.robot.commands.drive;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;

public class FieldCentric extends Command {

    Drivetrain m_drivetrain;
    public FieldCentric(Drivetrain drivetrain) {
        m_drivetrain = drivetrain;
    }

    @Override
    public void initialize() {
        m_drivetrain.fieldCentric(false);
    }

    @Override
    public void execute() {

    }

    @Override
    public void end(boolean interrupted) {
        m_drivetrain.fieldCentric(true);
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
