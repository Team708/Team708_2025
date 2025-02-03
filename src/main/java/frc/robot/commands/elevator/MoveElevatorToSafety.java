package frc.robot.commands.elevator;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.subsystems.Elevator;

public class MoveElevatorToSafety extends Command {
    private Elevator m_elevator;

    public MoveElevatorToSafety(Elevator elevator){
        m_elevator = elevator;
        addRequirements(m_elevator);
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
        // Elevator should only perform this if it is not safe
        if (!m_elevator.isSafe()){
            m_elevator.moveToPosition(ElevatorConstants.kSafePosition);
        }
        // Elevator will continue following any preference setReference if it was already safe.
    }

    public boolean isFinished(){
        return (m_elevator.isSafe());
    }

}