// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.RobotState;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.subsystems.drive.Drivetrain;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.Vision;
import frc.robot.subsystems.CANdleSystem;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.commands.drive.DriveWithController;
import frc.robot.commands.drive.SetGyroAngle;
import frc.robot.commands.group.AutoScoreCoral;
import frc.robot.commands.group.BargeShoot;
import frc.robot.commands.group.MoveToLevel;
import frc.robot.commands.group.PivotSafely;
import frc.robot.commands.group.ScoreCoral;
import frc.robot.commands.manipulator.IntakeAlgae;
// import frc.robot.commands.ledSubsystem.ledFunctions;
import frc.robot.commands.manipulator.IntakeCoral;
import frc.robot.commands.manipulator.OuttakeAlgae;
import frc.robot.subsystems.Chute;
import frc.robot.subsystems.Climber;
import frc.robot.OI;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.ProxyCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;

/*
 * This class is where the bulk of the robot should be declared.  Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls).  Instead, the structure of the robot
 * (including subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
    // Robot OI for input output
    private final OI m_oi = new OI();

    // The robot's subsystems
    private final Elevator m_elevator = new Elevator();
    public final Manipulator m_manipulator = new Manipulator();
    private final Chute m_chute = new Chute();
    
    final Climber m_climber = new Climber();
    final CANdleSystem m_candle1 = new CANdleSystem(7);
    private final Vision m_vision = new Vision();
    private final Drivetrain m_drivetrain = new Drivetrain(m_vision); // Ask if this should be in the constructor or not.


    // Selector for different automonous modes
    private final SendableChooser<Command> autoChooser;

    /**
     * The container for the robot. Contains subsystems, OI devices, and commands.
     */
    public RobotContainer() {

        // Configure the button bindings
        configureButtonBindings();

        m_drivetrain
                .setDefaultCommand(
                        new DriveWithController(m_drivetrain, m_oi::getXSpeed, m_oi::getYSpeed, m_oi::getRotation));
   //     m_elevator
     //           .setDefaultCommand(
       //                 new ManualMoveElevator(m_elevator, m_oi::getTestLeftY));
  //      m_manipulator
    //            .setDefaultCommand(
      //                  new ManualPivot(m_manipulator, m_oi::getTestRightY));

        
        // m_candle1.setDefaultCommand(new ledFunctions(m_candle1, m_candle2, m_manipulator, m_climber));

        // Named commands
        //NamedCommands.registerCommand("SetGyroAngle", new SetGyroAngle(m_drivetrain, 180));
        NamedCommands.registerCommand("MoveToLevel0", new MoveToLevel(m_elevator, m_manipulator, 0));
        NamedCommands.registerCommand("MoveToLevel1", new MoveToLevel(m_elevator, m_manipulator, 1));
        NamedCommands.registerCommand("MoveToLevel2", new MoveToLevel(m_elevator, m_manipulator, 2));
        NamedCommands.registerCommand("MoveToLevel3", new MoveToLevel(m_elevator, m_manipulator, 3));
        NamedCommands.registerCommand("MoveToLevel4", new MoveToLevel(m_elevator, m_manipulator, 4));
        NamedCommands.registerCommand("MoveToLevel6", new MoveToLevel(m_elevator, m_manipulator, 6));
        NamedCommands.registerCommand("MoveToLevel7", new MoveToLevel(m_elevator, m_manipulator, 7));
        NamedCommands.registerCommand("IntakeCoral", new IntakeCoral(m_manipulator));
        NamedCommands.registerCommand("AutoScoreCoral", new AutoScoreCoral(m_elevator, m_manipulator));
        NamedCommands.registerCommand("SetCoralMode", new PivotSafely(m_elevator, m_manipulator, ManipulatorConstants.kCoral, 0));

        NamedCommands.registerCommand("IntakeAlgae", new IntakeAlgae(m_manipulator));
        NamedCommands.registerCommand("Set Algae Mode", new PivotSafely(m_elevator, m_manipulator, ManipulatorConstants.kAlgae, 2));
        NamedCommands.registerCommand("OuttakeAlgae", new OuttakeAlgae(m_manipulator).withTimeout(2.0));
        NamedCommands.registerCommand("BargeShoot", new BargeShoot(m_manipulator));


        // Build an auto chooser. This will use Commands.none() as the default option.
        autoChooser = AutoBuilder.buildAutoChooser();
        // autoChooser.addOption("Score Center Right ", new ScoreCenterLeft(m_drivetrain, m_elevator, m_manipulator, m_candle1));
        // autoChooser.addOption("Score Center Left", new ScoreCenter1(m_drivetrain, m_elevator, m_manipulator, m_candle1));
        // autoChooser.addOption("Score Left ", new ScoreBarge1(m_drivetrain, m_elevator, m_manipulator, m_candle1));
        // autoChooser.addOption("Angle Score Left ", new ScoreBarge1_NEW(m_drivetrain, m_elevator, m_manipulator, m_candle1));
        // autoChooser.addOption("Test Src Auto", new TestSrcAuto(m_drivetrain));
        SmartDashboard.putData("Auto Chooser", autoChooser);

        // Smartdashboard
        // SmartDashboard.putData(m_elevator);
        // SmartDashboard.putData(m_manipulator);
        // SmartDashboard.putData(m_chute);
        // SmartDashboard.putData(m_climber);
    }

    public Command getAutonomousCommand() {
        // This method loads the auto when it is called, however, it is recommended
        // to first load your paths/autos when code starts, then return the
        // pre-loaded auto/path
        System.out.println(autoChooser.getSelected().getName());
        return autoChooser.getSelected();
    }

    /**
     * Use this method to define your button->command mappings. Buttons can be
     * created by
     * instantiating a {@link edu.wpi.first.wpilibj.GenericHID} or one of its
     * subclasses ({@link
     * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then calling
     * passing it to a
     * {@link JoystickButton}.
     */
    private void configureButtonBindings() {
        OI.configureButtonBindings(
            m_drivetrain,
            m_elevator,
            m_manipulator,
            m_chute,
            m_climber,
            m_candle1,
            m_oi,
            m_vision);

        //Trigger coralIntakeTrigger = new Trigger(() ->
             //                                           !m_manipulator.hasCoral() &&
           //                                             m_manipulator.isCoralMode() &&
         //                                               m_elevator.getCurrentPosition() < 1);
       // coralIntakeTrigger.whileTrue(new IntakeCoral(m_manipulator, m_candle1));
        Trigger coralTrigger = new Trigger(() ->  RobotState.isTeleop() &&
                                                  m_manipulator.hasCoral() && 
                                                  m_manipulator.isCoralMode() && 
                                                  m_manipulator.isReefDetected() &&
                                                  m_manipulator.isAtDesiredAngle() &&
                                                  m_elevator.getCurrentPosition() >= ElevatorConstants.kHeightMapCoral.get(1) && 
                                                  m_oi.getBumpersPressed() && 
                                                  !m_elevator.isInMotion() 

                                                  // m_elevator.endCheck(ElevatorConstants.kHeightMapCoral.get(m_elevator.getLevel()))
                                                  );
        coralTrigger.onTrue(new ProxyCommand(new ScoreCoral(m_elevator, m_manipulator)));
    }
}
