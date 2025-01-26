package frc.robot;

import frc.robot.Constants.OIConstants;
import frc.robot.commands.LockWheels;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.XboxController.Button;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;

/*
 * Operator Interface, basical IO
 */
public class OI {
    private final static XboxController m_driverController = new XboxController(OIConstants.kDriverControllerPort);


    public OI () {

    }

    /*
     * This method is to be used to prevent small controller adjustments from
     * getting picked up as inputs. If the input is less than the defined deadband,
     * it will just ignore the input.
     * Using the OI Drive deadband constant which is 0.05 as of time of writing.
     */
    private static double deadBand(double input) {
        if (Math.abs(input) > Math.abs(OIConstants.kDriveDeadband)) {
            return input;
        }
        else {
            return 0.0;
        }
    }

    // Get the deadbanded x speed of the OI
    // This is the left joystick Y axis, think field
    public double getXSpeed() {
        return -deadBand(m_driverController.getLeftY());
    }

    // Get the deadbanded y speed of the OI
    // This is the left joystick X axis, think field
    public double getYSpeed() {
        return -deadBand(m_driverController.getLeftX());
    }

    // Get the deadbanded rotation speed of the OI
    // This is the right joystick X axis
    public double getRotation() {
        return -deadBand(m_driverController.getRightX());
    }

    // Configure non joystick inputs
    public static void configureButtonBindings(Drivetrain m_drivetrain, Manipulator m_manipulator) {
        new JoystickButton(m_driverController, Button.kX.value).whileTrue(new LockWheels(m_drivetrain));
        // Test buttons, need to be remapped
        new JoystickButton(m_driverController, Button.kB.value).whileTrue(new PivotToPosition(m_manipulator, 0));
        new JoystickButton(m_driverController, Button.kY.value).whileTrue(new PivotToPosition(m_manipulator, Math.PI));
    }
}
