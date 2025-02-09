package frc.robot.commands.groundIntake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.GroundIntake;
import frc.robot.subsystems.Manipulator;

public class GroundIntakeOn extends Command {
    private final GroundIntake m_groundIntake;
    private final Manipulator m_manipulator;

    public GroundIntakeOn(GroundIntake groundIntake, Manipulator manipulator) {
        m_groundIntake = groundIntake;
        m_manipulator = manipulator;
        addRequirements(m_groundIntake);
    }

    @Override
    public void initialize() {
        m_groundIntake.intakeAlgae();
    }

    @Override
    public void execute() {

    }

    @Override
    public boolean isFinished() {
        return m_manipulator.hasAlgae();
    }

    @Override
    public void end(boolean interrupted) {
        m_groundIntake.stopIntakeMotor();
    }
}
