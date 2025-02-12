package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Manipulator;

public class ManualPivot extends Command{
    private final Manipulator m_manipulator;
    private final double m_input;

    public ManualPivot (Manipulator manipulator, double input){
        m_manipulator = manipulator;
        m_input = input;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize(){
            
    }

    @Override
    public void execute(){
        m_manipulator.pivotToPosition(m_manipulator.getPivotPosition() + (m_input * 100));
    }

    @Override
    public boolean isFinished(){
        return false;
    }

}
