package frc.robot.commands.chute;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Chute;

public class ChuteRetract extends Command {
    private final Chute m_chute;
    
    public ChuteRetract(Chute chute){
        m_chute = chute;
        addRequirements(m_chute);
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
        m_chute.retract();
    }

    @Override
    public boolean isFinished(){
        return m_chute.isRetracted();
    }
}
