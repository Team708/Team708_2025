package frc.robot.commands.groundIntake;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.GroundIntake;

public class ManualGroundIntakeExtend extends Command{
    private final GroundIntake m_groundIntake;

    public ManualGroundIntakeExtend(GroundIntake groundIntake){
        m_groundIntake = groundIntake;
        addRequirements(m_groundIntake);
    }

    @Override
    public void initialize() {
        m_groundIntake.manualExtend();
    }

    @Override
    public void execute() {

    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted){
        m_groundIntake.stopExtensionMotor();
    }
}
