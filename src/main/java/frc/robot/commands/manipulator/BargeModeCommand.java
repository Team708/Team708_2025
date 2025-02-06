package frc.robot.commands.manipulator;

import edu.wpi.first.wpilibj2.command.InstantCommand;

public class BargeModeCommand extends InstantCommand {
    private static boolean bargeMode = false;

    public BargeModeCommand() {
        // No subsystem requirements, since this only modifies a variable
    }

    @Override
    public void initialize() {
        bargeMode = !bargeMode;  // Toggle mode, test this possibly
    }

    public static boolean isBargeModeEnabled() {
        return bargeMode;
    }
}
