// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.drive;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import com.revrobotics.CANSparkMax;
import com.revrobotics.CANSparkLowLevel.MotorType;
import com.revrobotics.SparkPIDController;
import com.revrobotics.RelativeEncoder;
import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.signals.AbsoluteSensorRangeValue;
import com.ctre.phoenix6.signals.SensorDirectionValue;

import frc.robot.Constants.ModuleConstants;

public class SwerveModule {
  // Define the actual motor controllers
  private final CANSparkMax m_drivingSparkMax;
  private final CANSparkMax m_turningSparkMax;

  // Define IDs
  private final int m_drivingID;
  private final int m_turningID;

  // Encoders
  private final RelativeEncoder m_drivingEncoder;
  private final CANcoder m_turningEncoder;

  // PID Controllers
  private final SparkPIDController m_drivingPIDController;
  private final PIDController m_turningPIDController;

  // Angular offset not really used, we set in CANCoders
  private double m_chassisAngularOffset = 0;

  // Initialize to off state with 0 speed 0 angle
  private SwerveModuleState m_desiredState = new SwerveModuleState(0.0, new Rotation2d());

  /**
   * Constructs a MAXSwerveModule and configures the driving and turning motor,
   * encoder, and PID controller. This configuration is specific to the REV
   * MAXSwerve Module built with NEOs, SPARKS MAX, and a Through Bore
   * Encoder.
   */
  public SwerveModule(int drivingCANId, int turningCANId, int turningCANCoderId, double turningCANCoderOffset) {
    m_drivingSparkMax = new CANSparkMax(drivingCANId, MotorType.kBrushless);
    m_turningSparkMax = new CANSparkMax(turningCANId, MotorType.kBrushed);

    // Setup encoders
    m_drivingEncoder = m_drivingSparkMax.getEncoder();
    m_turningEncoder = new CANcoder(turningCANCoderId, ModuleConstants.kCanBusId);

    // Setup PID Controllers
    // Closed loop feedback PIDController for driving
    m_drivingPIDController = m_drivingSparkMax.getPIDController();
    // RIO PIDController for turning, required because we use CANCoder
    m_turningPIDController = new PIDController(ModuleConstants.kTurningP,
        ModuleConstants.kTurningI,
        ModuleConstants.kTurningD);
    // Continuous input is required so if we go past 180 degrees
    // it doesn't break
    m_turningPIDController.enableContinuousInput(-Math.PI, Math.PI);
    m_drivingPIDController.setFeedbackDevice(m_drivingEncoder);
    // Just depends on physical setup
    m_drivingSparkMax.setInverted(ModuleConstants.kDrivingEncoderInverted);
    m_turningSparkMax.setInverted(ModuleConstants.kTurningEncoderInverted);

    // Apply poxsition and velocity conversion factors for the driving encoder. The
    // native units for position and velocity are rotations and RPM, respectively,
    // but we want meters and meters per second to use with WPILib's swerve APIs.
    m_drivingEncoder.setPositionConversionFactor(ModuleConstants.kDrivingEncoderPositionFactor);
    m_drivingEncoder.setVelocityConversionFactor(ModuleConstants.kDrivingEncoderVelocityFactor);

    // Set the PID gains for the driving motor.
    m_drivingPIDController.setP(ModuleConstants.kDrivingP);
    m_drivingPIDController.setI(ModuleConstants.kDrivingI);
    m_drivingPIDController.setD(ModuleConstants.kDrivingD);
    m_drivingPIDController.setFF(ModuleConstants.kDrivingFF);
    m_drivingPIDController.setOutputRange(ModuleConstants.kDrivingMinOutput,
        ModuleConstants.kDrivingMaxOutput);

    // Set idle modes and current limits
    // Idle modes pretty much have one option..
    m_drivingSparkMax.setIdleMode(ModuleConstants.kDrivingMotorIdleMode);
    m_turningSparkMax.setIdleMode(ModuleConstants.kTurningMotorIdleMode);
    m_drivingSparkMax.setSmartCurrentLimit(ModuleConstants.kDrivingMotorCurrentLimit);
    m_turningSparkMax.setSmartCurrentLimit(ModuleConstants.kTurningMotorCurrentLimit);

    // Configure the CANcoder
    CANcoderConfiguration configs = new CANcoderConfiguration();
    // -0.5 to 0.5
    configs.MagnetSensor.AbsoluteSensorRange = AbsoluteSensorRangeValue.Signed_PlusMinusHalf;
    configs.MagnetSensor.SensorDirection = SensorDirectionValue.CounterClockwise_Positive;
    // Magnet angular offset of the encoder, required because each encoder will have a different
    // absolute position from what we consider 'forward' on the robot
    configs.MagnetSensor.MagnetOffset = turningCANCoderOffset;

    // Write these configs to the CANcoder
    m_turningEncoder.getConfigurator().apply(configs);

    // Save the SPARK MAX configurations. If a SPARK MAX browns out during
    // operation, it will maintain the above configurations.
    m_drivingSparkMax.burnFlash();
    m_turningSparkMax.burnFlash();

    // Zero positions
    m_desiredState.angle = new Rotation2d(m_turningEncoder.getPosition().getValue());
    m_drivingEncoder.setPosition(0);

    // IDs
    m_drivingID = drivingCANId;
    m_turningID = turningCANId;
  }

  /**
   * Returns the current state of the module.
   *
   * @return The current state of the module.
   */
  public SwerveModuleState getState() {
    // Apply chassis angular offset to the encoder position to get the position
    // relative to the chassis.
    return new SwerveModuleState(m_drivingEncoder.getVelocity(),
        new Rotation2d(getAbsolutePositionRadians() - m_chassisAngularOffset));
  }

  /**
   * Returns the current position of the module.
   *
   * @return The current position of the module.
   */
  public SwerveModulePosition getPosition() {
    // Apply chassis angular offset to the encoder position to get the position
    // relative to the chassis.
    return new SwerveModulePosition(
        m_drivingEncoder.getPosition(),
        new Rotation2d(getAbsolutePositionRadians() - m_chassisAngularOffset));
  }

  /**
   * Sets the desired state for the module.
   *
   * @param desiredState Desired state with speed and angle.
   */
  public void setDesiredState(SwerveModuleState desiredState) {
    // Apply chassis angular offset to the desired state.
    SwerveModuleState correctedDesiredState = new SwerveModuleState();
    correctedDesiredState.speedMetersPerSecond = desiredState.speedMetersPerSecond;
    correctedDesiredState.angle = desiredState.angle.plus(Rotation2d.fromRadians(m_chassisAngularOffset));

    // Optimize the reference state to avoid spinning further than 90 degrees.
    SwerveModuleState optimizedDesiredState = SwerveModuleState.optimize(correctedDesiredState,
        new Rotation2d(getPosition().angle.getRadians()));

    // Command driving and turning SPARKS MAX towards their respective setpoints.
    m_drivingPIDController.setReference(optimizedDesiredState.speedMetersPerSecond, CANSparkMax.ControlType.kVelocity);

    // Calculate the turning motor output from the turning PID controller.
    final double turnOutput = m_turningPIDController.calculate(
        getPosition().angle.getRadians(), optimizedDesiredState.angle.getRadians());

    // Set the turning motor to this output value
    m_turningSparkMax.set(turnOutput);

    m_desiredState = desiredState;

    // Publish some data
    SmartDashboard.putNumber(m_turningID + " turn voltage", m_turningSparkMax.getBusVoltage());
    SmartDashboard.putNumber(m_drivingID + " drive voltage", m_drivingSparkMax.getBusVoltage());
    SmartDashboard.putNumber(m_turningID + " turn rpm", m_turningEncoder.getVelocity().getValue());
    SmartDashboard.putNumber(m_turningID + " drive rpm", m_drivingEncoder.getVelocity());
  }

  /** Zeroes all the SwerveModule encoders. */
  public void resetEncoders() {
    m_drivingEncoder.setPosition(0);
  }

  /**
   * Take the absoluate position normalized and convert to radians
   * @return Radians of the absoluate position
   */
  public Double getAbsolutePositionRadians() {
    double absPosNormalized = m_turningEncoder.getAbsolutePosition().getValueAsDouble();
    return absPosNormalized * 2 * Math.PI;
  }
}
