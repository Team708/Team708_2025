package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.CANdleSystem;
import frc.robot.subsystems.Manipulator;
import frc.robot.Constants.ManipulatorConstants;

public class AutoOuttakeCoral extends Command {
    private final Manipulator m_manipulator;
    private final CANdleSystem m_leds;

    public AutoOuttakeCoral(Manipulator manipulator, CANdleSystem leds) {
        m_manipulator = manipulator;
        m_leds = leds;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute() {
        if(m_manipulator.isReefDetected()) { 
            // m_leds.setColor(0,255,0);  // score game piece, show green to driveteam to GO!!!
            m_manipulator.runGamePieceMotor(ManipulatorConstants.kCoralSpeedOut);
        }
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
