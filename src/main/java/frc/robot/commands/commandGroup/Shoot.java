package frc.robot.commands.commandGroup;

//import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
//import frc.robot.commands.elevator.MoveElevatorToSafety;
import frc.robot.commands.manipulator.BargeModeCommand;
import frc.robot.commands.manipulator.OuttakeAlgae;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class Shoot extends SequentialCommandGroup{
    private double position;
    private double distance;
    public Shoot(Drivetrain drivetrain, Elevator elevator, Manipulator manipulator) {
        distance = drivetrain.distanceToBargeCenter();
        position = manipulator.findBestArmAngle(distance);
        if(BargeModeCommand.isBargeModeEnabled()){
        
        addCommands(
            new PivotToPosition(manipulator, elevator, position),
            new OuttakeAlgae(manipulator)     
        );   
        }
    }
}
