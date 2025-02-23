package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.chute.ChuteRetract;
import frc.robot.commands.climber.ClimberRetract;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Chute;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class Climb extends SequentialCommandGroup {
    public Climb(Climber climber, Chute chute, Elevator elevator, Manipulator manipulator) {
        addCommands(new MoveToLevel(elevator, manipulator, 0),
                    new PrepareClimb(climber, elevator, manipulator),
                    new ChuteRetract(chute),
                    new PivotToPosition(manipulator, ManipulatorConstants.kCoral),
                    new DeployClimber(climber, chute),
                    new ClimberRetract(climber));
    }
}
