package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.Constants.ManipulatorConstants;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Manipulator;
import frc.robot.subsystems.drive.Drivetrain;

public class BargeShootOnMove extends Command{
    private final Manipulator m_manipulator;
    private final Drivetrain m_drivetrain;
    private final Elevator m_elevator;
    private double distanceToBarge;
    private double angle;

    public BargeShootOnMove(Manipulator manipulator, Drivetrain drivetrain, Elevator elevator) {
        m_manipulator = manipulator;
        m_drivetrain = drivetrain;
        m_elevator = elevator;
        addRequirements(m_manipulator, m_elevator);
    }

    @Override
    public void initialize() {
        m_elevator.moveToPosition(Constants.ElevatorConstants.kBargeHeight);
    }

    @Override
    public void execute() {
        distanceToBarge = m_drivetrain.distanceToBargeCenter();
        angle = m_manipulator.findBestArmAngle(distanceToBarge);
        if(canShoot() && m_elevator.endCheck(Constants.ElevatorConstants.kBargeHeight))
        {
            Shoot();
            m_manipulator.pivotToPosition(angle);
            m_manipulator.runGamePieceMotor(ManipulatorConstants.kAlgaeIntakeSpeed);
        }
        
    }

    public boolean canShoot() {
        return(distanceToBarge < 10.0 || distanceToBarge > 3.0);//change these values based on what we want
    }

    @Override
    public boolean isFinished() {
        return m_manipulator.hasAlgae();
    }

    @Override
    public void end(boolean interrupted) {
        m_manipulator.stopGamePiece();
    }
}
