package frc.robot.commands.chute;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Chute;

public class ChuteStop extends Command {
    private final Chute m_chute;
   
    public ChuteStop(Chute chute){
        m_chute = chute;
        addRequirements(m_chute);
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
        m_chute.stopMotor();
    }

    @Override
    public boolean isFinished(){
        return true;
    }
}
