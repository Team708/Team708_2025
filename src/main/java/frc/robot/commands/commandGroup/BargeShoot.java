package frc.robot.commands.commandGroup;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.manipulator.BargeModeCommand;
import frc.robot.commands.manipulator.OuttakeAlgae;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class BargeShoot extends SequentialCommandGroup {
    private double position;
    private double distance;
    public BargeShoot(Drivetrain drivetrain, Elevator elevator, Manipulator manipulator) {
        distance = drivetrain.distanceToBargeCenter();
        position = manipulator.getOptimalArmAngle(distance);
        if(distance <= 2.0 && distance > 0.2)
        {
            addCommands(new PivotToPosition(manipulator, elevator, position),
                        new OuttakeAlgae(manipulator),
                        new InstantCommand(() -> {
                        // After shooting completes, reset the shooting mode
                        BargeModeCommand.resetBargeShootingMode();
                        })
            );
        }
        
    }
}
