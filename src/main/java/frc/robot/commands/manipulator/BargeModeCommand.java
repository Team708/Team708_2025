// package frc.robot.commands.manipulator;

// import edu.wpi.first.wpilibj2.command.InstantCommand;
// import frc.robot.commands.group.BargeShoot;
// import frc.robot.subsystems.Elevator;
// import frc.robot.subsystems.Manipulator;
// import frc.robot.subsystems.drive.Drivetrain;

// public class BargeModeCommand extends InstantCommand {
//     private static boolean bargeMode = false;
//     private Elevator m_elevator;
//     private Drivetrain m_drive;
//     private Manipulator m_manipulator;

//     public BargeModeCommand(Elevator elevator, Manipulator manipulator, Drivetrain drivetrain) {
//         m_elevator = elevator;
//         m_drive = drivetrain;
//         m_manipulator = manipulator;
//         // No subsystem requirements, since this only modifies a variable
//     }

//     @Override
//     public void initialize() {
//         bargeMode = !bargeMode;  // Toggle mode, test this possibly
//         if (bargeMode) {
//             new BargeShoot(m_manipulator).schedule();
//         }
//     }

//     public static void resetBargeShootingMode() {
//         bargeMode = !bargeMode; // Reset to the opposite state
//     }

//     public static boolean isBargeModeEnabled() {
//         return bargeMode;
//     }
// }