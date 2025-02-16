package frc.robot.subsystems;

import frc.robot.Constants.GroundIntakeConstants;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class GroundIntake extends SubsystemBase {
    // motors and configs
    private final SparkFlex m_extensionSparkFlex;
    private final SparkFlexConfig m_extensionConfig;
    private final SparkFlex m_intakeSparkMax;
    private final SparkFlexConfig m_intakeConfig;

    // Encoder
    private final RelativeEncoder m_extensionEncoder;

    // Limit switch
    private final SparkLimitSwitch m_extendLimitSwitch;
    private final SparkLimitSwitch m_retractLimitSwitch;

    // Closed loop controller
    private final SparkClosedLoopController m_extensionClosedLoopController;

    public GroundIntake() {
        // Creates motors and configs
        m_extensionSparkFlex = new SparkFlex(GroundIntakeConstants.kExtensionCanId, MotorType.kBrushless);
        m_extensionConfig = new SparkFlexConfig();
        m_intakeSparkMax = new SparkFlex(GroundIntakeConstants.kIntakeCanId, MotorType.kBrushless);
        m_intakeConfig = new SparkFlexConfig();

        // Creates encoder
        m_extensionEncoder = m_extensionSparkFlex.getEncoder();

        // Creates limit switches
        m_extendLimitSwitch = m_extensionSparkFlex.getForwardLimitSwitch(); // Find correct directions after tesing
        m_retractLimitSwitch = m_extensionSparkFlex.getReverseLimitSwitch(); // ^^^

        // Creates closed loop controller
        m_extensionClosedLoopController = m_extensionSparkFlex.getClosedLoopController();

        // Applies position and conversion factors
        m_extensionConfig.encoder
                .positionConversionFactor(GroundIntakeConstants.kExtensionEncoderPositionFactor)
                .velocityConversionFactor(GroundIntakeConstants.kExtensionEncoderVelocityFactor);

        // Sets PID gains for motors
        m_extensionConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                .p(GroundIntakeConstants.kExtensionP)
                .i(GroundIntakeConstants.kExtensionI)
                .d(GroundIntakeConstants.kExtensionD)
                .outputRange(GroundIntakeConstants.kExtensionMinOutput, GroundIntakeConstants.kExtensionMaxOutput);

        // Determines motor inversion
        m_extensionConfig.inverted(GroundIntakeConstants.kExtensionInverted);
        m_intakeConfig.inverted(GroundIntakeConstants.kIntakeInverted);

        // Determines motor idle mode (coast or brake)
        m_extensionConfig.idleMode(GroundIntakeConstants.kExtensionIdleMode);
        m_intakeConfig.idleMode(GroundIntakeConstants.kIntakeIdleMode);

        // Determines current limit
        m_extensionConfig.smartCurrentLimit(GroundIntakeConstants.kExtensionStallLimit);
        m_intakeConfig.smartCurrentLimit(GroundIntakeConstants.kIntakeStallLimit);

        // Writes config
        m_extensionSparkFlex.configure(m_extensionConfig, ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters);
        m_intakeSparkMax.configure(m_intakeConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    @Override
    public void periodic(){
        SmartDashboard.putNumber("Ground Intake Extend Encoder: ", m_extensionEncoder.getPosition());
        SmartDashboard.putBoolean("Ground Intake Extended: ", isExtended());
        SmartDashboard.putBoolean("Ground Intake Retracted: ", isRetracted());
    }

    public void extend() {
        m_extensionClosedLoopController.setReference(GroundIntakeConstants.kMaxExtension, ControlType.kPosition);
    }

    public void retract() {
        m_extensionClosedLoopController.setReference(GroundIntakeConstants.kMaxRetraction, ControlType.kPosition);
    }

    public void manualExtend() {
        m_extensionSparkFlex.set(GroundIntakeConstants.kExtensionSpeed);
    }

    public void manualRetract() {
        m_extensionSparkFlex.set(GroundIntakeConstants.kExtensionSpeed * -1);
    }

    public void stopExtensionMotor() {
        // Stops motor and closed loop
        m_extensionSparkFlex.stopMotor();
    }

    public void stopIntakeMotor() {
        // Stops motor and closed loop
        m_intakeSparkMax.stopMotor();
    }

    public void intakeAlgae() {
        m_extensionSparkFlex.set(GroundIntakeConstants.kIntakeSpeed);
    }

    public void outtakeAlgae() {
        m_extensionSparkFlex.set(GroundIntakeConstants.kIntakeSpeed * -1);
    }

    public boolean isExtended() {
        return m_extendLimitSwitch.isPressed();
    }

    public boolean isRetracted() {
        return m_retractLimitSwitch.isPressed();
    }
}
