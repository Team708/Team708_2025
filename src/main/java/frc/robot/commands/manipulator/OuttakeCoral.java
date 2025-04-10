package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.Constants.ManipulatorConstants;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;


public class OuttakeCoral extends Command {
    private final Manipulator m_manipulator;
    private final Elevator m_elevator;

    public OuttakeCoral(Manipulator manipulator, Elevator elevator) {
        m_manipulator = manipulator;
        m_elevator = elevator;
        addRequirements(m_manipulator);
    }

    @Override
    public void initialize() {
        if(m_elevator.getLevel() == 1) {     
            m_manipulator.runGamePieceMotor(ManipulatorConstants.kCoralL1SpeedOut);
        }
        // else {
        //         m_manipulator.runGamePieceMotor(ManipulatorConstants.kCoralSpeedOut);
        // }

    }

    @Override
    public void execute() {
            SmartDashboard.putBoolean("running outtake", true);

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
