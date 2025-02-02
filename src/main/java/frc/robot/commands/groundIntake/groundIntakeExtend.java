package frc.robot.commands.groundIntake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.GroundIntake;

public class groundIntakeExtend extends Command {
    private final GroundIntake m_groundIntake;
    private final Elevator m_elevator;
    
    public groundIntakeExtend(GroundIntake groundIntake, Elevator elevator){
        m_groundIntake = groundIntake;
        m_elevator = elevator;

        addRequirements(m_groundIntake, m_elevator);
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
        if (m_elevator.isSafe()){
            m_groundIntake.extend();
        }
        else {
            m_groundIntake.stopMotor();
        }
    }

    @Override
    public boolean isFinished(){
        return m_groundIntake.isExtended();
    }
}