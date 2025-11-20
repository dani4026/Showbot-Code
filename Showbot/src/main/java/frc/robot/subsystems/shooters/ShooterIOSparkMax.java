public class ShooterIOSparkMax {
    public TeamSparkMAX leftMotor, rightMotor;

    private double leftvolts; 
    private double rightvolts;

    public ShooterIOSparkMax () {
        leftMotor = new TeamSparkMAX('Left Shooter Motor', Ports.SHOOTER_MOTOR_LEFT);
        rightMotor = new TeamSparkMAX ('Right Shooter Motor', Ports.SHOOTER_MOTOR_Right);
        leftMotor.setInverted(false);

        var comfig = new SparkMaxConfig ();

        leftvolts = 0;
        rightvolts = 0;


         
    }
public void setVoltage (
    double leftvolts,
    double rightvolts,
    String reason,
    )
{leftMotor.set (leftvolts,reason)
rightMotor.set(rightvolts,reason)}
}
}
pri