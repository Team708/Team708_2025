package frc.robot.subsystems;

import com.ctre.phoenix.led.*;
import com.ctre.phoenix.led.CANdle.LEDStripType;
import com.ctre.phoenix.led.CANdle.VBatOutputMode;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class CANdleSystem extends SubsystemBase{
    private CANdle m_candle;
    private int LedCount = 300;
    // private static CANdleSystem instance = null;

    // public static CANdle getInstance() {
    //     if (instance == null) {
    //         instance = new CANdleSystem();
    //     }
    //     return instance.getCANdle();
    // }

    public CANdleSystem(int candle_id) {
        m_candle = new CANdle(candle_id);

        CANdleConfiguration configAll = new CANdleConfiguration();
        configAll.statusLedOffWhenActive = true;
        configAll.disableWhenLOS = false;
        configAll.stripType = LEDStripType.GRB;
        configAll.brightnessScalar = 1.0;
        configAll.vBatOutputMode = VBatOutputMode.Modulated;

        m_candle.configAllSettings(configAll, 300);
       
    }

    public void periodic() {
        
    }

    public CANdle getCANdle() {
        return m_candle;
    }

    public double getVbat() {
        return m_candle.getBusVoltage();
    }

    public double get5V() {
        return m_candle.get5VRailVoltage();
    }

    public double getCurrent() {
        return m_candle.getCurrent();
    }

    public double getTemperature() {
        return m_candle.getTemperature();
    }

    public void configBrightness(double percent) {
        m_candle.configBrightnessScalar(percent, 0);
    }

    public void configLos(boolean disableWhenLos) {
        m_candle.configLOSBehavior(disableWhenLos, 0);
    }

    public void configLedType(LEDStripType type) {
        m_candle.configLEDType(type, 0);
    }

    public void configStatusLedBehavior(boolean offWhenActive) {
        m_candle.configStatusLedState(offWhenActive, 0);
    }

    public void setColor(int Red, int Green, int Blue){
        m_candle.setLEDs(Red, Green, Blue, 0, 0, LedCount);
    }

}