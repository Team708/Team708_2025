package frc.robot.commands.climber;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;

public class ManualClimberExtend extends Command{
    private final Climber m_climber;

    public ManualClimberExtend(Climber climber) {
        m_climber = climber;
        addRequirements(m_climber);
    }

    public void initialize() {
        m_climber.extend();
    }

    public void execute() {
    
    }

    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted){
        m_climber.stopMotor();
    }
}
