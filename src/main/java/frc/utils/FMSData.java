package frc.utils;

import java.util.Optional;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
// import frc.robot.Constants.FMSConstants;

public class FMSData {
    
  // private int allianceColor;
  private static Optional<Alliance> alliance;
  
  public static boolean allianceIsRed(){
    alliance = DriverStation.getAlliance();
    if (alliance.isPresent()) {
      return alliance.get() == DriverStation.Alliance.Red;
    }
    else{
      return false;
    }
  }
}