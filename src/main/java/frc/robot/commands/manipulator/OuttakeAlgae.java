package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Manipulator;
import frc.robot.Constants.ManipulatorConstants;

public class OuttakeAlgae extends Command {
    private final Manipulator m_manipulator;

    public OuttakeAlgae(Manipulator manipulator) {
        m_manipulator = manipulator;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {
        m_manipulator.runGamePieceMotor(ManipulatorConstants.kAlgaeOuttakeSpeed);
    }

    @Override
    public void execute() {
       
    }

    @Override
    public boolean isFinished() {
        // Change if motor isn't strong enough to output algae before sensor doesn't
        // detect it
        return (!m_manipulator.hasAlgae());
    }

    @Override
    public void end(boolean interrupted) {
        m_manipulator.stopGamePiece();
    }

}
