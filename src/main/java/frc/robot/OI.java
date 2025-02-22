package frc.robot;

import frc.robot.Constants.ManipulatorConstants;
import frc.robot.Constants.OIConstants;
import frc.robot.commands.chute.ChuteRetract;
import frc.robot.commands.climber.ClimberExtend;
import frc.robot.commands.climber.ClimberRetract;
import frc.robot.commands.drive.DriveWhileCentering;
import frc.robot.commands.drive.LockWheels;
import frc.robot.commands.drive.SetGyroAngle;
import frc.robot.commands.drive.SlowDrive;
import frc.robot.commands.group.Climb;
import frc.robot.commands.group.GroundIntakeAlgae;
import frc.robot.commands.group.MoveToLevel;
import frc.robot.commands.group.PivotSafely;
import frc.robot.commands.leds.SetTargetLEDs;
import frc.robot.commands.manipulator.IntakeAlgae;
import frc.robot.commands.manipulator.IntakeCoral;
import frc.robot.commands.manipulator.OuttakeAlgae;
import frc.robot.commands.manipulator.OuttakeCoral;
import frc.robot.commands.manual.ManualChuteExtend;
import frc.robot.commands.manual.ManualChuteRetract;
import frc.robot.commands.manual.ManualClimberExtend;
import frc.robot.commands.manual.ManualClimberRetract;
import frc.robot.commands.manual.ManualGamePieceBackward;
import frc.robot.commands.manual.ManualGamePieceFoward;
import frc.robot.commands.manual.ManualGroundIntake;
import frc.robot.commands.manual.ManualGroundIntakeExtend;
import frc.robot.commands.manual.ManualGroundIntakeRetract;
import frc.robot.commands.manual.ManualGroundOuttake;
import frc.robot.subsystems.*;
import frc.robot.subsystems.drive.Drivetrain;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.XboxController.Button;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.POVButton;

/*
 * Operator Interface, basical IO
 */
public class OI {
    private final static XboxController m_driverController = new XboxController(OIConstants.kDriverControllerPort);
    private final static XboxController m_operatorController = new XboxController(OIConstants.kOperatorControllerPort);
    private final static XboxController m_testController = new XboxController(OIConstants.kTestControllerPort);

    public OI() {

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

    public double getTestLeftY() {
        return -deadBand(m_testController.getLeftY());
    }

    public double getTestRightY() {
        return -deadBand(m_testController.getRightY());
    }

    // Configure non joystick inputs
    public static void configureButtonBindings(
            Drivetrain drivetrain,
            Elevator elevator,
            Manipulator manipulator,
            GroundIntake groundIntake,
            Chute chute,
            Climber climber,
            CANdleSystem CANdleSystem1,
            CANdleSystem CANdleSystem2,
            OI oi) {

        // Driver controller
        new JoystickButton(m_driverController, Button.kLeftBumper.value).whileTrue(new SlowDrive(drivetrain));
        new JoystickButton(m_driverController, Button.kRightBumper.value).whileTrue(new DriveWhileCentering(drivetrain, oi::getXSpeed, oi::getYSpeed));
        new JoystickButton(m_driverController, Button.kA.value).whileTrue(new IntakeAlgae(manipulator).withTimeout(10));
        new JoystickButton(m_driverController, Button.kX.value).whileTrue(new OuttakeAlgae(manipulator).withTimeout(10));
        new JoystickButton(m_driverController, Button.kBack.value).onTrue(new SetGyroAngle(drivetrain, 0));
        new JoystickButton(m_driverController, Button.kLeftStick.value).whileTrue(new LockWheels(drivetrain));
        new JoystickButton(m_driverController, Button.kB.value).onTrue(new ClimberRetract(climber));
        new JoystickButton(m_driverController, Button.kY.value).onTrue(new ClimberExtend(climber));

        // Operator controller
        new JoystickButton(m_operatorController, Button.kA.value).onTrue(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgae).withTimeout(10));
        new JoystickButton(m_operatorController, Button.kB.value).onTrue(new PivotSafely(elevator, manipulator, ManipulatorConstants.kCoral).withTimeout(10));
        new JoystickButton(m_operatorController, Button.kLeftStick.value).onTrue(new Climb(climber, chute, elevator, manipulator));
        new JoystickButton(m_operatorController, Button.kStart.value).onTrue(new GroundIntakeAlgae(elevator, manipulator, groundIntake).withTimeout(10));

        new JoystickButton(m_operatorController, Button.kY.value).onTrue(new MoveToLevel(elevator, manipulator, 0));
        new JoystickButton(m_operatorController, Button.kRightBumper.value).onTrue(new MoveToLevel(elevator, manipulator, 1));
        new JoystickButton(m_operatorController, Button.kX.value).onTrue(new MoveToLevel(elevator, manipulator, 2));
        new JoystickButton(m_operatorController, Button.kLeftBumper.value).onTrue(new MoveToLevel(elevator, manipulator, 3));
        new JoystickButton(m_operatorController, Button.kRightStick.value).onTrue(new MoveToLevel(elevator, manipulator, 4));

        // Test controller
        new JoystickButton(m_testController, Button.kY.value).whileTrue(new ManualChuteExtend(chute));
        new JoystickButton(m_testController, Button.kX.value).whileTrue(new ManualChuteRetract(chute));
        new JoystickButton(m_testController, Button.kB.value).whileTrue(new ManualClimberExtend(climber));
        new JoystickButton(m_testController, Button.kA.value).whileTrue(new ManualClimberRetract(climber));
        new POVButton(m_testController, 270).whileTrue(new ManualGroundIntakeExtend(groundIntake));
        new POVButton(m_testController, 180).whileTrue(new ManualGroundIntakeRetract(groundIntake));
        new POVButton(m_testController, 0).whileTrue(new ManualGroundIntake(groundIntake));
        new POVButton(m_testController, 90).whileTrue(new ManualGroundOuttake(groundIntake));
        new JoystickButton(m_testController, Button.kLeftBumper.value).whileTrue(new ManualGamePieceFoward(manipulator));
        new JoystickButton(m_testController, Button.kRightBumper.value).whileTrue(new ManualGamePieceBackward(manipulator));

        new JoystickButton(m_testController, Button.kLeftStick.value)
                                        .onTrue(new SetTargetLEDs(CANdleSystem1, 255,0,0))
                                        .onFalse(new SetTargetLEDs(CANdleSystem1, 0,255,0))
                                        .onTrue(new SetTargetLEDs(CANdleSystem2, 0,255,0))
                                        .onFalse(new SetTargetLEDs(CANdleSystem2, 255,0,0));
        new JoystickButton(m_testController, Button.kRightStick.value)
                                        .onTrue(new SetTargetLEDs(CANdleSystem1, 0,0,255))
                                        .onFalse(new SetTargetLEDs(CANdleSystem1, 255,255,255))
                                        .onTrue(new SetTargetLEDs(CANdleSystem2, 255,255,255))
                                        .onFalse(new SetTargetLEDs(CANdleSystem2, 0,0,255));                                                
    }
}
