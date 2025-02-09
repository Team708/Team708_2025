package frc.robot.subsystems;

import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;

import frc.robot.Constants.ClimberConstants;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Climber extends SubsystemBase {
    private final SparkFlex m_climberSparkFlex;
    private final SparkFlexConfig m_climberConfig;
    private final SparkLimitSwitch m_extendLimitSwitch;
    private final SparkLimitSwitch m_retractLimitSwitch;
    private final DigitalInput m_beamSwitch;

    public Climber() {
        // Creates motor and config
        m_climberSparkFlex = new SparkFlex(ClimberConstants.kClimberCANID, MotorType.kBrushless);
        m_climberConfig = new SparkFlexConfig();

        // Creates limit switches
        // TODO Find correct directions after testing, for both
        m_extendLimitSwitch = m_climberSparkFlex.getForwardLimitSwitch();
        m_retractLimitSwitch = m_climberSparkFlex.getReverseLimitSwitch();

        // Digital IO for beam breaks
        m_beamSwitch = new DigitalInput(ClimberConstants.kBeamBreak);

        // Determines motor inversion
        m_climberConfig.inverted(ClimberConstants.kClimberInverted);

        // Determines motor idle mode (coast or brake)
        m_climberConfig.idleMode(ClimberConstants.kClimberIdleMode);

        // Determines current limit
        m_climberConfig.smartCurrentLimit(ClimberConstants.kClimberStallLimit);

        // Writes config
        m_climberSparkFlex.configure(m_climberConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void periodic() {
        // Shows current state of climber
        SmartDashboard.putBoolean("Is extended: ", isExtended());
        SmartDashboard.putBoolean("Is retracted: ", isRetracted());
    }

    public void extend() {
        m_climberSparkFlex.set(ClimberConstants.kExtendSpeed);
    }

    public void retract() {
        m_climberSparkFlex.set(ClimberConstants.kRetractSpeed);
    }

    public void stopMotor() {
        m_climberSparkFlex.stopMotor();
    }

    public boolean isExtended() {
        return m_extendLimitSwitch.isPressed();
    }

    public boolean isRetracted() {
        return m_retractLimitSwitch.isPressed();
    }

    public boolean isEngaged() {
        return m_beamSwitch.get();
    }
}