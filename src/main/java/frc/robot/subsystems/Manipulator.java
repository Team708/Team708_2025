package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;
import frc.robot.Constants.ManipulatorConstants;
import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import edu.wpi.first.wpilibj.DigitalInput;   
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Manipulator extends SubsystemBase {
    // Motors
    private final SparkFlex m_pivotSparkFlex;
    private final SparkFlexConfig m_pivotConfig;
    // Referring to coral and algae manipulator (moon)
    private final SparkFlex m_gamePieceSparkFlex;
    private final SparkFlexConfig m_gamePieceConfig;

    // Encoder
    // private final AbsoluteEncoder m_pivotEncoder;
    private final RelativeEncoder m_pivotEncoder;
    private final RelativeEncoder m_gamePieceEncoder;

    // Sensors
    private final DigitalInput m_coralSensor;
    private final DigitalInput m_reefSensor;
    private final SparkLimitSwitch m_algaeLimitSwitch;
    private final SparkLimitSwitch m_pivotInsideLimit;
    // Make sensor for reef branch alignment

    // Closed loop controller
    private final SparkClosedLoopController m_pivotClosedLoopController;
    private final SparkClosedLoopController m_gamePieceClosedLoopController;

    // Mode
    public static boolean m_isCoralMode;

    //
    private double m_desiredAngle;

    //used to find the optimal shooting angle based on distance to center of barge
    //input values in constructor
    private InterpolatingDoubleTreeMap interpolatingTreeMap = new InterpolatingDoubleTreeMap();


    public Manipulator() {
        // Creates motors and configs
        m_pivotSparkFlex = new SparkFlex(ManipulatorConstants.kPivotCanId, MotorType.kBrushless);
        m_pivotConfig = new SparkFlexConfig();
        m_gamePieceSparkFlex = new SparkFlex(ManipulatorConstants.kGamePieceCanId, MotorType.kBrushless);
        m_gamePieceConfig = new SparkFlexConfig();

        // Creates encoder
        m_pivotEncoder = m_pivotSparkFlex.getEncoder();
        m_gamePieceEncoder = m_gamePieceSparkFlex.getEncoder();

        // Creates sensors to detect game pieces
        m_coralSensor = new DigitalInput(ManipulatorConstants.kCoralSensorChannel);
        m_reefSensor = new DigitalInput(ManipulatorConstants.kReefSensorChannel);
        m_algaeLimitSwitch = m_gamePieceSparkFlex.getReverseLimitSwitch(); // Maybe change to foward

        // Creates ClosedLoop Controller
        m_pivotClosedLoopController = m_pivotSparkFlex.getClosedLoopController();
        m_gamePieceClosedLoopController = m_gamePieceSparkFlex.getClosedLoopController();

        // Determines motor direction
        m_pivotConfig.inverted(ManipulatorConstants.kPivotSparkFlexInverted);
        m_gamePieceConfig.inverted(ManipulatorConstants.kGamePieceSparkFlexInverted);

        // Encoder config

        // PID controller config
        m_pivotConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                .p(ManipulatorConstants.kPivotP)
                .i(ManipulatorConstants.kPivotI)
                .d(ManipulatorConstants.kPivotD)
                .outputRange(ManipulatorConstants.kPivotMinOutput,
                        ManipulatorConstants.kPivotMaxOutput);
        m_gamePieceConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
                .p(ManipulatorConstants.kGamePieceP)
                .i(ManipulatorConstants.kGamePieceI)
                .d(ManipulatorConstants.kGamePieceD)
                .outputRange(ManipulatorConstants.kGamePieceMinOutput,
                        ManipulatorConstants.kGamePieceMaxOutput);

        // Determines idle mode (coast or brake) and current limit
        m_pivotConfig.idleMode(ManipulatorConstants.kPivotMotorIdleMode);
        m_gamePieceConfig.idleMode(ManipulatorConstants.kGamePieceMotorIdleMode);
        m_pivotConfig.smartCurrentLimit(ManipulatorConstants.kPivotMotorStallLimit);
        m_gamePieceConfig.smartCurrentLimit(ManipulatorConstants.kGamePieceMotorStallLimit);

        // Writes config to motor controller
        m_pivotSparkFlex.configure(m_pivotConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        m_gamePieceSparkFlex.configure(m_gamePieceConfig, ResetMode.kResetSafeParameters,
                PersistMode.kPersistParameters);

        // Set initial mode
        m_isCoralMode = true;

        //Define limit switches
        m_pivotInsideLimit = m_pivotSparkFlex.getReverseLimitSwitch();
    }

    @Override
    public void periodic() {
        if(m_pivotInsideLimit.isPressed()) {
            m_pivotEncoder.setPosition(0);
        }

        SmartDashboard.putNumber("Pivot Encoder: ", m_pivotEncoder.getPosition());
        SmartDashboard.putNumber("Desired Angle: ", getDesiredAngle());
        SmartDashboard.putBoolean("Manipulator is at desired Angle: ", isAtDesiredAngle());
        SmartDashboard.putBoolean("Has Coral: ", hasCoral());
        SmartDashboard.putBoolean("Has Algae: ", hasAlgae());
        SmartDashboard.putBoolean("Detects Reef: ", isReefDetected());
        SmartDashboard.putBoolean("Is Coral Mode: ", m_isCoralMode);
        SmartDashboard.putBoolean("Pivot Forward Limt: ", m_pivotSparkFlex.getForwardLimitSwitch().isPressed());
        SmartDashboard.putBoolean("Pivot Reverse Limt: ", m_pivotSparkFlex.getReverseLimitSwitch().isPressed());
        SmartDashboard.putBoolean("iscoralmode call", isCoralMode());

        // SmartDashboard.putNumber("Intake Encoder", m_gamePieceEncoder.getPosition());
        SmartDashboard.putNumber("Intake motor Output", m_gamePieceSparkFlex.getOutputCurrent());
        SmartDashboard.putNumber("Intake motor speed", m_gamePieceEncoder.getVelocity());
        SmartDashboard.putNumber("Intake motor temp", m_gamePieceSparkFlex.getMotorTemperature());
    }

    public void pivotToPosition(double desiredAngle) {
        m_desiredAngle = desiredAngle;
        // Tells closed loop the desired angle and control type
        m_pivotClosedLoopController.setReference(m_desiredAngle, ControlType.kPosition);
    }

    public double getDesiredAngle() {
        return m_desiredAngle;
    }

    /**
     * @param velocity The target velocity of the motor holding the game pieces. (To
     *                 Do) Add which unit the encoder
     *                 measures for velocity.
     */
    public void runGamePieceMotor(double velocity) {
        // Tells closed loop the desired angle and control type
        m_gamePieceClosedLoopController.setReference(0.0, ControlType.kDutyCycle);
        //m_gamePieceClosedLoopController.setReference(540, ControlType.kVelocity);
        m_gamePieceSparkFlex.set(velocity);
    }

    // Gets current position of pivot encoder
    public double getPivotPosition() {
        return m_pivotEncoder.getPosition();
    }

    public double getGamePiecePosition() {
        return m_gamePieceEncoder.getPosition();
    }

    public void holdGamePiece() {
        m_gamePieceClosedLoopController.setReference(m_gamePieceEncoder.getPosition() + 0.3, ControlType.kPosition);
    }

    public void holdAlgae() { 
        m_gamePieceClosedLoopController.setReference(m_gamePieceEncoder.getPosition(), ControlType.kPosition);
    }

    public void stopGamePiece() {
        // Stops the setReference method for closedLoopControllers as well
        m_gamePieceSparkFlex.stopMotor();
    }

    public void manualGamePieceFoward(){
        m_gamePieceSparkFlex.set(ManipulatorConstants.kCoralSpeedIn);
    }

    public void manualGamePieceBackward(){
        m_gamePieceSparkFlex.set(ManipulatorConstants.kGamePieceManualSpeed * -1);
    }

    public boolean isAtDesiredAngle() {
        // Determines if the difference between current angle and desired angle is below
        // a set threshold
        return (Math.abs(m_desiredAngle - m_pivotEncoder.getPosition()) < ManipulatorConstants.kPivotThreshold);
    }

    public boolean hasCoral() {
        return !m_coralSensor.get();
    }

    public boolean hasAlgae() {
        if (m_algaeLimitSwitch.isPressed())
        { return true;}
        // else if (m_gamePieceEncoder.getVelocity() <= 5 && m_gamePieceSparkFlex.getOutputCurrent() >= 60)
        // else if (m_gamePieceSparkFlex.getOutputCurrent() >= 60)
        // { return true;}
        else return false;
        // return m_algaeLimitSwitch.isPressed();
    }

    public boolean isCoralMode() {
        return m_isCoralMode;
    }

    public void setIsCoralMode(boolean isCoralMode) {
        m_isCoralMode = isCoralMode;
    }

    public boolean isReefDetected() {
        return !m_reefSensor.get();
    }

    public double getOptimalArmAngle(double distance)
    {
        return interpolatingTreeMap.get(distance);
    }

    public void setMotor(double speed) {
        m_pivotSparkFlex.set(speed);
    }
}
