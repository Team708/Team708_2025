package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.elevator.MoveElevatorToSafety;
import frc.robot.commands.groundIntake.GroundIntakeExtend;
import frc.robot.commands.commandGroup.IntakeGroundAlgae;
import frc.robot.commands.groundIntake.GroundIntakeRetract;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.GroundIntake;


public class GroundIntakeAlgae extends SequentialCommandGroup {
    public GroundIntakeAlgae(Elevator elevator, Manipulator manipulator, GroundIntake groundIntake) {
        addCommands(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgae),
                    new GroundIntakeExtend(groundIntake, elevator),
                    new MoveToLevel(elevator, manipulator, 0),
                    new IntakeGroundAlgae(manipulator, groundIntake),
                    new MoveElevatorToSafety(elevator),
                    new GroundIntakeRetract(groundIntake, elevator));
    }
}
