package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Manipulator;
import frc.robot.Constants.ManipulatorConstants;

public class OuttakeCoral extends Command {
    private final Manipulator m_manipulator;

    public OuttakeCoral(Manipulator manipulator) {
        m_manipulator = manipulator;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {
        m_manipulator.runGamePieceMotor(ManipulatorConstants.kCoralSpeedOut);
    }

    @Override
    public void execute() {

    }

    @Override
    public boolean isFinished() {
        return !m_manipulator.hasCoral();
    }

    @Override
    public void end(boolean interrupted) {
        m_manipulator.stopGamePiece();
    }

}
