package frc.robot.commands.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.subsystems.Elevator;

public class MoveElevator extends Command {

    private final Elevator m_elevator;
    private final double m_desiredPosition;

    public MoveElevator(Elevator elevator, double desiredPosition) {
        this.m_elevator = elevator;
        this.m_desiredPosition = desiredPosition;
        addRequirements(m_elevator);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        m_elevator.moveToPosition(m_desiredPosition);
    }

    @Override
    public void end(boolean interrupted) {
        if(m_desiredPosition == 0) {
            m_elevator.setMotor(ElevatorConstants.kElevatorZeroingSpeed);
        }
    }

    @Override
    public boolean isFinished() {
        return m_elevator.endCheck(m_desiredPosition);
    }
}
