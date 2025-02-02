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
        m_climber.retract();
    }

    public boolean isFinished() {
        return m_climber.isRetracted();
    }

    @Override
    public void end(boolean interrupted){
        m_climber.stopMotor();
    }
}

