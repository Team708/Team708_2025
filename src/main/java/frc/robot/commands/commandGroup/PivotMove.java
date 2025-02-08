package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.elevator.MoveElevator;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class PivotMove extends SequentialCommandGroup {
    public PivotMove(Elevator elevator, Manipulator manipulator, int level) { 
        boolean isCoralMode = manipulator.isCoralMode();      
        if (level < 4 && isCoralMode) {
            addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kCoral),
                        new MoveElevator(elevator,  ElevatorConstants.kHeightMapCoral.get(level)));
        }
        if (level == 4 && isCoralMode) {
            addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kCoralHigh),
                        new MoveElevator(elevator,  ElevatorConstants.kHeightMapCoral.get(level)));
        }
        if (level < 4 && !isCoralMode) {
            addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgae),
                        new MoveElevator(elevator,  ElevatorConstants.kHeightMapAlgae.get(level)));
        }
        if (level == 4 && !isCoralMode) {
            addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgaeBarge),
                        new MoveElevator(elevator,  ElevatorConstants.kHeightMapAlgae.get(level)));
        }
    }
}
