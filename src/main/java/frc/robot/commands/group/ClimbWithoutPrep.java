package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.climber.ClimberExtend;
import frc.robot.commands.climber.ClimberRetract;
import frc.robot.subsystems.Climber;


public class ClimbWithoutPrep extends SequentialCommandGroup {
    public ClimbWithoutPrep(Climber climber) {
        addCommands(new ClimberExtend(climber),
                    new ClimberRetract(climber));
    }
}
