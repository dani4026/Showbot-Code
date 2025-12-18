package frc.robot.subsystems.shooters;
import org.littletonrobotics.junction.AutoLog;
public interface ShooterIO {
public class ShooterIOImputs {
public ShooterIOData data = new ShooterIOData (0,0,0,0);

    
}
 record ShooterIOData (
    double leftVoltage,
    double rightVoltage,
    double velocity,
    double current

 )   
 {}
 default void setVoltage (double leftvolts, double rightvolts)
 {}
}  