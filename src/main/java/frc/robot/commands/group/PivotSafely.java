package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class PivotSafely extends SequentialCommandGroup{
    public PivotSafely(Elevator elevator, Manipulator manipulator, double position, int endLevel) {
        addCommands(
            new MoveToLevel(elevator, manipulator, 5),
            new PivotToPosition(manipulator, position),
            new MoveToLevel(elevator, manipulator, endLevel));
    }
}
