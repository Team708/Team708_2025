package frc.robot.commands.chute;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Chute;

public class ChuteExtend extends Command {
    private final Chute m_chute;

    public void Chute(Chute chute){
        m_chute = chute;
        addRequirements(m_chute);
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
        Chute.extend();
    }

    @Override
    public boolean isFinished(){
        return true;
    }
}
