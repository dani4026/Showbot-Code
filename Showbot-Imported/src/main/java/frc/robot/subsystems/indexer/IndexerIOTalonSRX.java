package frc.robot.subsystems.indexer;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import frc.robot.Ports;

public class IndexerIOTalonSRX {
    private TalonSRX indexer;
    public IndexerIOTalonSRX () {
        indexer = new TalonSRX (Ports.indexer);
        
    }
public void setVoltage (double volts) {
    indexer.set (TalonSRXControlMode.PercentOutput, volts/12);
}    
}