package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ElevatorConstants;

public class Elevator extends SubsystemBase {
  // Motors and configs
  private final SparkFlex m_leader;
  private final SparkFlexConfig m_leaderConfig;
  private final SparkFlex m_follower;
  private final SparkFlexConfig m_followerConfig;

  // Encoders
  private final RelativeEncoder m_leaderEncoder;

  // PID Controllers, grab off leader
  private final SparkClosedLoopController m_elevatorPID;

  // Limit switch
  private final SparkLimitSwitch m_bottomLimit;

  private Integer level = 0;

  public Elevator() {
    // Setup Motors
    m_leader = new SparkFlex(ElevatorConstants.kLeaderCanID, MotorType.kBrushless);
    m_leaderConfig = new SparkFlexConfig();
    m_follower = new SparkFlex(ElevatorConstants.kFollowerCanID, MotorType.kBrushless);
    m_followerConfig = new SparkFlexConfig();


    // Setup encoders
    m_leaderEncoder = m_leader.getEncoder();

    // Setup PID Controllers
    // Closed loop feedback PIDControllers
    m_elevatorPID = m_leader.getClosedLoopController();

    m_leaderConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        // Closed Loop slot defaults to slot 0
        .p(ElevatorConstants.kElevatorP)
        .i(ElevatorConstants.kElevatorI)
        .d(ElevatorConstants.kElevatorD)
        .outputRange(ElevatorConstants.kElevatorMinOutput,
            ElevatorConstants.kElevatorMaxOutput);

    m_leaderConfig.idleMode(ElevatorConstants.kElevatorMotorIdleMode);
    m_leaderConfig.smartCurrentLimit(ElevatorConstants.kElevatorMotorStallLimit);
    m_leaderConfig.inverted(ElevatorConstants.kElevatorMotorInverted);


    m_followerConfig.follow(ElevatorConstants.kLeaderCanID, true);

    m_leader.configure(m_leaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_follower.configure(m_followerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Define limit switch
    m_bottomLimit = m_leader.getReverseLimitSwitch();
  }

  @Override
  public void periodic() {
    if (m_bottomLimit.isPressed()) {
      m_leaderEncoder.setPosition(0);
    }
    // SmartDashboard.putNumber("Elevator Encoder: ", m_leaderEncoder.getPosition());
    SmartDashboard.putBoolean("Elevator bottom limit reached: ", m_bottomLimit.isPressed());
    // SmartDashboard.putNumber("Elevator Applied Output", m_leader.getAppliedOutput());
    // SmartDashboard.putBoolean("Elevator in motion", isInMotion());
  }

  // Move to position using close loop pid controller
  public void moveToPosition(double desiredPosition) {
    m_elevatorPID.setReference(desiredPosition, ControlType.kPosition);
  }

  public void setMotor(double speed) {
    m_leader.set(speed);
  }

  public void setLevel(Integer lev) {
    level = lev;
  }

  public Integer getLevel() {
    return level;
  }

  // Get current position off encoder
  public double getCurrentPosition() {
    return m_leaderEncoder.getPosition();
  }

  public void stopElevator() {
    m_leader.stopMotor();
  }
  
  // Check if we've moved to our desired position.
  public boolean endCheck(double desiredPosition) {
    double difference = desiredPosition - this.getCurrentPosition();
    if (Math.abs(difference) < ElevatorConstants.kDeadBand) {
      return true;
    }
    return false;
  }

  // Checks if manipulator is in the danger zone
  public boolean isSafe() {
    return (getCurrentPosition() > ElevatorConstants.kDangerZone);
  }

  public boolean isInMotion() {
    return Math.abs(m_leader.getAppliedOutput()) >= 0.1;
  }
}
