package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class PivotToPosition extends Command {
    private final Manipulator m_manipulator;
    private final Elevator m_elevator;
    private final double m_desiredPosition;

    /**
     * 
     * @param manipulator Subsystem being controlled.
     * @param elevator Required to check danger zones on elevator. Used for logic.
     * @param desiredPosition Sets position for the manipulator
     */
    public PivotToPosition(Manipulator manipulator, Elevator elevator, double desiredPosition) {
        m_manipulator = manipulator;
        m_elevator = elevator;
        m_desiredPosition = desiredPosition;
        addRequirements(m_manipulator, m_elevator);
    }

    @Override
    public void initialize() {
        if (m_desiredPosition == ManipulatorConstants.kAlgae || m_desiredPosition == ManipulatorConstants.kAlgaeBarge) {
            m_manipulator.setIsCoralMode(false);
        }
        else {
            m_manipulator.setIsCoralMode(true);
        }
    }

    @Override
    public void execute() {
        if (m_elevator.isSafe()){
            m_manipulator.pivotToPosition(m_desiredPosition);
        }
        else{
            m_manipulator.stopPivot();
        }
    }

    @Override
    public boolean isFinished() {
        return m_manipulator.isAtDesiredAngle();
    }
}
