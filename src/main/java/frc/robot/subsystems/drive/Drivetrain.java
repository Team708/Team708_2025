// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.drive;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.hardware.Pigeon2;
import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.config.PIDConstants;
import com.pathplanner.lib.config.RobotConfig;
import com.pathplanner.lib.controllers.PPHolonomicDriveController;

import edu.wpi.first.math.estimator.SwerveDrivePoseEstimator;
import edu.wpi.first.math.filter.SlewRateLimiter;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructArrayPublisher;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants;
import frc.robot.Constants.DriveConstants;
import frc.robot.subsystems.Vision;
import frc.utils.LimelightHelpers;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Drivetrain extends SubsystemBase {

  // Used for publish pose and module state info to advantagescope
  private final NetworkTableInstance m_networkTables;
  private final NetworkTable m_networkTable;
  private final NetworkTableEntry m_ntPoseXEntry;
  private final NetworkTableEntry m_ntPoseYEntry;
  private final NetworkTableEntry m_ntPoseThetaEntry;
  private final StructArrayPublisher<SwerveModuleState> m_ntPublisher;
  private final StructArrayPublisher<Pose2d> m_ntPosePublisher;

  // Create MAXSwerveModules
  private final SwerveModule m_frontLeft = new SwerveModule(
      DriveConstants.kFrontLeftDrivingCanId,
      DriveConstants.kFrontLeftTurningCanId,
      DriveConstants.kFrontLeftCanOffset,
      DriveConstants.kFrontLeftDrivingInverted,
      DriveConstants.kFrontLeftTurningInverted,
      DriveConstants.kFrontLeftTurningEncoderInverted);

  private final SwerveModule m_frontRight = new SwerveModule(
      DriveConstants.kFrontRightDrivingCanId,
      DriveConstants.kFrontRightTurningCanId,
      DriveConstants.kFrontRightCanOffset,
      DriveConstants.kFrontRightDrivingInverted,
      DriveConstants.kFrontRightTurningInverted,
      DriveConstants.kFrontRightTurningEncoderInverted);

  private final SwerveModule m_rearLeft = new SwerveModule(
      DriveConstants.kRearLeftDrivingCanId,
      DriveConstants.kRearLeftTurningCanId,
      DriveConstants.kRearLeftCanOffset,
      DriveConstants.kRearLeftDrivingInverted,
      DriveConstants.kRearLeftTurningInverted,
      DriveConstants.kRearLeftTurningEncoderInverted);

  private final SwerveModule m_rearRight = new SwerveModule(
      DriveConstants.kRearRightDrivingCanId,
      DriveConstants.kRearRightTurningCanId,
      DriveConstants.kRearRightCanOffset,
      DriveConstants.kRearRightDrivingInverted,
      DriveConstants.kRearRightTurningInverted,
      DriveConstants.kRearRightTurningEncoderInverted);

  // The gyro sensor
  private Pigeon2 m_gyro = new Pigeon2(DriveConstants.kGyroCanId);

  //
  private Field2d m_field = new Field2d();

  private boolean m_fieldRelative = true;

  // Odometry class for tracking robot pose
  public static final Pose2d START_POSITION_1 = new Pose2d(1.0, 2.0, Rotation2d.fromDegrees(0));
  SwerveDrivePoseEstimator m_poseEstimator = new SwerveDrivePoseEstimator(DriveConstants.kDriveKinematics,
      m_gyro.getRotation2d(), getPositions(), START_POSITION_1);

  // Drive speed
  private double m_driveSpeed = DriveConstants.kMaxSpeedMetersPerSecond;
  private double m_rotSpeed = DriveConstants.kMaxAngularSpeed;

  // Slew
  private final SlewRateLimiter m_slewX = new SlewRateLimiter(DriveConstants.kSlewX);
  private final SlewRateLimiter m_slewY = new SlewRateLimiter(DriveConstants.kSlewY);
  private final SlewRateLimiter m_slewR = new SlewRateLimiter(DriveConstants.kSlewR);

  // Vision
  private final Vision m_vision;

  /** Creates a new DriveSubsystem. */
  public Drivetrain(Vision vison) {
    m_gyro.reset();
    BaseStatusSignal.setUpdateFrequencyForAll(100, m_gyro.getYaw(), m_gyro.getGravityVectorZ());
    resetPose(getPose());

    // Publish data for debugging
    m_ntPublisher = NetworkTableInstance.getDefault()
        .getStructArrayTopic("SwerveState", SwerveModuleState.struct).publish();
    m_networkTables = NetworkTableInstance.getDefault();
    m_ntPosePublisher = NetworkTableInstance.getDefault().getStructArrayTopic("Pose2D", Pose2d.struct).publish();
    m_networkTable = m_networkTables.getTable("Odometry");
    m_ntPoseXEntry = m_networkTable.getEntry("PoseX");
    m_ntPoseYEntry = m_networkTable.getEntry("PoseY");
    m_ntPoseThetaEntry = m_networkTable.getEntry("PoseTheta");

    // Load the RobotConfig from the GUI settings. You should probably
    // store this in your Constants file
    RobotConfig config;
    try {
      config = RobotConfig.fromGUISettings();

      // Configure AutoBuilder last
      AutoBuilder.configure(
          this::getPose, // Robot pose supplier
          this::resetPose, // Method to reset odometry (will be called if your auto has a starting pose)
          this::getRobotRelativeSpeeds, // ChassisSpeeds supplier. MUST BE ROBOT RELATIVE
          (speeds, feedforwards) -> driveRobotRelative(speeds), // Method that will drive the robot given ROBOT RELATIVE
                                                                // ChassisSpeeds. Also optionally outputs individual
                                                                // module feedforwards
          new PPHolonomicDriveController( // PPHolonomicController is the built in path following controller for
                                          // holonomic drive trains
              new PIDConstants(5.0, 0.0, 0.0), // Translation PID constants
              new PIDConstants(5.0, 0.0, 0.0) // Rotation PID constants
          ),
          config, // The robot configuration
          () -> {
            // Boolean supplier that controls when the path will be mirrored for the red
            // alliance
            // This will flip the path being followed to the red side of the field.
            // THE ORIGIN WILL REMAIN ON THE BLUE SIDE

            var alliance = DriverStation.getAlliance();
            if (alliance.isPresent()) {
              return alliance.get() == DriverStation.Alliance.Red;
            }
            return false;
          },
          this // Reference to this subsystem to set requirements
      );
    } catch (Exception e) {
      // Handle exception as needed
      e.printStackTrace();
    }
    m_vision = vison;
  }

  @Override
  public void periodic() {

    if (getCurrentSpeed() <= 4) {
      updatePoseWithVision();
    }
    SmartDashboard.putNumber("gyro angle", getAngle());
    // Update the odometry in the periodic block
    m_poseEstimator.update(
        Rotation2d.fromDegrees(getAngle()),
        new SwerveModulePosition[] {
            m_frontLeft.getPosition(),
            m_frontRight.getPosition(),
            m_rearLeft.getPosition(),
            m_rearRight.getPosition()
        });
    // publish swerve states and odometry periodically
    m_ntPublisher.set(new SwerveModuleState[] {
        m_frontLeft.getState(),
        m_frontRight.getState(),
        m_rearLeft.getState(),
        m_rearRight.getState() });
    publishPose();

    m_ntPosePublisher.set(new Pose2d[] { getPose() });

    m_field.setRobotPose(m_poseEstimator.getEstimatedPosition());
    //  SmartDashboard.putData("Field", m_field);
    // SmartDashboard.putNumber("PoseX", getPose().getX());
    // SmartDashboard.putNumber("PoseY", getPose().getY());
  }

  /**
   * Publishes the pose from odometry
   * 
   * @return void
   */
  private void publishPose() {
    Pose2d pose = m_poseEstimator.getEstimatedPosition();
    m_ntPoseXEntry.setDouble(pose.getX());
    m_ntPoseYEntry.setDouble(pose.getY());
    m_ntPoseThetaEntry.setDouble(pose.getRotation().getRadians());
  }

  /**
   * Returns the currently-estimated pose of the robot.
   *
   * @return The pose.
   */
  public Pose2d getPose() {
    return m_poseEstimator.getEstimatedPosition();
  }

  /**
   * Resets the currently estimated pose of the robot.
   *
   */
  public void resetPose(Pose2d pose) {
    m_poseEstimator.resetPosition(m_gyro.getRotation2d(), getPositions(), pose);
  }

  public void updatePoseWithVision() {
    if (m_vision.hasValidTarget()) {
      Pose2d visionPose = m_vision.getEstimatedPose();
      double timestamp = Timer.getFPGATimestamp() - (LimelightHelpers.getLatency_Capture("limelight") / 1000.0);

      // Use pose estimator to update field position with vision data
      m_poseEstimator.addVisionMeasurement(visionPose, timestamp);
    }
  }

  /**
   * Resets the odometry to the specified pose.
   *
   * @param pose The pose to which to set the odometry.
   */
  public void resetOdometry(Pose2d pose) {
    m_poseEstimator.resetPosition(
        Rotation2d.fromDegrees(getAngle()),
        new SwerveModulePosition[] {
            m_frontLeft.getPosition(),
            m_frontRight.getPosition(),
            m_rearLeft.getPosition(),
            m_rearRight.getPosition()
        },
        pose);
  }

  /**
   * Get the current position of the swerve modules
   */
  public SwerveModulePosition[] getPositions() {
    return new SwerveModulePosition[] {
        m_frontLeft.getPosition(),
        m_frontRight.getPosition(),
        m_rearLeft.getPosition(),
        m_rearRight.getPosition()
    };
  }

  /**
   * Get the current state of the swerve modules
   */
  public SwerveModuleState[] getStates() {
    return new SwerveModuleState[] {
        m_frontLeft.getState(),
        m_frontRight.getState(),
        m_rearLeft.getState(),
        m_rearRight.getState()
    };
  }

  public void setStates(SwerveModuleState[] targetStates) {
    SwerveDriveKinematics.desaturateWheelSpeeds(targetStates, m_driveSpeed);
    m_frontLeft.setDesiredState(targetStates[0]);
    m_frontRight.setDesiredState(targetStates[1]);
    m_rearLeft.setDesiredState(targetStates[2]);
    m_rearRight.setDesiredState(targetStates[3]);
  }

  public ChassisSpeeds getRobotRelativeSpeeds() {
    return DriveConstants.kDriveKinematics.toChassisSpeeds(getStates());
  }

  public void driveRobotRelative(ChassisSpeeds robotRelativeSpeeds) {
    // ChassisSpeeds targetSpeeds = ChassisSpeeds.discretize(robotRelativeSpeeds,
    // 0.02);
    SwerveModuleState[] targetStates = DriveConstants.kDriveKinematics.toSwerveModuleStates(robotRelativeSpeeds);
    setStates(targetStates);
  }

  /**
   * Method to drive the robot using joystick info.
   *
   * @param xSpeed        Speed of the robot in the x direction (forward).
   * @param ySpeed        Speed of the robot in the y direction (sideways).
   * @param rot           Angular rate of the robot.
   * @param fieldRelative Whether the provided x and y speeds are relative to the
   *                      field.
   * @param rateLimit     Whether to enable rate limiting for smoother control.
   */
  public void drive(double xSpeed, double ySpeed, double rot, boolean fieldRelative) {
    // Convert the commanded speeds into the correct units for the drivetrain

//delete me
if (!fieldRelative){
  if (Math.abs(ySpeed) > .2){
    xSpeed = 0.0;
  }
}
//end of delete me


    double xSpeedDelivered = m_slewX.calculate(xSpeed * m_driveSpeed);
    double ySpeedDelivered = m_slewY.calculate(ySpeed * m_driveSpeed);
    double rotDelivered = m_slewR.calculate(rot * m_rotSpeed);

    // For field relative, we need feed in our pigeon 2 position
    var swerveModuleStates = DriveConstants.kDriveKinematics.toSwerveModuleStates(
        fieldRelative
            ? ChassisSpeeds.fromFieldRelativeSpeeds(xSpeedDelivered, ySpeedDelivered, rotDelivered,
                m_gyro.getRotation2d())
            : new ChassisSpeeds(xSpeedDelivered, ySpeedDelivered, rotDelivered));

    SwerveDriveKinematics.desaturateWheelSpeeds(
        swerveModuleStates, m_driveSpeed);

    // Set the module states to the calculate 'desired' state
    m_frontLeft.setDesiredState(swerveModuleStates[0]);
    m_frontRight.setDesiredState(swerveModuleStates[1]);
    m_rearLeft.setDesiredState(swerveModuleStates[2]);
    m_rearRight.setDesiredState(swerveModuleStates[3]);
  }

  /**
   * Sets the swerve ModuleStates.
   *
   * @param desiredStates The desired SwerveModule states.
   */
  public void setModuleStates(SwerveModuleState[] desiredStates) {
    SwerveDriveKinematics.desaturateWheelSpeeds(
        desiredStates, m_driveSpeed);
    m_frontLeft.setDesiredState(desiredStates[0]);
    m_frontRight.setDesiredState(desiredStates[1]);
    m_rearLeft.setDesiredState(desiredStates[2]);
    m_rearRight.setDesiredState(desiredStates[3]);
  }

  /*
   * Lock wheels into an X formation
   */
  public void lockWheels() {
    m_frontLeft.setDesiredState(new SwerveModuleState(0, new Rotation2d(Math.PI / 4)));
    m_frontRight.setDesiredState(new SwerveModuleState(0, new Rotation2d(-Math.PI / 4)));
    m_rearLeft.setDesiredState(new SwerveModuleState(0, new Rotation2d(-Math.PI / 4)));
    m_rearRight.setDesiredState(new SwerveModuleState(0, new Rotation2d(Math.PI / 4)));
  }

  /**
   * Changes the gyro angle direction to acquire the
   * correct ModuleState calcuation
   */
  public double getAngle() {
    return m_gyro.getYaw().getValueAsDouble(); // Direction was reversed compared to the normal settings for //
                                               // ModuleState calcuations
  }

  public void setSpeedFast() {
    m_driveSpeed = DriveConstants.kMaxSpeedMetersPerSecond;
    m_rotSpeed = DriveConstants.kMaxAngularSpeed;
    // m_fieldRelative = true;
  }

  public void setSpeedSlow() {
    m_driveSpeed = DriveConstants.kMinSpeedMetersPerSecond;
    m_rotSpeed = DriveConstants.kMinAngularSpeed;
    // m_fieldRelative = false;
  }
  public void fieldCentric(boolean enabled) {
    m_fieldRelative = enabled;
  }
  public double getRobotPositionX() {
    return this.getPose().getX();
  }

  public double getRobotVelocityX() {
    ChassisSpeeds cs = getRobotRelativeSpeeds();
    return cs.vxMetersPerSecond;// returns the forward/backward velocity of the robot (x direction)
  }

  public double distanceToBargeCenter() {
    return Math.abs(Constants.fieldElementConstants.kBargeCenterX - getRobotPositionX());
  }

  public void setGyro(double angle) {
    m_gyro.setYaw(angle);
  }

  public void setFieldRelative(boolean relative) {
    m_fieldRelative = relative;
  }

  public boolean getFieldRelative() {
    return m_fieldRelative;
  }

  /** Returns the current overall robot speed in meters per second */
  public double getCurrentSpeed() {
    ChassisSpeeds speeds = getRobotRelativeSpeeds();
    return Math.sqrt(speeds.vxMetersPerSecond * speeds.vxMetersPerSecond +
        speeds.vyMetersPerSecond * speeds.vyMetersPerSecond);
  }
}
