package frc.robot.commands.autos;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.ParallelDeadlineGroup;
import edu.wpi.first.wpilibj2.command.ParallelRaceGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.drive.DriveWithoutTurning;
import frc.robot.commands.drive.TurnToDegrees;
import frc.robot.commands.group.AutoScoreCoral;
import frc.robot.commands.group.MoveToLevel;
import frc.robot.commands.manipulator.AutoOuttakeCoral;
import frc.robot.commands.manipulator.IntakeCoral;
import frc.robot.commands.manipulator.PivotCoral;
import frc.robot.subsystems.CANdleSystem;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class ScoreBarge1 extends SequentialCommandGroup{
    public ScoreBarge1(Drivetrain m_drivetrain, Elevator m_elevator, Manipulator m_manipulator, CANdleSystem m_leds) {
        addCommands(
            new TurnToDegrees(m_drivetrain, .25, 50),
            new ParallelCommandGroup(
                new DriveWithoutTurning(m_drivetrain, .3, 0.0, 2.5),
                new MoveToLevel(m_elevator, m_manipulator, 4)),
            new DriveWithoutTurning(m_drivetrain, .15, 60.0, .5).withTimeout(1.0), //50
            new ParallelCommandGroup(
                new AutoScoreCoral(m_elevator, m_manipulator, m_leds),
                new DriveWithoutTurning(m_drivetrain, .07, -40.0, .6)),
            new DriveWithoutTurning(m_drivetrain, .5, -25.0, 3.0),
            new TurnToDegrees(m_drivetrain, .25, 50.0),

            new DriveWithoutTurning(m_drivetrain, .2, -20.0, .50).withTimeout(.4),
            new IntakeCoral(m_manipulator, m_leds),
            new ParallelCommandGroup(
                new DriveWithoutTurning(m_drivetrain, .4, 140.0, 3.0),  //3.2
                new MoveToLevel(m_elevator, m_manipulator, 4)),

            // new DriveWithoutTurning(m_drivetrain, .2, 50.0, .5).withTimeout(1.0),

            new ParallelCommandGroup(
                new AutoScoreCoral(m_elevator, m_manipulator, m_leds),
                new DriveWithoutTurning(m_drivetrain, .07, -145.0, 1.0)), //25.0  .07

            new DriveWithoutTurning(m_drivetrain, .6, -20.0, 2.8)

        );
    }
    
}
