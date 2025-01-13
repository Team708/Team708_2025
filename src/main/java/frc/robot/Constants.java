// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
// import com.revrobotics.Spark.SparkFlex.IdleMode;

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
    public static final double kMaxSpeedMetersPerSecond = 2;
    public static final double kMaxAngularSpeed = 2 * Math.PI; // radians per second

    // Chassis dimensions configuration
    // Distance between centers of right and left wheels on robot
    public static final double kTrackWidth = Units.inchesToMeters(10.5);
    // Distance between front and back wheels on robot
    public static final double kWheelBase = Units.inchesToMeters(10.5);
    public static final SwerveDriveKinematics kDriveKinematics = new SwerveDriveKinematics(
        new Translation2d(kWheelBase / 2, -kTrackWidth / 2), //no -
        new Translation2d(kWheelBase / 2, kTrackWidth / 2), //-
        new Translation2d(-kWheelBase / 2, -kTrackWidth / 2),// no -
        new Translation2d(-kWheelBase / 2, kTrackWidth / 2));  //-

    // Angular offsets, we set these using the CANcoders instead
    public static final double kFrontLeftChassisAngularOffset = 0.0;
    public static final double kFrontRightChassisAngularOffset =0.0;
    public static final double kBackLeftChassisAngularOffset = 0.0;
    public static final double kBackRightChassisAngularOffset = 0.0;

    // SPARK FLEX CAN IDs
    public static final int kFrontLeftDrivingCanId = 13; //14;
    public static final int kFrontRightDrivingCanId = 14; //12;
    public static final int kRearLeftDrivingCanId = 11; //13;
    public static final int kRearRightDrivingCanId = 12; //11;

    public static final int kFrontLeftTurningCanId = 17; //18;
    public static final int kFrontRightTurningCanId = 18; //16;
    public static final int kRearLeftTurningCanId = 15; //17;
    public static final int kRearRightTurningCanId = 16; //15;

    public static final boolean kFrontLeftDrivingInverted = false;
    public static final boolean kFrontRightDrivingInverted = false;
    public static final boolean kRearLeftDrivingInverted = false;
    public static final boolean kRearRightDrivingInverted = false;

    public static final boolean kFrontLeftTurningInverted = false;
    public static final boolean kFrontRightTurningInverted = false;
    public static final boolean kRearLeftTurningInverted = false;
    public static final boolean kRearRightTurningInverted = false;

    public static final boolean kFrontLeftTurningEncoderInverted = true;
    public static final boolean kFrontRightTurningEncoderInverted = true;
    public static final boolean kRearLeftTurningEncoderInverted = true;
    public static final boolean kRearRightTurningEncoderInverted = true;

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
  }

  public static final class ModuleConstants {

    // Inversion settings
    public static final boolean kDrivingSparkFlexInverted = false;
    public static final boolean kTurningSparkFlexInverted = false;
    public static final boolean kTurningEncoderInverted = true;

    // Calculations required for driving motor conversion factors and feed forward
    public static final double kDrivingMotorFreeSpeedRps = NeoMotorConstants.kFreeSpeedRpm / 60;
    public static final double kWheelDiameterMeters = 0.1016; //Outer diameter
    public static final double kWheelCircumferenceMeters = kWheelDiameterMeters * Math.PI;
    // 45 teeth on the wheel's bevel gear, 22 teeth on the first-stage spur gear, 15 teeth
    public static final double kDrivingMotorReduction = 5.9; // Grabbed from website documentation
    public static final double kDriveWheelFreeSpeedRps = (kDrivingMotorFreeSpeedRps * kWheelCircumferenceMeters)
        / kDrivingMotorReduction;
    public static final double kDrivingEncoderPositionFactor = (kWheelDiameterMeters * Math.PI)
        / kDrivingMotorReduction; // meters
    public static final double kDrivingEncoderVelocityFactor = ((kWheelDiameterMeters * Math.PI)
        / kDrivingMotorReduction) / 60.0; // meters per second

    // These are P-only PIDcontrollers
    // We use close loop for drive
    public static final double kDrivingP = 0.08;
    public static final double kDrivingI = 0;
    public static final double kDrivingD = 0;
    public static final double kDrivingFF = 1 / kDriveWheelFreeSpeedRps;
    public static final double kDrivingMinOutput = -1;
    public static final double kDrivingMaxOutput = 1;

    // We have to use RIO PIDcontroller for turning because of CANCoders
    public static final double kTurningP = 0.1;
    public static final double kTurningI = 0;
    public static final double kTurningD = 0;
    public static final double kTurningFF = 0.2850;
    public static final double kTurningMinOutput = -1;
    public static final double kTurningMaxOutput = 1;

    // Brake mode
    public static final IdleMode kDrivingMotorIdleMode = IdleMode.kBrake;
    public static final IdleMode kTurningMotorIdleMode = IdleMode.kBrake;

    // Current limits
    public static final int kDrivingMotorStallLimit = 50; // amps
    public static final int kTurningMotorStallLimit = 20; // amps

    // CAN BUS
    public static final String kCanBusId = "rio";
  }

  public static final class OIConstants {
    public static final int kDriverControllerPort = 0;
    // Deadband prevent very slight inputs from driving the motor
    // Reduces how twitchy it is
    public static final double kDriveDeadband = 0.15;
  }

  public static final class AutoConstants {

  }

  public static final class NeoMotorConstants {
    public static final double kFreeSpeedRpm = 6784;
  }
}
