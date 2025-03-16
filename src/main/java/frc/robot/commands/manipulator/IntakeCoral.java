package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Manipulator;
import frc.robot.Constants.ManipulatorConstants;

public class IntakeCoral extends Command {
    private final Manipulator m_manipulator;

    public IntakeCoral(Manipulator manipulator) {
        m_manipulator = manipulator;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {
        m_manipulator.runGamePieceMotor(ManipulatorConstants.kCoralSpeedIn);
    }

    @Override
    public void execute() {
        
    }

    @Override
    public boolean isFinished() {
        if (m_manipulator.hasCoral())
        {
            // m_leds.setColor(0,0,255);
            return true;
        }else{
            // m_leds.setColor(0,0,0);
            return false;

        }
    }

    @Override
    public void end(boolean interrupted) {
        m_manipulator.holdGamePiece();
    }
}
