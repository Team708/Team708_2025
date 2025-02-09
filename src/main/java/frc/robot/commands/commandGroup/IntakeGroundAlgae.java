package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import frc.robot.commands.groundIntake.GroundIntakeOn;
import frc.robot.commands.manipulator.IntakeAlgae;
import frc.robot.subsystems.GroundIntake;
import frc.robot.subsystems.Manipulator;

public class IntakeGroundAlgae extends ParallelCommandGroup{
    public IntakeGroundAlgae(Manipulator manipulator, GroundIntake groundIntake) {
        addCommands(
            new IntakeAlgae(manipulator),
            new GroundIntakeOn(groundIntake, manipulator));
    }
}
