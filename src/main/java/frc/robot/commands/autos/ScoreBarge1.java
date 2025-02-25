package frc.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.ParallelRaceGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.drive.DriveWithoutTurning;
import frc.robot.commands.drive.TurnToDegrees;
import frc.robot.commands.group.AutoScoreCoral;
import frc.robot.commands.group.MoveToLevel;
import frc.robot.subsystems.CANdleSystem;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class ScoreBarge1 extends SequentialCommandGroup{
    public ScoreBarge1(Drivetrain m_drivetrain, Elevator m_elevator, Manipulator m_manipulator, CANdleSystem m_leds) {
        addCommands(
            new TurnToDegrees(m_drivetrain, .12, 50),
            new ParallelCommandGroup(
                new DriveWithoutTurning(m_drivetrain, .2, 0.0, 2.8),
                new MoveToLevel(m_elevator, m_manipulator, 4)),
            new DriveWithoutTurning(m_drivetrain, .2, 50.0, 1.0).withTimeout(2),
            new ParallelCommandGroup(
                new DriveWithoutTurning(m_drivetrain, .07, -50.0, 1.0),
                new AutoScoreCoral(m_elevator, m_manipulator, m_leds)),
            new DriveWithoutTurning(m_drivetrain, .2, -50.0, 3.5)
            // new TurnToDegrees(m_drivetrain, .12, 50.0),
            // new DriveWithoutTurning(m_drivetrain, .2, -40.0, 1.0),
            // new DriveToDDriveWithoutTurningistance(m_drivetrain, .2, 30.0, 4.0),
            // new ParallelCommandGroup(
            //     new DriveWithoutTurning(m_drivetrain, .2, 30.0, 1.0),
            //     new MoveToLevel(m_elevator, m_manipulator, 4))
        );
    }
    
}
