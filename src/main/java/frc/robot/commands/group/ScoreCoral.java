package frc.robot.commands.group;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.leds.SetTargetLEDs;
import frc.robot.commands.manipulator.OuttakeCoral;
import frc.robot.commands.manipulator.PivotCoral;
import frc.robot.subsystems.CANdleSystem;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;

public class ScoreCoral extends SequentialCommandGroup {
    public ScoreCoral(Elevator elevator, Manipulator manipulator, CANdleSystem leds) {
        addCommands(new OuttakeCoral(manipulator).withTimeout(2),
                    new PivotCoral(manipulator, ManipulatorConstants.kCoral),
                    new MoveToLevel(elevator, manipulator, 0)
                    // new SetTargetLEDs(leds,255,0,0)

                    );
    }
}
