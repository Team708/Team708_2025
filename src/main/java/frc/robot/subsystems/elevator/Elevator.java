package frc.robot.subsystems.elevator;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.ElevatorConstants;
import frc.robot.Constants.ModuleConstants;

public class Elevator extends SubsystemBase{
  //change names
  private final SparkFlex m_Leader;
  private final SparkFlex m_Follower;
  private final SparkFlexConfig m_LeaderConfig;
  private final SparkFlexConfig m_FollowerConfig;

  // Encoders, change names
  private final RelativeEncoder m_LeaderEncoder;

  // PID Controllers, grab off leader
  private final SparkClosedLoopController m_ElevatorPID;
  
  public Elevator()
  {
    m_Leader = new SparkFlex(Constants.ElevatorConstants.kMasterID, MotorType.kBrushless);
    m_LeaderConfig = new SparkFlexConfig();
    m_Follower = new SparkFlex(Constants.ElevatorConstants.kSlaveID, MotorType.kBrushless);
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

    m_FollowerConfig.follow(Constants.ElevatorConstants.kMasterID);

    m_Leader.configure(m_LeaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_Follower.configure(m_FollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }
  //can do this later
  public void operateByController()
  {
    //
  }
  
  public void moveToPos(double desiredPos)
  {
    m_ElevatorPID.setReference(desiredPos, ControlType.kPosition);
  }

  public double getCurrentPos()
  {
    return m_LeaderEncoder.getPosition();
  }

  public void moveToNormalPos()
  {
    m_ElevatorPID.setReference(ElevatorConstants.kdrivingPos, ControlType.kPosition);
  }

  public boolean endCheck(double desiredPos)
  {
    double difference = desiredPos - this.getCurrentPos();
    if(difference < ElevatorConstants.kDeadBand)
    {
        return true;
    } 
    return false;
  }



  
}
