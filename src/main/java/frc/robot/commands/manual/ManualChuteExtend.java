package frc.robot.commands.manual;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Chute;

public class ManualChuteExtend extends Command{
    private final Chute m_chute;
   
    public ManualChuteExtend(Chute chute){
        m_chute = chute;
        addRequirements(m_chute);
    }

    @Override
    public void initialize(){
        m_chute.manualExtend();
    }

    @Override
    public void execute(){
        
    }

    @Override
    public boolean isFinished(){
        return false;
    }

    @Override
    public void end(boolean interrupted){
        m_chute.stopMotor();;
    }
}
