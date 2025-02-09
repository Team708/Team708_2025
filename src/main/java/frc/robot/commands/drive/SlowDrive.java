package frc.robot.commands.drive;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;

public class SlowDrive extends Command {

    Drivetrain m_drivetrain;
    public SlowDrive(Drivetrain drivetrain) {
        m_drivetrain = drivetrain;
    }

    @Override
    public void initialize() {
        m_drivetrain.setSpeedSlow();
    }

    @Override
    public void execute() {

    }

    @Override
    public void end(boolean interrupted) {
        m_drivetrain.setSpeedFast();
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
