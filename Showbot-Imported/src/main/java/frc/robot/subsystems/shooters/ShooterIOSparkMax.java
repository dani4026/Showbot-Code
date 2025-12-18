package frc.robot.subsystems.shooters;
import frc.robot.Ports;

import com.revrobotics.sim.SparkMaxAlternateEncoderSim;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.motorcontrol.Spark;

public class ShooterIOSparkMax {
    public SparkMax leftMotor, rightMotor;

    private double leftvolts; 
    private double rightvolts;

    public ShooterIOSparkMax () {
        leftMotor = new SparkMax( Ports.SHOOTER_MOTOR_LEFT,MotorType.kBrushless);
        rightMotor = new SparkMax ( Ports.SHOOTER_MOTOR_Right, MotorType.kBrushless);
        leftMotor.setInverted(false);

        var comfig = new SparkMaxConfig ();

        leftvolts = 0;
        rightvolts = 0;


         
    }
public void setVoltage (
    double leftvolts,
    double rightvolts,
    String reason
    )
{leftMotor.setVoltage(rightvolts);
rightMotor.setVoltage(rightvolts); }
}

