package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.chute.ChuteExtend;
import frc.robot.commands.climber.ClimberZeroPosition;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Chute;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class SetInitConfig extends SequentialCommandGroup {
    public SetInitConfig(Climber climber, Chute chute, Elevator elevator, Manipulator manipulator) {
        addCommands(  
            new PivotToPosition(manipulator, 0),
            new MoveToLevel(elevator, manipulator, 0),
            new PivotToPosition(manipulator, ManipulatorConstants.kCoralClimb),
            new ChuteExtend(chute),
            new InstantCommand(()->climber.servoRelease()),
            new WaitCommand(1),
            new ClimberZeroPosition(climber),
            new PivotToPosition(manipulator, 0)
        );
    }
}
