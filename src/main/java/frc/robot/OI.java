package frc.robot;

import frc.robot.Constants.ManipulatorConstants;
import frc.robot.Constants.OIConstants;
import frc.robot.Constants.PathFindingConstants;
import frc.robot.Constants.VisionConstants;
import frc.robot.commands.drive.DriveWhileCentering;
import frc.robot.commands.drive.DriveWithoutTurning;
import frc.robot.commands.drive.FieldCentric;
import frc.robot.commands.drive.SetGyroAngle;
import frc.robot.commands.drive.SlowDrive;
import frc.robot.commands.drive.SnapToReef;
import frc.robot.commands.group.Climb;
import frc.robot.commands.group.ClimbWithoutPrep;
import frc.robot.commands.group.MoveToLevel;
import frc.robot.commands.group.PivotSafely;
import frc.robot.commands.group.ScoreCoral;
import frc.robot.commands.group.SetInitConfig;
import frc.robot.commands.manipulator.IntakeAlgae;
import frc.robot.commands.manipulator.IntakeCoral;
import frc.robot.commands.manipulator.OuttakeAlgae;
import frc.robot.commands.manipulator.PivotToPosition;
import frc.robot.commands.manual.ManualChuteExtend;
import frc.robot.commands.manual.ManualChuteRetract;
import frc.robot.commands.manual.ManualClimberExtend;
import frc.robot.commands.manual.ManualClimberRetract;
import frc.robot.commands.manual.ManualGamePieceBackward;
import frc.robot.commands.manual.ManualGamePieceFoward;
import frc.robot.commands.manual.ManualMoveElevator;
import frc.robot.commands.manual.ManualPivot;
import frc.robot.subsystems.*;
import frc.robot.subsystems.drive.Drivetrain;
import frc.utils.LimelightHelpers;
import edu.wpi.first.wpilibj.GenericHID.RumbleType;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.XboxController.Button;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.ConditionalCommand;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.OI;


/*
 * Operator Interface, basical IO
 */
public class OI {
    private final static XboxController m_driverController = new XboxController(OIConstants.kDriverControllerPort);
    private final static XboxController m_operatorController = new XboxController(OIConstants.kOperatorControllerPort);
    private final static XboxController m_testController = new XboxController(OIConstants.kTestControllerPort);

    public boolean leftBumper, rightBumper;

    public OI() {

    }

    /*
     * This method is to be used to prevent small controller adjustments from
     * getting picked up as inputs. If the input is less than the defined deadband,
     * it will just ignore the input.
     * Using the OI Drive deadband constant which is 0.05 as of time of writing.
     */
    private static double deadBand(double input) {

            	// Sets multiplier for max drive speed
    	
    
        if (Math.abs(input) > Math.abs(OIConstants.kDriveDeadband)) {
            return input = input * Math.abs(input) * 1.0;
        } 
        else {
            return 0.0;
        }
    }

    // Get the deadbanded x speed of the OI
    // This is the left joystick Y axis, think field
    public double getXSpeed() {
        // SmartDashboard.putNumber("drive x position", -deadBand(m_driverController.getLeftY()));
        return -deadBand(m_driverController.getLeftY());
    }

    // Get the deadbanded y speed of the OI
    // This is the left joystick X axis, think field
    public double getYSpeed() {
        // SmartDashboard.putNumber("drive y position", -deadBand(m_driverController.getLeftX()));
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

    public boolean getBumpersPressed() {
        return leftBumper && rightBumper; 
    }

    public void setLeftBumper(boolean value){
        leftBumper = value;
    }

    public void setRightBumper(boolean value){
        rightBumper = value;
    }


    // Configure non joystick inputs
    public static void configureButtonBindings(
            Drivetrain drivetrain,
            Elevator elevator,
            Manipulator manipulator,
            Chute chute,
            Climber climber,
            CANdleSystem CANdleSystem1,
            OI oi,
            Vision vision) {


        // Driver controller
        new JoystickButton(m_driverController, Button.kLeftBumper.value).whileTrue(new SlowDrive(drivetrain))
                                                                        .whileTrue(new RunCommand(()->oi.setLeftBumper(true)))
                                                                        .whileFalse(new RunCommand(()->oi.setLeftBumper(false)));   //slow

        new JoystickButton(m_driverController, Button.kRightBumper.value).whileTrue(new FieldCentric(drivetrain))
                                                                        .whileTrue(new RunCommand(()->oi.setRightBumper(true)))
                                                                        .whileFalse(new RunCommand(()->oi.setRightBumper(false))); //fieldcentric

        // new JoystickButton(m_driverController, Button.kRightBumper.value).whileTrue(new DriveWhileCentering(drivetrain, oi::getXSpeed, oi::getYSpeed));
        new JoystickButton(m_driverController, Button.kBack.value).onTrue(new SetGyroAngle(drivetrain, 0))
                                                                  .whileTrue(new RunCommand(()->m_driverController.setRumble(RumbleType.kBothRumble, 1)))
                                                                  .whileFalse(new RunCommand(()->m_driverController.setRumble(RumbleType.kBothRumble, 0)));


        // new JoystickButton(m_driverController, Button.kB.value).onTrue(new IntakeCoral(manipulator, CANdleSystem1));
        // new JoystickButton(m_driverController, Button.kA.value).whileTrue(new IntakeAlgae(manipulator));
        // new JoystickButton(m_driverController, Button.kY.value).onTrue(new OuttakeAlgae(manipulator).withTimeout(2.0));
        // new JoystickButton(m_driverController, Button.kX.value).onTrue(new ScoreCoral(elevator,manipulator, CANdleSystem1));
        
        new JoystickButton(m_driverController, Button.kX.value).onTrue(new ConditionalCommand(
                                                                                        new ScoreCoral(elevator,manipulator), 
                                                                                        new OuttakeAlgae(manipulator).withTimeout(1.0), 
                                                                                        ()->manipulator.isCoralMode() ));
        new JoystickButton(m_driverController, Button.kB.value).onTrue(new ConditionalCommand(
                                                                                        new IntakeCoral(manipulator),
                                                                                        new IntakeAlgae(manipulator),
                                                                                        ()->manipulator.isCoralMode() ));

        //new JoystickButton(m_driverController, Button.kY.value).whileTrue(new DriveWhileCentering(drivetrain, oi::getXSpeed, oi::getYSpeed));


        // new JoystickButton(m_driverController, Button.kY.value).onTrue(new PivotCoral(manipulator, ManipulatorConstants.kCoralL4));
        // new JoystickButton(m_driverController, Button.kRightStick.value).onTrue(new PivotCoral(manipulator, ManipulatorConstants.kCoral));

        // Operator controller
        new JoystickButton(m_operatorController, Button.kA.value).onTrue(new PivotSafely(elevator, manipulator, ManipulatorConstants.kAlgae, 2).withTimeout(10));
        new JoystickButton(m_operatorController, Button.kB.value).onTrue(new PivotSafely(elevator, manipulator, ManipulatorConstants.kCoral, 0).withTimeout(10));
        //new JoystickButton(m_operatorController, Button.kLeftStick.value).onTrue(new Climb(climber, chute, elevator, manipulator));
        
        new JoystickButton(m_operatorController, Button.kLeftStick.value).onTrue(new ConditionalCommand(new Climb(climber, chute, elevator, manipulator), 
                                                                                 new InstantCommand(), 
                                                                                 ()->manipulator.isCoralMode() && !climber.isDoneClimbing() && !climber.isClimbing()));
        
                                                                                 // new JoystickButton(m_operatorController, Button.kStart.value).onTrue(new GroundIntakeAlgae(elevator, manipulator, groundIntake).withTimeout(10));

        new JoystickButton(m_operatorController, Button.kY.value).onTrue(new MoveToLevel(elevator, manipulator, 0));
        new JoystickButton(m_operatorController, Button.kRightBumper.value).onTrue(new MoveToLevel(elevator, manipulator, 1));
        new JoystickButton(m_operatorController, Button.kX.value).onTrue(new MoveToLevel(elevator, manipulator, 2));
        new JoystickButton(m_operatorController, Button.kLeftBumper.value).onTrue(new MoveToLevel(elevator, manipulator, 3));
        new JoystickButton(m_operatorController, Button.kRightStick.value).onTrue(new MoveToLevel(elevator, manipulator, 4));
        new JoystickButton(m_operatorController, Button.kBack.value).onTrue(new PivotToPosition(manipulator, 0));
        new JoystickButton(m_operatorController, Button.kStart.value).onTrue(new SetInitConfig(climber, chute, elevator, manipulator));                                      

        // Test controller
        // new JoystickButton(m_testController, Button.kY.value).whileTrue(new ManualChuteExtend(chute));

        // new JoystickButton(m_testController, Button.kX.value).whileTrue(new ManualChuteRetract(chute));
        // new JoystickButton(m_testController, Button.kB.value).whileTrue(new ManualClimberExtend(climber));
        // new JoystickButton(m_testController, Button.kA.value).whileTrue(new ManualClimberRetract(climber));


        // new JoystickButton(m_testController, Button.kY.value).whileTrue(new ManualMoveElevator(elevator, 0.5));
        // new JoystickButton(m_testController, Button.kB.value).whileTrue(new ManualMoveElevator(elevator, -0.5));
        // new JoystickButton(m_testController, Button.kX.value).whileTrue(new ManualPivot(manipulator, 0.5));
        // new JoystickButton(m_testController, Button.kA.value).whileTrue(new ManualPivot(manipulator, -0.5));
        // new JoystickButton(m_testController, Button.kLeftBumper.value).onTrue(new InstantCommand(()->climber.servoRelease()));
        // new JoystickButton(m_testController, Button.kRightBumper.value).onTrue(new InstantCommand(()->climber.servoBrake()));

        //new JoystickButton(m_testController, Button.kLeftBumper.value).whileTrue(new ManualGamePieceFoward(manipulator));

        //new JoystickButton(m_testController, Button.kRightBumper.value).whileTrue(new ManualGamePieceBackward(manipulator));

        // new JoystickButton(m_testController, Button.kLeftStick.value).onTrue(new ClimbWithoutPrep(climber));
        // new JoystickButton(m_testController, Button.kRightStick.value).onTrue(new DriveWithoutTurning(drivetrain, .2, 45.0, 2));  
        // new JoystickButton(m_testController, Button.kBack.value).onTrue(new SetInitConfig(climber, chute, elevator, manipulator));                                      
                                          
    }
}
