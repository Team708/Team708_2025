package frc.robot.commands.manual;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;

public class ManualMoveElevator extends Command{
    private final Elevator m_elevator;
    private final Supplier<Double> m_input;

    public ManualMoveElevator(Elevator elevator, Supplier<Double> input){
        m_elevator = elevator;
        m_input = input;
        addRequirements(m_elevator);
    }

    @Override
    public void initialize(){
            
    }

    @Override
    public void execute(){
        m_elevator.moveToPosition(m_elevator.getCurrentPosition() + (m_input.get() * 2));
    }

    @Override
    public boolean isFinished(){
        return false;
    }

}
