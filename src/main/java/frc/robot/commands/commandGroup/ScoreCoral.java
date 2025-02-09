package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.manipulator.OuttakeCoral;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class ScoreCoral extends SequentialCommandGroup {
    public ScoreCoral(Elevator elevator, Manipulator manipulator) {
        addCommands(new OuttakeCoral(manipulator).withTimeout(2),
                    new MoveToLevel(elevator, manipulator, 0));
    }
}
