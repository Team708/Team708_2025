package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.sim.SparkAbsoluteEncoderSim;
import com.revrobotics.sim.SparkAnalogSensorSim;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import frc.robot.Constants.ManipulatorConstants;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Manipulator extends SubsystemBase {
    // Motors
    private final SparkFlex m_pivotSparkFlex;
    private final SparkFlexConfig m_pivotConfig;
    // Referring to coral and algae manipulator (moon)
    private final SparkFlex m_gamePieceSparkFlex;
    private final SparkFlexConfig m_gamePieceConfig;

    private final RelativeEncoder m_pivotEncoder;

    private final SparkClosedLoopController m_pivotClosedLoopController;
    // Insert game piece sensor


    public Manipulator(){
        // Creates motors and configs
        m_pivotSparkFlex = new SparkFlex(ManipulatorConstants.kPivotCANID, MotorType.kBrushless);
        m_pivotConfig = new SparkFlexConfig();
        m_gamePieceSparkFlex = new SparkFlex(ManipulatorConstants.kGamePieceCANID, MotorType.kBrushless);
        m_gamePieceConfig = new SparkFlexConfig();

        // Creates encoder
        m_pivotEncoder = m_pivotSparkFlex.getEncoder();

        // Creates ClosedLoop Controller
        m_pivotClosedLoopController = m_pivotSparkFlex.getClosedLoopController();

        m_pivotConfig.inverted(ManipulatorConstants.kPivotSparkFlexInverted);

        m_pivotConfig.encoder
            .positionConversionFactor(ManipulatorConstants.kPivotEncoderPositionFactor)
            .velocityConversionFactor(ManipulatorConstants.kPivotEncoderVelocityFactor);

        // PID controller config
        m_pivotConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
            .p(ManipulatorConstants.kPivotP)
            .i(ManipulatorConstants.kPivotI)
            .d(ManipulatorConstants.kPivotD)
            .outputRange(ManipulatorConstants.kPivotMinOutput,
                ManipulatorConstants.kPivotMaxOutput);

        m_pivotConfig.idleMode(ManipulatorConstants.kPivotMotorIdleMode);

        m_pivotConfig.smartCurrentLimit(ManipulatorConstants.kPivotMotorStallLimit);

    }

    public void pivotToPosition(){

    }

    public void intakeCoral(){

    }

    public void outtakeCoral(){

    }

    public void intakeAlgae(){

    }

    public void outtakeAlgae(){

    }

    public void stopPivotMotor(){

    }

    public void stopGamePieceMotor(){
        
    }

    // Make function for detecting game pieces
}
