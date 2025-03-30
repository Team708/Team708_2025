package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.manipulator.OuttakeCoral;
import frc.robot.commands.manipulator.PivotCoral;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class ScoreCoral extends SequentialCommandGroup {
    public ScoreCoral(Elevator elevator, Manipulator manipulator) {
        addCommands(new OuttakeCoral(manipulator, elevator).withTimeout(2),
                    new PivotCoral(manipulator, ManipulatorConstants.kCoral),
                    new MoveToLevel(elevator, manipulator, 0)
                    );
    }
}
