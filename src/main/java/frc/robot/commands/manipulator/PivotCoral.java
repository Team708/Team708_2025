package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.subsystems.Manipulator;

public class PivotCoral extends Command {
    private final Manipulator m_manipulator;
    private final double m_desiredPosition;

    /**
     * 
     * @param manipulator Subsystem being controlled.
     * @param elevator Required to check danger zones on elevator. Used for logic.
     * @param desiredPosition Sets position for the manipulator
     */
    public PivotCoral(Manipulator manipulator, double desiredPosition) {
        m_manipulator = manipulator;
        m_desiredPosition = desiredPosition;
        addRequirements(m_manipulator);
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
        SmartDashboard.putNumber("Desired Position", m_desiredPosition);
        m_manipulator.pivotToPosition(m_desiredPosition);
    }

    @Override
    public boolean isFinished() {
        SmartDashboard.putBoolean("Pivot At Position", m_manipulator.isAtDesiredAngle());
        return m_manipulator.isAtDesiredAngle();
    }

    @Override
    public void end(boolean interrupted) {
        if(m_desiredPosition == 0) {
            m_manipulator.setMotor(ManipulatorConstants.kPivotZeroingSpeed);
        }
    }
}
