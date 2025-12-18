package frc.robot.subsystems.shooters;
import frc.robot.Ports;
import edu.wpi.first.wpilibj.motorcontrol.Spark;

public class ShooterIOSparkMax {
    public Spark leftMotor, rightMotor;

    private double leftvolts; 
    private double rightvolts;

    public ShooterIOSparkMax () {
        leftMotor = new Spark( Ports.SHOOTER_MOTOR_LEFT);
        rightMotor = new Spark ( Ports.SHOOTER_MOTOR_Right);
        leftMotor.setInverted(false);

        var comfig = new SparkConfig ();

        leftvolts = 0;
        rightvolts = 0;


         
    }
public void setVoltage (
    double leftvolts,
    double rightvolts,
    String reason
    )
{leftMotor.set (leftvolts,reason)
rightMotor.set(rightvolts,reason)}
}
}
pri