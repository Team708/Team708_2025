// package frc.robot.commands.ledSubsystem;

// import edu.wpi.first.wpilibj.Timer;
// import edu.wpi.first.wpilibj2.command.Command;
// import frc.robot.subsystems.CANdleSystem;
// import frc.robot.subsystems.Climber;
// import frc.robot.subsystems.Manipulator;
// import frc.robot.Constants;

// public class ledFunctions extends Command {
//     private final Manipulator m_manipulator;
//     private final CANdleSystem m_candle1;
//     private final CANdleSystem m_candle2;
//     private final Climber m_climber;
//     private double lastToggleTime;
//     private boolean ledOn;

//     public ledFunctions(CANdleSystem candle1, CANdleSystem candle2, Manipulator manipulator, Climber climber) {
//         m_manipulator = manipulator;
//         m_candle1 = candle1;
//         m_candle2 = candle2;
//         m_climber = climber;
//         addRequirements(candle1, candle2);
//     }

//     @Override
//     public void initialize() {
        
//     }

//     @Override
//     public void execute() {
//         boolean coralDetected = m_manipulator.hasCoral();
//         boolean algaeDetected = m_manipulator.hasCoral();
//         boolean linedUpToReef = m_manipulator.isReefDetected();
//         boolean climberEngaged = m_climber.isEngaged();
//         double currentTime = Timer.getFPGATimestamp();
//         if (coralDetected) { // Check if coral is inside
//             if (currentTime - lastToggleTime >= Constants.LEDConstants.kBlinkInterval) {
//                 lastToggleTime = currentTime;
//                 ledOn = !ledOn;
//                 if (ledOn) {
//                     m_candle1.setColor(255, 165, 0); //Orange
//                     m_candle2.setColor(255, 165, 0); //Orange
//                 } else {
//                     m_candle1.setColor(0, 0, 0); //Off
//                     m_candle2.setColor(0, 0, 0); //Off
//                 }
//             }
//         } else if(algaeDetected){
//             if (currentTime - lastToggleTime >= Constants.LEDConstants.kBlinkInterval) {
//                 lastToggleTime = currentTime;
//                 ledOn = !ledOn;
//                 if (ledOn) {
//                     m_candle1.setColor(0, 0, 255); //Blue
//                     m_candle2.setColor(0, 0, 255); //Blue
//                 } else {
//                     m_candle1.setColor(0, 0, 0); //Off
//                     m_candle2.setColor(0, 0, 0); //Off
//                 }
//             }
//         } else if(linedUpToReef){
//             m_candle1.setColor(0, 255, 0); //Blue
//             m_candle2.setColor(0, 255, 0); //Blue
//         } else if(climberEngaged){
//             m_candle1.setColor(255, 0, 0); //Blue
//             m_candle2.setColor(255, 0, 0); //Blue
//         } else {//nothing detected
//             m_candle1.setColor(0, 0, 0); //Off
//             m_candle2.setColor(0, 0, 0); //Off
//         }

//         //put something in for barge mode once that's committed to main
//     }

//     @Override
//     public boolean isFinished() {
//         return false;
//     }
// }
