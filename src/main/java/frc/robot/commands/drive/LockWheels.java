package frc.robot.commands.drive;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;

public class LockWheels extends Command {
    private final Drivetrain m_drivetrain;

    public LockWheels(Drivetrain drivetrain) {
        this.m_drivetrain = drivetrain;
        addRequirements(m_drivetrain);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        m_drivetrain.lockWheels();
    }

    @Override
    public void end (boolean interrupted) {

    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
