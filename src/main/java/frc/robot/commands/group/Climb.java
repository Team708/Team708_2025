package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.chute.ChuteRetract;
import frc.robot.commands.climber.ClimberExtend;
import frc.robot.commands.climber.ClimberRetract;
import frc.robot.commands.climber.ClimberZeroPosition;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Chute;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class Climb extends SequentialCommandGroup {
    public Climb(Climber climber, Chute chute, Elevator elevator, Manipulator manipulator) {
        addCommands(new MoveToLevel(elevator, manipulator, 0),
                    new ParallelCommandGroup(new ClimberZeroPosition(climber),new PivotToPosition(manipulator, ManipulatorConstants.kCoralClimb)),
                    new ParallelCommandGroup(new ChuteRetract(chute).withTimeout(3.0),new ClimberExtend(climber).withTimeout(4.0)),
                    new ParallelCommandGroup(new PivotToPosition(manipulator, ManipulatorConstants.kCoral),new ClimberRetract(climber)));
    }
}
