package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Manipulator;

public class PivotToPosition extends Command {
    private final Manipulator m_manipulator;
    private final double m_desiredAngle;

    /**
     * 
     * @param manipulator
     * @param desiredAngle
     */
    public PivotToPosition(Manipulator manipulator, double desiredAngle) { // To do add in the elevator subsystem for
                                                                           // running the execute function
        m_manipulator = manipulator;
        m_desiredAngle = desiredAngle;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        m_manipulator.pivotToPosition(m_desiredAngle);
    }

    @Override
    public boolean isFinished() {
        return m_manipulator.isAtDesiredAngle();
    }
}
