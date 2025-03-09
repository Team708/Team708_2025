package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class IntakeCoralByZone extends Command {
    private final Manipulator m_manipulator;
    private final Drivetrain m_drivetrain;

    public IntakeCoralByZone(Manipulator manipulator, Drivetrain drivetrain) {
        m_manipulator = manipulator;
        m_drivetrain = drivetrain;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        double xPose = m_drivetrain.getPose().getX();
        if (!m_manipulator.isCoralMode()) {
            m_manipulator.stopGamePiece();
            return;
        }
        if (m_manipulator.hasCoral()) {
            m_manipulator.stopGamePiece();
        }
        else if (xPose <= ManipulatorConstants.kCoralStationZoneBlue || xPose >= ManipulatorConstants.kCoralStationZoneRed) {
            m_manipulator.runGamePieceMotor(ManipulatorConstants.kCoralSpeedIn);
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        m_manipulator.stopGamePiece();
    }
}
