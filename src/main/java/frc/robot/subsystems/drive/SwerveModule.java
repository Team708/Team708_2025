// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.drive;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import frc.robot.Constants.ModuleConstants;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.AbsoluteEncoder;


public class SwerveModule {
    // Define the actual motor controllers
    private final SparkFlex m_drivingSparkFlex;
    private final SparkFlexConfig m_drivingConfig;
    private final SparkFlex m_turningSparkFlex;
    private final SparkFlexConfig m_turningConfig;

    // Define IDs
    private final int m_drivingID;
    private final int m_turningID;

    // Encoders
    private final RelativeEncoder m_drivingEncoder;
    private final AbsoluteEncoder m_turningEncoder;

    //PID Controllers
    private final SparkClosedLoopController m_drivingClosedLoopController;
    private final PIDController m_turningPIDController;

    //Angular offset, assuming it isn't set on the REV HexEncoder
    private double m_chassisAngularOffset = 0;

    // Initialize to off state with 0 speed 0 angle
    private SwerveModuleState m_desiredState = new SwerveModuleState(0.0, new Rotation2d());
    
    /**
   * Constructs a MAXSwerveModule and configures the driving and turning motor,
   * encoder, and PID controller. This configuration is specific to the REV
   * MAXSwerve Module built with NEOs, SPARKS MAX, and a Through Bore
   * Encoder.
   */
  public SwerveModule(int drivingCANId, int turningCANId, double turningCANCoderOffset) {
    // Motor and config definitions
    m_drivingSparkFlex = new SparkFlex(drivingCANId, MotorType.kBrushless);
    m_drivingConfig = new SparkFlexConfig();
    m_turningSparkFlex = new SparkFlex(turningCANId, MotorType.kBrushless);
    m_turningConfig = new SparkFlexConfig();

    // Setup encoders
    m_drivingEncoder = m_drivingSparkFlex.getEncoder();
    m_turningEncoder = m_turningSparkFlex.getAbsoluteEncoder();
    
    // Setup PID Controllers
    // Closed loop feedback PIDControllers
    m_drivingClosedLoopController = m_drivingSparkFlex.getClosedLoopController();
    // This Controller uses an abs encoder, and so we set it up using WPILib
    m_turningPIDController = new PIDController(
        ModuleConstants.kTurningP,
        ModuleConstants.kTurningI,
        ModuleConstants.kTurningD);
    // Continous input is required so functions work even going past 180 degrees
    m_turningPIDController.enableContinuousInput(0, 2*Math.PI);

    // Spark inversion
    m_drivingConfig.inverted(ModuleConstants.kDrivingSparkFlexInverted);
    m_turningConfig.inverted(ModuleConstants.kTurningSparkFlexInverted);

    /**
     * Apply poxsition and velocity conversion factors for the driving encoder. The
     * native units for position and velocity are rotations and RPM, respectively,
     * but we want meters and meters per second to use with WPILib's swerve APIs.
     */
    m_drivingConfig.encoder
        .positionConversionFactor(ModuleConstants.kDrivingEncoderPositionFactor)
        .velocityConversionFactor(ModuleConstants.kDrivingEncoderVelocityFactor);

    // Set the PID gains for the driving motor
    m_drivingConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        //Closed Loop slot defaults to slot 0
        .p(ModuleConstants.kDrivingP)
        .i(ModuleConstants.kDrivingI)
        .d(ModuleConstants.kDrivingD)
        .outputRange(ModuleConstants.kDrivingMinOutput, 
            ModuleConstants.kDrivingMaxOutput);

    // Set idle modes and current limits
    m_drivingConfig.idleMode(ModuleConstants.kDrivingMotorIdleMode);
    m_turningConfig.idleMode(ModuleConstants.kTurningMotorIdleMode);
    m_drivingConfig.smartCurrentLimit(ModuleConstants.kDrivingMotorStallLimit);
    m_turningConfig.smartCurrentLimit(ModuleConstants.kTurningMotorStallLimit);

    // Configure the REV HexEncoder
    m_turningConfig.absoluteEncoder
        .inverted(ModuleConstants.kTurningEncoderInverted)
        .zeroOffset(turningCANCoderOffset);
            
    // Write configs
    m_drivingSparkFlex.configure(m_drivingConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_turningSparkFlex.configure(m_turningConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Zero positions
    m_desiredState.angle = new Rotation2d(m_turningEncoder.getPosition());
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
    SmartDashboard.putNumber(m_turningID + " turning encoder", m_turningEncoder.getPosition());

    // Apply chassis angular offset to the desired state.
    SwerveModuleState correctedDesiredState = new SwerveModuleState();
    correctedDesiredState.speedMetersPerSecond = desiredState.speedMetersPerSecond;
    correctedDesiredState.angle = desiredState.angle.plus(Rotation2d.fromRadians(m_chassisAngularOffset));

    // Optimize the reference state to avoid spinning further than 90 degrees.
    correctedDesiredState.optimize(new Rotation2d(getPosition().angle.getRadians()));
    
    // Command driving and turning SPARKS MAX towards their respective setpoints.
    m_drivingClosedLoopController.setReference(correctedDesiredState.speedMetersPerSecond, ControlType.kVelocity);

    // Calculate the turning motor output from the turning PID controller.
    final double turnOutput = m_turningPIDController.calculate(
        getPosition().angle.getRadians(), correctedDesiredState.angle.getRadians());

    // Set the turning motor to this output value
    m_turningSparkFlex.set(turnOutput);

    m_desiredState = desiredState;

    // Publish some data
    SmartDashboard.putNumber(m_turningID + " turn voltage", m_turningSparkFlex.getBusVoltage());
    SmartDashboard.putNumber(m_drivingID + " drive voltage", m_drivingSparkFlex.getBusVoltage());
    SmartDashboard.putNumber(m_turningID + " turn rpm", m_turningEncoder.getVelocity());
    SmartDashboard.putNumber(m_turningID + " drive rpm", m_drivingEncoder.getVelocity());
  }

    /** Zeroes all the SwerveModule encoders. */
  public void resetEncoders() {
    m_drivingEncoder.setPosition(0);
  }

  /**
   * Take the absoluate position normalized and convert to radians
   * Returns value normalized to -PI to PI
   * @return Radians of the absoluate position
   */
  public Double getAbsolutePositionRadians() {
    double absPosNormalized = m_turningEncoder.getPosition();
    return absPosNormalized * 2 * Math.PI;
  }
}
