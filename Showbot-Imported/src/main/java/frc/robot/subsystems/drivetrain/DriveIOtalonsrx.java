package frc.robot.subsystems.drivetrain;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;

import frc.robot.Ports;

public class DriveIOtalonsrx {
    private final TalonSRX frontLeft, backLeft, frontRight,backRight;
public DriveIOtalonsrx () {
    frontLeft = new TalonSRX(Ports.frontLeft);
    frontRight = new TalonSRX(Ports.frontRight);
    backLeft = new TalonSRX(Ports.backLeft);
    backRight = new TalonSRX(Ports.backRight);
    frontRight.setInverted(true);
    var config = new TalonSRXConfiguration();
    backLeft.follow (frontLeft);
    backRight.follow (frontRight);




}
public void setVoltage (double leftVolts,double rightVolts) {
    frontLeft.set (TalonSRXControlMode.PercentOutput,leftVolts/12);
    frontRight.set(TalonSRXControlMode.PercentOutput,rightVolts/12);

}

}
 
