package frc.robot.commands.drive;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.drive.Drivetrain;

public class DriveWithController extends Command {
    private final Drivetrain m_drivetrain;
    private final Supplier<Double> m_xSpeed;
    private final Supplier<Double> m_ySpeed;
    private final Supplier<Double> m_rotation;

    public DriveWithController(Drivetrain driveTrain, Supplier<Double> xSpeed, Supplier<Double> ySpeed,
            Supplier<Double> rotation) {
        this.m_drivetrain = driveTrain;
        m_xSpeed = xSpeed;
        m_ySpeed = ySpeed;
        m_rotation = rotation;
        addRequirements(driveTrain);
    }

    @Override
    public void execute() {
        SmartDashboard.putNumber("rotation get", m_rotation.get());
        m_drivetrain.drive(m_xSpeed.get(), m_ySpeed.get(), m_rotation.get(), true);
    }
}
