package frc.robot.commands.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;

public class ElevatorMove extends Command{
    
    private final Elevator m_elevator;
    private final double m_wantedPos;

    public ElevatorMove(Elevator elevator, double wantedPos) {
        this.m_elevator = elevator;
        this.m_wantedPos = wantedPos;
        addRequirements(m_elevator);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        m_elevator.moveToPos(m_wantedPos);
    }

    @Override
    public void end (boolean interrupted) {
        
    }

    @Override
    public boolean isFinished() {
        return m_elevator.endCheck(m_wantedPos);
    }
}
