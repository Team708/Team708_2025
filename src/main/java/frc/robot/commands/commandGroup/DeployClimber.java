package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import frc.robot.commands.chute.ChuteRetract;
import frc.robot.commands.climber.ClimberExtend;
import frc.robot.subsystems.Chute;
import frc.robot.subsystems.Climber;

public class DeployClimber extends ParallelCommandGroup {
    public DeployClimber(Climber climber, Chute chute) {
        addCommands(new ClimberExtend(climber), new ChuteRetract(chute));
    }
}
