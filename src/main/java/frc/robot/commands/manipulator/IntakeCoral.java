package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Manipulator;

public class IntakeCoral extends Command {
    private final Manipulator m_manipulator;
    
    public IntakeCoral(Manipulator manipulator){
        m_manipulator = manipulator;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize(){

    }

    @Override
    public void execute(){
        m_manipulator.runGamePiece();
    }

    @Override
    public boolean isFinished(){
        return m_manipulator.hasCoral();
    }

    @Override
    public void end(boolean interrupted){
        m_manipulator.stopGamePiece();
    }

}
