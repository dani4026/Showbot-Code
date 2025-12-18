package frc.robot.subsystems.shooters;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.littletonrobotics.junction.Logger;

public class Shooter extends SubsystemBase {
    private final ShooterIO io;
    private final ShooterIOInputsAutoLogged inputs = new ShooterIOInputsAutoLogged ();
public Shooter (ShooterIO IO) {
this.io = IO;

}    
public void periodic () {
    io.updateInputs (inputs);
    Logger.processInputs ("shooter", inputs);

}
public Command setVoltageCommand (double leftvolts, double rightvolts) {
    return Commands.runOnce(() -> io.setVoltage(leftvolts,rightvolts));

}
}
