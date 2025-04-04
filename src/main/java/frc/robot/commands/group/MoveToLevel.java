package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.ConditionalCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.elevator.MoveElevator;
import frc.robot.commands.manipulator.PivotCoral;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class MoveToLevel extends SequentialCommandGroup {
    public MoveToLevel(Elevator elevator, Manipulator manipulator, int level) {
        // SmartDashboard.putBoolean("iscoralmode cmd", isCoralMode);

        elevator.setLevel(level);
        
        switch(level) {
            case 4:
                addCommands(
                    new ConditionalCommand(
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapCoral.get(level)),
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapAlgae.get(level)),
                            () -> manipulator.isCoralMode()),
                    new ConditionalCommand(
                            new PivotCoral(manipulator, ManipulatorConstants.kCoralL4),
                            new PivotToPosition(manipulator, ManipulatorConstants.kAlgae), //.kAlgaeBarge),
                            () -> manipulator.isCoralMode()));
                break;
            case 1:
                addCommands(
                    new ConditionalCommand(
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapCoral.get(level)),
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapAlgae.get(level)),
                            () -> manipulator.isCoralMode()),
                    new ConditionalCommand(
                            new PivotCoral(manipulator, ManipulatorConstants.kCoralL1),
                            new PivotToPosition(manipulator, ManipulatorConstants.kAlgae),
                            () -> manipulator.isCoralMode()));
                break;
            case 5:
                addCommands(new ConditionalCommand(
                    new PivotCoral(manipulator, ManipulatorConstants.kCoral),
                    new PivotToPosition(manipulator, ManipulatorConstants.kAlgae),
                    () -> manipulator.isCoralMode()),
                    new MoveElevator(elevator, ElevatorConstants.kSafePosition));
                break;
            case 7:
                addCommands(
                    new ConditionalCommand(
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapCoral.get(level)),
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapAlgae.get(level)),
                            () -> manipulator.isCoralMode()),
                    new ConditionalCommand(
                            new PivotCoral(manipulator, ManipulatorConstants.kCoralL4),
                            new PivotToPosition(manipulator, ManipulatorConstants.kAlgaeBarge),
                            () -> manipulator.isCoralMode()));
                break;
            default:
                addCommands(new ConditionalCommand(
                    new PivotCoral(manipulator, ManipulatorConstants.kCoral),
                    new PivotToPosition(manipulator, ManipulatorConstants.kAlgae),
                    () -> manipulator.isCoralMode()),
                    new ConditionalCommand(
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapCoral.get(level)),
                            new MoveElevator(elevator, ElevatorConstants.kHeightMapAlgae.get(level)),
                            () -> manipulator.isCoralMode()));
        }
    }
}
