package frc.robot.commands.group;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.elevator.MoveElevator;
import frc.robot.commands.manipulator.PivotCoral;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class MoveToLevel extends SequentialCommandGroup {
    public MoveToLevel(Elevator elevator, Manipulator manipulator, int level) { 
        boolean isCoralMode = manipulator.isCoralMode();
        SmartDashboard.putBoolean("iscoralmode cmd", isCoralMode);

        if (isCoralMode) {
            if (level < 4) {
                addCommands(new PivotCoral(manipulator, ManipulatorConstants.kCoral),
                new MoveElevator(elevator,  ElevatorConstants.kHeightMapCoral.get(level)));
            }
            if (level ==4) {
                addCommands(new MoveElevator(elevator,  ElevatorConstants.kHeightMapCoral.get(level)),
                new PivotCoral(manipulator, ManipulatorConstants.kCoralL4));
            }
            if (level == 5) {
                addCommands(new PivotCoral(manipulator, ManipulatorConstants.kCoral),
                            new MoveElevator(elevator, ElevatorConstants.kSafePosition));
            }
        }
        else {
            if (level < 4) {
                addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgae),
                            new MoveElevator(elevator,  ElevatorConstants.kHeightMapAlgae.get(level)));
            }
            if (level == 4) {
                addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgae),
                            new MoveElevator(elevator,  ElevatorConstants.kHeightMapAlgae.get(level)));
            }
            if (level == 5) {
                addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgae),
                            new MoveElevator(elevator, ElevatorConstants.kSafePosition));
            }
        }
    }
}
