package frc.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.drive.DriveWithoutTurning;
import frc.robot.commands.group.MoveToLevel;
import frc.robot.subsystems.CANdleSystem;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class ScoreCenterLeft extends SequentialCommandGroup{
    public ScoreCenterLeft(Drivetrain m_drivetrain, Elevator m_elevator, Manipulator m_manipulator, CANdleSystem m_leds) {
        addCommands(
            new ParallelCommandGroup(
                new DriveWithoutTurning(m_drivetrain, .2, 0, 2.7),
                new MoveToLevel(m_elevator, m_manipulator, 4)),
                new DriveWithoutTurning(m_drivetrain, .07, 90, 1)
        );
    }
    
}
