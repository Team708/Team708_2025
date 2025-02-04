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

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ModuleConstants;

public class Elevator extends SubsystemBase {
  // Motors and configs
  private final SparkFlex m_Leader;
  private final SparkFlexConfig m_LeaderConfig;
  private final SparkFlex m_Follower;
  private final SparkFlexConfig m_FollowerConfig;

  // Encoders
  private final RelativeEncoder m_LeaderEncoder;

  // PID Controllers, grab off leader
  private final SparkClosedLoopController m_ElevatorPID;

  // Limit switch
  private final SparkLimitSwitch m_bottomLimit;

  public Elevator() {
    // Setup Motors
    m_Leader = new SparkFlex(Constants.ElevatorConstants.kLeaderCanID, MotorType.kBrushless);
    m_LeaderConfig = new SparkFlexConfig();
    m_Follower = new SparkFlex(Constants.ElevatorConstants.kFollowerCanID, MotorType.kBrushless);
    m_FollowerConfig = new SparkFlexConfig();

    // Setup encoders
    m_LeaderEncoder = m_Leader.getEncoder();

    // Setup PID Controllers
    // Closed loop feedback PIDControllers
    m_ElevatorPID = m_Leader.getClosedLoopController();

    m_LeaderConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        // Closed Loop slot defaults to slot 0
        .p(ElevatorConstants.kElevatorP)
        .i(ElevatorConstants.kElevatorI)
        .d(ElevatorConstants.kElevatorD)
        .outputRange(ElevatorConstants.kElevatorMinOutput,
            ElevatorConstants.kElevatorMaxOutput);

    m_LeaderConfig.idleMode(ModuleConstants.kDrivingMotorIdleMode);
    m_LeaderConfig.smartCurrentLimit(ModuleConstants.kDrivingMotorStallLimit);

    m_FollowerConfig.follow(Constants.ElevatorConstants.kLeaderCanID);

    m_Leader.configure(m_LeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_Follower.configure(m_FollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Define limit switch
    m_bottomLimit = m_Leader.getReverseLimitSwitch();
    //when this is on, the driver will only have to drive the robot, the "shooting" will be taken 
    //care of by the robot
  }

  @Override
  public void periodic() {
    if (m_bottomLimit.isPressed()) {
      m_LeaderEncoder.setPosition(0);
    }
  }

  // Move to position using close loop pid controller
  public void moveToPosition(double desiredPosition) {
    m_ElevatorPID.setReference(desiredPosition, ControlType.kPosition);
  }

  // Get current position off encoder
  public double getCurrentPosition() {
    return m_LeaderEncoder.getPosition();
  }

  public void stopElevator() {
    m_Leader.stopMotor();
  }

  // Check if we've moved to our desired position.
  public boolean endCheck(double desiredPosition) {
    double difference = desiredPosition - this.getCurrentPosition();
    if (difference < ElevatorConstants.kDeadBand) {
      return true;
    }
    return false;
  }

  // Checks if manipulator is in the danger zone
  public boolean isSafe() {
    return (getCurrentPosition() > ElevatorConstants.kDangerZone);
  }
}
