package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.subsystems.Manipulator;

public class PivotToPosition extends Command {
    private final Manipulator m_manipulator;
    private final double m_desiredPosition;

    /**
     * 
     * @param manipulator Subsystem being controlled.
     * @param elevator Required to check danger zones on elevator. Used for logic.
     * @param desiredPosition Sets position for the manipulator
     */
    public PivotToPosition(Manipulator manipulator, double desiredPosition) {
        m_manipulator = manipulator;
        m_desiredPosition = desiredPosition;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        m_manipulator.pivotToPosition(m_desiredPosition);
    }

    @Override
    public boolean isFinished() {
        return m_manipulator.isAtDesiredAngle();
    }

    @Override
    public void end(boolean interrupted) {
        if (compareDouble(m_desiredPosition, ManipulatorConstants.kAlgae) || compareDouble(m_desiredPosition, ManipulatorConstants.kAlgaeBarge)) {
            m_manipulator.setIsCoralMode(false);
            // System.out.println("Going to algae mode");
        }
        else if (compareDouble(m_desiredPosition, ManipulatorConstants.kCoral) || compareDouble(m_desiredPosition, ManipulatorConstants.kCoralL4)) {
            m_manipulator.setIsCoralMode(true);
            // System.out.println("Going to coral mode");
        }

        if(m_desiredPosition == 0) {
            m_manipulator.setMotor(ManipulatorConstants.kPivotZeroingSpeed);
        }
    }

    public boolean compareDouble(double a, double b) {
        double epsilon = 1e-10;
        
        if (Math.abs(a - b) < epsilon) {
            return true;
        } else {
            return false;
        }
    }
}
