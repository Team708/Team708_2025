package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.climber.ClimberRetract;
import frc.robot.subsystems.Chute;
import frc.robot.subsystems.Climber;

public class Climb extends SequentialCommandGroup {
    public Climb(Climber climber, Chute chute) {
        addCommands(new DeployClimber(climber, chute),
                    new ClimberRetract(climber));
    }
}
