package frc.robot.subsystems;

import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import com.revrobotics.spark.config.SparkFlexConfig;

import frc.robot.Constants.ClimberConstants;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Climber extends SubsystemBase {
    private final SparkFlex m_climberSparkFlex;
    private final SparkFlexConfig m_climberConfig;
    private final SparkLimitSwitch m_retractLimitSwitch;
    private final RelativeEncoder m_climberEncoder;
    private final DigitalInput m_beamBreak1;
    private final DigitalInput m_beamBreak2;
    private final DigitalInput m_cageLimitSwitch1;
    private final DigitalInput m_cageLimitSwitch2;
    private final SparkClosedLoopController m_climberClosedLoopController;
    private final Servo m_brakeServo;
    private boolean m_isClimbing;
    boolean m_doneClimbing;

    public Climber() {
        // Creates motor and config
        m_climberSparkFlex = new SparkFlex(ClimberConstants.kClimberCANID, MotorType.kBrushless);
        m_climberConfig = new SparkFlexConfig();

        // Encoder
        m_climberEncoder = m_climberSparkFlex.getEncoder();

        // Closed loop controller
        m_climberClosedLoopController = m_climberSparkFlex.getClosedLoopController();

        m_climberConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
            .p(ClimberConstants.kClimberP)
            .i(ClimberConstants.kClimberI)
            .d(ClimberConstants.kClimberD)
            .outputRange(ClimberConstants.kClimberMinOutput, ClimberConstants.kClimberMaxOutput);

        // Creates limit switches
        m_retractLimitSwitch = m_climberSparkFlex.getForwardLimitSwitch();

        // Digital IO for beam breaks
        m_beamBreak1 = new DigitalInput(ClimberConstants.kBeamBreak1);
        m_beamBreak2 = new DigitalInput(ClimberConstants.kBeamBreak2);

        // Digital IO for limit cage switches
        m_cageLimitSwitch1 = new DigitalInput(ClimberConstants.kCageLimitSwitch1);
        m_cageLimitSwitch2 = new DigitalInput(ClimberConstants.kCageLimitSwitch2);

        // Determines motor inversion
        m_climberConfig.inverted(ClimberConstants.kClimberInverted);

        // Determines motor idle mode (coast or brake)
        m_climberConfig.idleMode(ClimberConstants.kClimberIdleMode);

        // Determines current limit
        m_climberConfig.smartCurrentLimit(ClimberConstants.kClimberStallLimit);

        // Writes config
        m_climberSparkFlex.configure(m_climberConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        // Initialize servo
        m_brakeServo = new Servo(ClimberConstants.kServoChannel);
        servoRelease();
        m_isClimbing = false;
        m_doneClimbing = false;
    }

    public void periodic() {
        // Shows current state of climber
        SmartDashboard.putBoolean("Climber extended: ", isExtended());
        SmartDashboard.putBoolean("Climber retracted: ", isRetracted());
        SmartDashboard.putBoolean("Climber beam break 1: ", m_beamBreak1.get());
        SmartDashboard.putBoolean("Climber beam break 2: ", m_beamBreak2.get());
        SmartDashboard.putBoolean("Climber cage limit switch 1: ", m_cageLimitSwitch1.get());
        SmartDashboard.putBoolean("Climber cage limit switch 2: ", m_cageLimitSwitch2.get());
        SmartDashboard.putNumber("Climber encoder", m_climberEncoder.getPosition());
        SmartDashboard.putBoolean("Is Engaged: ", isEngaged());

        if (isRetracted()) {
            m_climberEncoder.setPosition(0);
        }

        if (m_isClimbing && m_climberEncoder.getPosition() >= ClimberConstants.kClimberRetractedDeadband) {
            servoBrake();
            // m_doneClimbing = true;
        }
    }

    public void extend() {
        m_climberClosedLoopController.setReference(ClimberConstants.kClimberExtended, ControlType.kPosition);
    }

    public void retract() {
        m_climberClosedLoopController.setReference(5, ControlType.kPosition);  //was 0 , 1
    }

    public void retractSlowly() {
        m_climberSparkFlex.set(ClimberConstants.kRetractSlowlySpeed);
    }

    public void stopMotor() {
        m_climberSparkFlex.stopMotor();
    }

    public void servoBrake(){
        // System.out.println("servoBrake");
        m_brakeServo.set(ClimberConstants.kServoBrakePosition);
    }

    public void servoRelease(){
        // System.out.println("Servo release");
        m_brakeServo.set(ClimberConstants.kServoReleasePosition);
    }

    public boolean isExtended() {
        if (m_climberEncoder.getPosition() <= ClimberConstants.kClimberExtended + ClimberConstants.kClimberExtendedDeadband) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isRetracted() {
        return m_retractLimitSwitch.isPressed();
    }

    public boolean isEngaged() {
        return (!m_beamBreak1.get() && !m_beamBreak2.get() && !m_cageLimitSwitch1.get() && !m_cageLimitSwitch2.get());
    }

    public void setIsClimbing() {
       m_isClimbing = true;
       m_doneClimbing = false;
    }

    public void setDoneClimbing() {
        m_doneClimbing = true;
        m_isClimbing = false;

     }
    public boolean isClimbing() {
        return m_isClimbing;
    }

    public boolean isDoneClimbing() {
        return m_doneClimbing;
    }
}