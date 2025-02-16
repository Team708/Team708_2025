package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;

import frc.robot.Constants.ChuteConstants;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Chute extends SubsystemBase {
    private final SparkFlex m_chuteSparkFlex;
    private final SparkFlexConfig m_chuteConfig;
    private final RelativeEncoder m_chuteEncoder;
    private final SparkLimitSwitch m_extendLimitSwitch;
    private final SparkLimitSwitch m_retractLimitSwitch;
    private final SparkClosedLoopController m_chuteClosedLoopController;

    public Chute() {
        // Creates motor and config
        m_chuteSparkFlex = new SparkFlex(ChuteConstants.kChuteCANID, MotorType.kBrushless);
        m_chuteConfig = new SparkFlexConfig();

        // Creates encoder
        m_chuteEncoder = m_chuteSparkFlex.getEncoder();

        // Creates limit switches
        m_extendLimitSwitch = m_chuteSparkFlex.getForwardLimitSwitch(); // Find correct directions after tesing
        m_retractLimitSwitch = m_chuteSparkFlex.getReverseLimitSwitch(); // ^^^

        // Creates closed loop controller
        m_chuteClosedLoopController = m_chuteSparkFlex.getClosedLoopController();

        // Applies position and conversion factors
        m_chuteConfig.encoder
                .positionConversionFactor(ChuteConstants.kChuteEncoderPositionFactor)
                .velocityConversionFactor(ChuteConstants.kChuteEncoderVelocityFactor);

        // Sets PID gains for motor
        m_chuteConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                .p(ChuteConstants.kChuteP)
                .i(ChuteConstants.kChuteI)
                .d(ChuteConstants.kChuteD)
                .outputRange(ChuteConstants.kChuteMinOutput, ChuteConstants.kChuteMaxOutput);

        // Determines motor inversion
        m_chuteConfig.inverted(ChuteConstants.kChuteInverted);

        // Determines motor idle mode (coast or brake)
        m_chuteConfig.idleMode(ChuteConstants.kChuteIdleMode);

        // Determines current limit
        m_chuteConfig.smartCurrentLimit(ChuteConstants.kChuteStallLimit);

        m_chuteSparkFlex.configure(m_chuteConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    @Override
    public void periodic() {
        // Sets position to zero when extended
        if (isExtended()) {
            m_chuteEncoder.setPosition(0);
        }
        SmartDashboard.putNumber("Chute Encoder: ", m_chuteEncoder.getPosition());
        SmartDashboard.putBoolean("Chute Extended: ", isExtended());
        SmartDashboard.putBoolean("Chute Retracted: ", isRetracted());
    }

    public void extend() {
        m_chuteClosedLoopController.setReference(ChuteConstants.kChuteExtendedPosition, ControlType.kPosition);
    }

    public void retract() {
        m_chuteClosedLoopController.setReference(ChuteConstants.kChuteRetractedPosition, ControlType.kPosition);
    }

    public void manualExtend(){
        m_chuteSparkFlex.set(ChuteConstants.kChuteManualSpeed);
    }

    public void manualRetract(){
        m_chuteSparkFlex.set(ChuteConstants.kChuteManualSpeed*-1);
    }

    public void stopMotor() {
        // Stops motor and closed loop
        m_chuteSparkFlex.stopMotor();
    }

    public boolean isExtended() {
        return m_extendLimitSwitch.isPressed();
    }

    public boolean isRetracted() {
        return m_retractLimitSwitch.isPressed();
    }
}
