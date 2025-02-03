package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;

import frc.robot.commands.elevator.MoveElevatorToSafety;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class PivotSafely extends ParallelCommandGroup{
    public PivotSafely(Elevator elevator, Manipulator manipulator, double position) {
        addCommands(
            new PivotToPosition(manipulator, elevator, position),
            new MoveElevatorToSafety(elevator));
    }
}
