package frc.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.drive.DriveToDistance;
import frc.robot.subsystems.drive.Drivetrain;

public class TestSrcAuto extends SequentialCommandGroup{
    public TestSrcAuto(Drivetrain drivetrain) {
        addCommands(
            new DriveToDistance(drivetrain, .2, 180, 2, .2, 180));
        
    }
}
