package frc.robot.commands.manual;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Manipulator;

public class ManualPivot extends Command{
    private final Manipulator m_manipulator;
    private final Supplier<Double> m_input;

    public ManualPivot (Manipulator manipulator, Supplier<Double> input){
        m_manipulator = manipulator;
        m_input = input;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize(){
            
    }

    @Override
    public void execute(){
        SmartDashboard.putNumber("m_input from manualpivot", m_input.get());
       if (m_input.get() <= 0.2 && m_input.get() >= -0.2) {
        m_manipulator.setMotor(0.0);
       }
       else if (m_input.get() > 0.2) {
        m_manipulator.setMotor(0.2);
       }
       else {
        m_manipulator.setMotor(-0.2);
       }
    }

    @Override
    public boolean isFinished(){
        return false;
    }

}
