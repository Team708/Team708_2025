package frc.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.drive.DriveWithoutTurning;
import frc.robot.commands.drive.TurnToDegrees;
import frc.robot.commands.group.MoveToLevel;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class ScoreBarge1 extends SequentialCommandGroup{
    public ScoreBarge1(Drivetrain m_drivetrain, Elevator m_elevator, Manipulator m_manipulator) {
        addCommands(
            new TurnToDegrees(m_drivetrain, .12, 50),
            new ParallelCommandGroup(
                new DriveWithoutTurning(m_drivetrain, .2, 0, 2.8),
                new MoveToLevel(m_elevator, m_manipulator, 4)),
            new DriveWithoutTurning(m_drivetrain, .2, 50, 1).withTimeout(2),
            new DriveWithoutTurning(m_drivetrain, .07, -50, 1)

        );
    }
    
}
