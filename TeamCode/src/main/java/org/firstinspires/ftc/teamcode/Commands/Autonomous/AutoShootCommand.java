package org.firstinspires.ftc.teamcode.Commands.Autonomous;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.PollenFlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.StorageSubsystem;

public class AutoShootCommand {
    PollenFlywheelSubsystem pollenFlywheelSubsystem;
    StorageSubsystem storageSubsystem;
    IntakeSubsystem intakeSubsystem;
    ElapsedTime elapsedTime;

    public AutoShootCommand (PollenFlywheelSubsystem pollenFlywheelSubsystem, StorageSubsystem storageSubsystem, ElapsedTime elapsedTime,IntakeSubsystem intakeSubsystem){
        this.elapsedTime = elapsedTime ;
        this.pollenFlywheelSubsystem = pollenFlywheelSubsystem;
        this.storageSubsystem = storageSubsystem;
        this.intakeSubsystem = intakeSubsystem;
    }
//
//    public void operate(){
//        double startTime = elapsedTime.milliseconds();
//        while (elapsedTime.milliseconds() < 5000 + startTime){
//            double flywheelOutput = 0.6;  //to be changed
//            pollenFlywheelSubsystem.setFlywheelPower(flywheelOutput);
//        }
//        while (2000 + startTime < elapsedTime.milliseconds() && elapsedTime.milliseconds() < 5000 + startTime){
//            double storageOutput = 0.5;  //to be changed
//            storageSubsystem.setPower(storageOutput);
//        }
//        storageSubsystem.setPower(0);
//        pollenFlywheelSubsystem.setFlywheelPower(0);
//    }
//}
public void operate(double initTime, double runTime) {
    double startTime = elapsedTime.milliseconds();
        while (startTime + runTime > elapsedTime.milliseconds()) {
            pollenFlywheelSubsystem.setFlywheelPower(0.8);
            if(startTime + initTime <= elapsedTime.milliseconds()){
                intakeSubsystem.setFlywheelPower(1);
                storageSubsystem.setPower(1);
            }
        }
        intakeSubsystem.shutdown();
        pollenFlywheelSubsystem.shutdown();
        storageSubsystem.shutdown();
}
}
