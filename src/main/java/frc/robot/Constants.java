// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.util.HashMap;

import com.pathplanner.lib.path.PathConstraints;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
// import com.revrobotics.Spark.SparkFlex.IdleMode;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.util.Units;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean
 * constants. This class should not be used for any other purpose. All constants
 * should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static final class DriveConstants {
    // Driving Parameters - Note that these are not the maximum capable speeds of
    // the robot, rather the allowed maximum speeds
    public static final double kMaxSpeedMetersPerSecond = 14;
    public static final double kMaxAngularSpeed = 4 * Math.PI; // radians per second
    public static final double kMinSpeedMetersPerSecond = 1.0;  //1.5;  //1.5;  was 1.0 at HH .7 is used in Autos
    public static final double kMinAngularSpeed = 2.0;  //1 * Math.PI;

    // Chassis dimensions configuration
    // Distance between centers of right and left wheels on robot
    public static final double kTrackWidth = Units.inchesToMeters(18.875);
    // Distance between front and back wheels on robot
    public static final double kWheelBase = Units.inchesToMeters(24.75);
    public static final SwerveDriveKinematics kDriveKinematics = new SwerveDriveKinematics(
        new Translation2d(kWheelBase / 2, kTrackWidth / 2),
        new Translation2d(kWheelBase / 2, -kTrackWidth / 2),
        new Translation2d(-kWheelBase / 2, kTrackWidth / 2),
        new Translation2d(-kWheelBase / 2, -kTrackWidth / 2));

    // SPARK FLEX CAN IDs
    public static final int kFrontLeftDrivingCanId = 12;
    public static final int kFrontRightDrivingCanId = 14;
    public static final int kRearLeftDrivingCanId = 13;
    public static final int kRearRightDrivingCanId = 11;

    public static final int kFrontLeftTurningCanId = 16;
    public static final int kFrontRightTurningCanId = 18;
    public static final int kRearLeftTurningCanId = 17;
    public static final int kRearRightTurningCanId = 15;

    public static final boolean kFrontLeftDrivingInverted = false;
    public static final boolean kFrontRightDrivingInverted = false;
    public static final boolean kRearLeftDrivingInverted = false;
    public static final boolean kRearRightDrivingInverted = false;

    public static final boolean kFrontLeftTurningInverted = true;
    public static final boolean kFrontRightTurningInverted = true;
    public static final boolean kRearLeftTurningInverted = true;
    public static final boolean kRearRightTurningInverted = true;

    public static final boolean kFrontLeftTurningEncoderInverted = false;
    public static final boolean kFrontRightTurningEncoderInverted = false;
    public static final boolean kRearLeftTurningEncoderInverted = false;
    public static final boolean kRearRightTurningEncoderInverted = false;

    // Pigeon 2 CAN ID
    public static final int kGyroCanId = 4;

    // We don't reverse the gyro, depends on mount
    public static final boolean kGyroReversed = false;

    // These are the CANCoder magnetic offsets
    // I tuned these by adjusting them till all wheels read
    // similar posisions and face forward
    public static final double kFrontLeftCanOffset = 0.91;
    public static final double kFrontRightCanOffset = .05;
    public static final double kRearLeftCanOffset = 0.3;
    public static final double kRearRightCanOffset = .96;

    // Slew values
    public static final double kSlewX = 12.0;
    public static final double kSlewY = 12.0;
    public static final double kSlewR = 20.0;

    // Reef positions
    // Rotation2d() does not matter for calculations but is required for constructor
    public static final Pose2d kRedReefPosition = new Pose2d(13, 4.05, new Rotation2d());
    public static final Pose2d kBlueReefPosition = new Pose2d(4.5, 4.05, new Rotation2d());
    public static double kCenteringP = 0.01;
    public static double kCenteringI = 0.0;
    public static double kCenteringD = 0.0;
  }

  public static final class ModuleConstants {

    // Inversion settings
    public static final boolean kDrivingSparkFlexInverted = false;
    public static final boolean kTurningSparkFlexInverted = false;
    public static final boolean kTurningEncoderInverted = true;

    // Calculations required for driving motor conversion factors and feed forward
    public static final double kDrivingMotorFreeSpeedRps = NeoMotorConstants.kFreeSpeedRpm / 60;
    public static final double kWheelDiameterMeters = 0.1016; // Outer diameter
    public static final double kWheelCircumferenceMeters = kWheelDiameterMeters * Math.PI;
    // 45 teeth on the wheel's bevel gear, 22 teeth on the first-stage spur gear, 15
    // teeth
    public static final double kDrivingMotorReduction = 5.9; // Grabbed from website documentation
    public static final double kDriveWheelFreeSpeedRps = (kDrivingMotorFreeSpeedRps * kWheelCircumferenceMeters)
        / kDrivingMotorReduction;
    public static final double kDrivingEncoderPositionFactor = (kWheelDiameterMeters * Math.PI)
        / kDrivingMotorReduction; // meters
    public static final double kDrivingEncoderVelocityFactor = ((kWheelDiameterMeters * Math.PI)
        / kDrivingMotorReduction) / 60.0; // meters per second

    // These are P-only PIDcontrollers
    // We use close loop for drive
    public static final double kDrivingP = 0.1; //0.08;
    public static final double kDrivingI = 0.0;
    public static final double kDrivingD = 0.01; //0;
    public static final double kDrivingFF =  .00015;  //.1 / kDriveWheelFreeSpeedRps;
    public static final double kDrivingMinOutput = -1;
    public static final double kDrivingMaxOutput =  1;

    // We have to use RIO PIDcontroller for turning because of CANCoders
    public static final double kTurningP = 0.5; //0.1;
    public static final double kTurningI = 0.0;
    public static final double kTurningD = 0.01;
    public static final double kTurningFF = 0.0; //0.2850;
    public static final double kTurningMinOutput = -1;
    public static final double kTurningMaxOutput = 1;

    // Brake mode
    public static final IdleMode kDrivingMotorIdleMode = IdleMode.kBrake;
    public static final IdleMode kTurningMotorIdleMode = IdleMode.kBrake;

    // Current limits
    public static final int kDrivingMotorStallLimit = 50; //80; // amps
    public static final int kTurningMotorStallLimit = 30; //80; // amps

    // CAN BUS
    public static final String kCanBusId = "rio";
  }

  public static final class ElevatorConstants {

    public static HashMap<Integer, Double> kHeightMapCoral = new HashMap<Integer, Double>();
    public static HashMap<Integer, Double> kHeightMapAlgae = new HashMap<Integer, Double>();

    static {
      kHeightMapCoral.put(0, 0.0);
      kHeightMapCoral.put(1, 4.68);
      kHeightMapCoral.put(2, 10.4);
      kHeightMapCoral.put(3, 20.8);
      kHeightMapCoral.put(4, 37.3);
      kHeightMapCoral.put(5, 12.2);
      kHeightMapCoral.put(6, 12.2);
      kHeightMapCoral.put(7, 0.0);
      kHeightMapAlgae.put(0, 2.3);  //3.4  6.5);
      kHeightMapAlgae.put(1, 3.2);
      kHeightMapAlgae.put(2, 14.0);  //14.8
      kHeightMapAlgae.put(3, 25.0);   //26.0
      kHeightMapAlgae.put(4, 25.0);
      kHeightMapAlgae.put(5, 12.2);
      kHeightMapAlgae.put(6, 2.0);
      kHeightMapAlgae.put(7, 37.9);
    }

    // Motor IDs
    public static final int kLeaderCanID = 21;
    public static final int kFollowerCanID = 22;

    // PID Constants
    public static final double kElevatorP = 0.3;
    public static final double kElevatorI = 0;
    public static final double kElevatorD = 0;
    public static final double kElevatorFF = 0.2850;
    public static final double kElevatorMinOutput = -0.4;
    public static final double kElevatorMaxOutput = 0.4;

    // Thesholds
    public static final double kDeadBand = 0.2;  //.2    ---JNP

    // Max height of danger zone
    public static double kDangerZone = 5; // TODO Update when we get the elevator

    // Position where the manipulator can pivot safely
    public static double kSafePosition = 12.2; 

    // Current limits
    public static int kElevatorMotorStallLimit = 50;

    // Idle mode
    public static IdleMode kElevatorMotorIdleMode = IdleMode.kBrake;

    // Inverted
    public static boolean kElevatorMotorInverted = true;

    // Backdrive speed
    public static double kElevatorZeroingSpeed = -0.1;
  }

  public static final class ManipulatorConstants {
    // CAN IDs
    public static int kPivotCanId = 31;
    public static int kGamePieceCanId = 32;

    // Conversion factors
    public static double kPivotEncoderPositionFactor = 2 * Math.PI;
    public static double kPivotEncoderVelocityFactor = kPivotEncoderPositionFactor / 60;
    public static double kGamePieceEncoderPositionFactor = 1; // change once we get gear ratios
    public static double kGamePieceEncoderVelocityFactor = kGamePieceEncoderPositionFactor / 60;

    // PID values
    public static double kPivotP = 0.2;
    public static double kPivotI = 0;
    public static double kPivotD = 0;
    public static double kPivotMinOutput = -.5; //-.3;  //   JNP
    public static double kPivotMaxOutput = .5;  //.3;

    public static double kGamePieceP = .2;
    public static double kGamePieceI = 0;
    public static double kGamePieceD = 0;
    public static double kGamePieceMinOutput = -1.0;
    public static double kGamePieceMaxOutput = 1.0;

    // Current limit
    public static int kPivotMotorStallLimit = 60; //60;
    public static int kGamePieceMotorStallLimit = 100;  //100; //60;

    // Idle mode
    public static IdleMode kPivotMotorIdleMode = IdleMode.kBrake;
    public static IdleMode kGamePieceMotorIdleMode = IdleMode.kBrake;

    // Determines inversions
    public static boolean kPivotSparkFlexInverted = false;
    public static boolean kGamePieceSparkFlexInverted = false;
    public static boolean kPivotEncoderInverted = false;
    public static boolean kGamePieceEncoderInverted = false;

    // Determines threshold of pivot motor encoder
    public static double kPivotThreshold = .1;  //.4

    // Allows for sensor to read in a continuous range
    public static boolean kPivotPositionWrapping = true;

    // Motor speeds
    public static double kCoralSpeedIn = 0.1; //.5
    public static double kCoralSpeedOut = 0.2;
    public static double kCoralL1SpeedOut = 0.01;

    public static double kAlgaeIntakeSpeed = -1.0;  //-.5
    public static double kAlgaeOuttakeSpeed = 0.2; //1.0;  JNP
    public static double kBargeOuttakeSpeed = 1.0; 

    public static double kGamePieceManualSpeed = 0.8;

    // Sensor channels
    public static int kReefSensorChannel = 0;// 1;
    public static int kCoralSensorChannel = 1;// 0;

    // Absolute encoder values
    public static double kCoral = 0;
    public static double kCoralL1 = 2;  //JNP
    public static double kCoralL4 = 2;
    public static double kCoralClimb = 3;
    public static double kAlgae = 27;
    public static double kAlgaeBarge = 10.0; 

    // Pose constants for coral intake
    public static double kCoralStationZoneBlue = 2.8;
    public static double kCoralStationZoneRed = 14.7;
    public static double kPivotZeroingSpeed = -0.2;

  }

  public static final class GroundIntakeConstants {
    // CAN IDs
    public static int kExtensionCanId = 41;
    public static int kIntakeCanId = 42;

    // Conversion factor
    public static double kExtensionEncoderPositionFactor = 1; // Update when we get gear ratios
    public static double kExtensionEncoderVelocityFactor = kExtensionEncoderPositionFactor / 60;

    // PID values
    public static double kExtensionP = 0.01;
    public static double kExtensionI = 1;
    public static double kExtensionD = 1;
    public static double kExtensionMinOutput = -1;
    public static double kExtensionMaxOutput = 1;

    // Determines inversions
    public static boolean kExtensionInverted = true;
    public static boolean kIntakeInverted = false;

    // Determines idle mode and current limit
    public static IdleMode kExtensionIdleMode = IdleMode.kBrake;
    public static IdleMode kIntakeIdleMode = IdleMode.kCoast;
    public static int kExtensionStallLimit = 60;
    public static int kIntakeStallLimit = 60;  //40;  jnp

    // The positions for extending and retracting
    public static double kMaxExtension = 1; // Placeholder values, update later
    public static double kMaxRetraction = 0; // ^^^

    // Motor speed
    public static double kIntakeSpeed = .2; // TODO change direction after we get the ground intake
    public static double kExtensionSpeed = 1;

  }

  public static final class ChuteConstants {
    // CAN ID
    public static int kChuteCANID = 51;

    // Conversion factors
    public static double kChuteEncoderPositionFactor = 1; // Update when we get gear ratios
    public static double kChuteEncoderVelocityFactor = kChuteEncoderPositionFactor / 60;

    // PID constants
    public static double kChuteP = 0.05;
    public static double kChuteI = 0;
    public static double kChuteD = 0;
    public static double kChuteMinOutput = -.8;
    public static double kChuteMaxOutput = .8;

    // Determines inversion
    public static boolean kChuteInverted = false;

    // Determines Idle Mode
    public static IdleMode kChuteIdleMode = IdleMode.kBrake;

    // DEtermines current limit
    public static int kChuteStallLimit = 40;

    // Chute positions
    public static double kChuteExtendedPosition = 0;
    public static double kChuteRetractedPosition = 86;

    // Manual speed
    public static double kChuteManualSpeed = 0.8;
  }

  public static final class ClimberConstants {

    // CAN ID
    public static int kClimberCANID = 61;

    // Determines motor inversion
    public static boolean kClimberInverted = false;

    // Determines idle mode and current limit
    public static IdleMode kClimberIdleMode = IdleMode.kBrake;
    public static int kClimberStallLimit = 200;

    // The climber extending and retracting speeds
    public static double kExtendSpeed = 0.7;  //.5
    public static double kRetractSpeed = 1;
    public static double kRetractSlowlySpeed = 0.5; //.1
    public static double kClimberRetractedDeadband = -5;
    
    // Sensor DIO ports
    public static int kBeamBreak1 = 7;
    public static int kBeamBreak2 = 9;
    public static int kCageLimitSwitch1 = 2;
    public static int kCageLimitSwitch2 = 3;

    // Climber encoder fully extended
    public static double kClimberExtended = -160.0;   //-175.0;
    public static double kClimberExtendedDeadband = 5;
    public static double kClimberRetractedDeadband = -5;


    // PID constants
    public static double kClimberP = 0.15;
    public static double kClimberI = 0;
    public static double kClimberD = 0;
    public static double kClimberMinOutput = -1;
    public static double kClimberMaxOutput = 1;

    // Servo channel
    public static int kServoChannel = 9;

    // Servo Positions
    public static double kServoReleasePosition = 0.5;
    public static double kServoBrakePosition = 0.75;
  }

  public static final class OIConstants {
    // Controller ports
    public static final int kDriverControllerPort = 0;
    public static final int kOperatorControllerPort = 1;
    public static int kTestControllerPort = 2;

    // Deadband prevent very slight inputs from driving the motor
    // Reduces how twitchy it is
    public static final double kDriveDeadband = 0.25; //0.15;
    public static final double kTestDeadBandLeftY = 0.2; //0.05;
  }

  public static final class AutoConstants {

  }

  public static final class LEDConstants {
    public static final double kBlinkInterval = 0.2;
  }

  public static final class NeoMotorConstants {
    public static final double kFreeSpeedRpm = 6784;
  }

  public static final class fieldElementConstants {
    public static final double kBargeCenterX = 8.457;// measurements are in onenote, converted to meters
  }

  public static final class VisionConstants {
    public static final String kLimelightName = "limelight";
  }

  public static final class PathFindingConstants {

    public static HashMap<Integer, Pose2d> kRightReefMap = new HashMap<Integer, Pose2d>();
    public static HashMap<Integer, Pose2d> kLeftReefMap = new HashMap<Integer, Pose2d>();

    static {
      kLeftReefMap.put(6, new Pose2d(13.6, 2.7, Rotation2d.fromDegrees(120)));
      kLeftReefMap.put(7, new Pose2d(14.4, 3.86, Rotation2d.fromDegrees(180)));
      kLeftReefMap.put(8, new Pose2d(13.9, 5.1, Rotation2d.fromDegrees(-120)));
      kLeftReefMap.put(9, new Pose2d(12.5, 5.3, Rotation2d.fromDegrees(-60)));
      kLeftReefMap.put(10, new Pose2d(11.7,4.2, Rotation2d.fromDegrees(0)));
      kLeftReefMap.put(11, new Pose2d(12.2, 2.9, Rotation2d.fromDegrees(60)));
      kLeftReefMap.put(17, new Pose2d(3.6, 2.9, Rotation2d.fromDegrees(60)));
      kLeftReefMap.put(18, new Pose2d(3.1,4.2, Rotation2d.fromDegrees(0)));
      kLeftReefMap.put(19, new Pose2d(3.9, 5.3, Rotation2d.fromDegrees(-60)));
      kLeftReefMap.put(20, new Pose2d(5.3, 5.1, Rotation2d.fromDegrees(-120)));
      kLeftReefMap.put(21, new Pose2d(5.8, 3.86, Rotation2d.fromDegrees(180)));
      kLeftReefMap.put(22, new Pose2d(5, 2.7, Rotation2d.fromDegrees(120)));

      kRightReefMap.put(6, new Pose2d(13.9, 2.9, Rotation2d.fromDegrees(120)));
      kRightReefMap.put(7, new Pose2d(14.4, 4.2, Rotation2d.fromDegrees(180)));
      kRightReefMap.put(8, new Pose2d(13.6, 5.3, Rotation2d.fromDegrees(-120)));
      kRightReefMap.put(9, new Pose2d(12.2, 5.1, Rotation2d.fromDegrees(-60)));
      kRightReefMap.put(10, new Pose2d(11.7,3.86,Rotation2d.fromDegrees(0)));
      kRightReefMap.put(11, new Pose2d(12.4, 2.7, Rotation2d.fromDegrees(60)));
      kRightReefMap.put(17, new Pose2d(3.9, 2.7, Rotation2d.fromDegrees(60)));
      kRightReefMap.put(18, new Pose2d(3.1,3.86,Rotation2d.fromDegrees(0)));
      kRightReefMap.put(19, new Pose2d(3.6, 5.1, Rotation2d.fromDegrees(-60)));
      kRightReefMap.put(20, new Pose2d(5, 5.3, Rotation2d.fromDegrees(-120)));
      kRightReefMap.put(21, new Pose2d(5.8, 4.2, Rotation2d.fromDegrees(180)));
      kRightReefMap.put(22, new Pose2d(5.3, 2.9, Rotation2d.fromDegrees(120)));
    }

    public static final PathConstraints constraints = new PathConstraints(4, 2.0, Math.toRadians(540), Math.toRadians(720));
  
    public static final int kLeft = 0;
    public static final int kRight = 1;
  }
}
