package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.chute.ChuteRetract;
import frc.robot.commands.climber.ClimberRetract;
import frc.robot.subsystems.Chute;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class Climb extends SequentialCommandGroup {
    public Climb(Climber climber, Chute chute, Elevator elevator, Manipulator manipulator) {
        addCommands(new PrepareClimb(climber, elevator, manipulator),
                    new ChuteRetract(chute),
                    new MoveToLevel(elevator, manipulator, 0),
                    new DeployClimber(climber, chute),
                    new ClimberRetract(climber));
    }
}
