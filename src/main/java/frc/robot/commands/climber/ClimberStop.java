package frc.robot.commands.climber;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;

public class ClimberStop extends Command {
    private final Climber m_climber;

    public ClimberStop(Climber climber) {
        m_climber = climber;
        addRequirements(m_climber);
    }

    public void initialize() {

    }

    public void execute() {
        m_climber.stopMotor();
    }

    public boolean isFinished() {
        return true;
    }
}
