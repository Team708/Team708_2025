package frc.robot.commands.climber;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;

public class ClimberZeroPosition extends Command{
    private final Climber m_climber;

    public ClimberZeroPosition(Climber climber) {
        m_climber = climber;
        addRequirements(m_climber);
    }

    public void initialize() {
        m_climber.retractSlowly();
    }

    public void execute() {
        
    }

    public boolean isFinished() {
        return m_climber.isRetracted();
    }
}
