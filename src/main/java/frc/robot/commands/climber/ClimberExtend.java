package frc.robot.commands.climber;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;

public class ClimberExtend extends Command {
    private final Climber m_climber;

    public ClimberExtend(Climber climber) {
        m_climber = climber;
        addRequirements(m_climber);
    }

    public void initialize() {

    }

    public void execute() {
        m_climber.extend();
    }

    public boolean isFinished() {
        return m_climber.isExtended();
    }

    @Override
    public void end(boolean interrupted) {
        m_climber.stopMotor();
    }
}
