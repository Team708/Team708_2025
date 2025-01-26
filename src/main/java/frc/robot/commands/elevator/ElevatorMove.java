package frc.robot.commands.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;

public class ElevatorMove extends Command{
    
    private final Elevator m_elevator;
    private final double m_desiredPosition;

    public ElevatorMove(Elevator elevator, double wantedPos) {
        this.m_elevator = elevator;
        this.m_desiredPosition = wantedPos;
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
    public void end (boolean interrupted) {
        
    }

    @Override
    public boolean isFinished() {
        return m_elevator.endCheck(m_desiredPosition);
    }
}
