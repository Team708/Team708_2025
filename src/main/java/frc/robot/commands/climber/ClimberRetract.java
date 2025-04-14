package frc.robot.commands.climber;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;

public class ClimberRetract extends Command {
    private final Climber m_climber;

    public ClimberRetract(Climber climber) {
        m_climber = climber;
        addRequirements(m_climber);
    }

    public void initialize() {

    }

    public void execute() {
        if (m_climber.isEngaged()) {
            m_climber.setIsClimbing();
            m_climber.retract();
        }
    }

    public boolean isFinished() {
        if (m_climber.isRetracted()){

            m_climber.servoBrake();
            m_climber.setDoneClimbing();
            return true;
        } else {
            return false;
        }
    }
}
