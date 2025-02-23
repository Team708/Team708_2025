package frc.robot.commands.manipulator;

import javax.lang.model.util.ElementScanner14;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.CANdleSystem;
import frc.robot.subsystems.Manipulator;
import frc.robot.Constants.ManipulatorConstants;

public class IntakeCoral extends Command {
    private final Manipulator m_manipulator;
    private final CANdleSystem m_leds;

    public IntakeCoral(Manipulator manipulator, CANdleSystem leds) {
        m_manipulator = manipulator;
        m_leds = leds;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {
        m_manipulator.runGamePieceMotor(ManipulatorConstants.kCoralSpeed);
    }

    @Override
    public void execute() {
        
    }

    @Override
    public boolean isFinished() {
        if (m_manipulator.hasCoral())
        {
            m_leds.setColor(0,0,255);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void end(boolean interrupted) {
        m_manipulator.stopGamePiece();
    }

}
