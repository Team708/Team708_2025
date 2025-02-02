package frc.robot.commands.groundIntake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.GroundIntake;

public class GroundIntakeAlgae extends Command {
    private final GroundIntake m_groundIntake;

    public GroundIntakeAlgae(GroundIntake groundIntake) {
        m_groundIntake = groundIntake;
        addRequirements(m_groundIntake);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        m_groundIntake.intakeAlgae();
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        m_groundIntake.stopIntakeMotor();
    }
}
