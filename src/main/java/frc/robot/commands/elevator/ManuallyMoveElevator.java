package frc.robot.commands.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.OI;
import frc.robot.subsystems.Elevator;

public class ManuallyMoveElevator extends Command{
    private final Elevator m_elevator;

    public ManuallyMoveElevator(Elevator elevator){
        m_elevator = elevator;
        addRequirements(m_elevator);
    }

    @Override
    public void initialize(){
            
    }

    @Override
    public void execute(){
        m_elevator.moveToPosition(m_elevator.getCurrentPosition() + (OI.getTestLeftY() * 100));
    }

    @Override
    public boolean isFinished(){
        return false;
    }

}
