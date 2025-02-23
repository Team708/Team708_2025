package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.climber.ClimberZeroPosition;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class PrepareClimb extends ParallelCommandGroup{
    public PrepareClimb(Climber climber, Elevator elevator, Manipulator manipulator) {
        addCommands(new ClimberZeroPosition(climber),
                    new PivotToPosition(manipulator, ManipulatorConstants.kCoralClimb));
    }
}
