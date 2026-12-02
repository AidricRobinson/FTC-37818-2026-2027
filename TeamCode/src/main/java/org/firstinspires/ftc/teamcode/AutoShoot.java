package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Commands.Autonomous.AutoDriveCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.AutoIntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.AutoShootCommand;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.PollenFlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.StorageSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.WheelSubsystem;

///
///PLEASE MAKE SURE YOU CHANGE THE NAME IN @AUTONOMOUS
///
///
///
@Autonomous(name = "Auto Shoot", group = "Linear OpMode")
public class AutoShoot extends LinearOpMode {

    AutoIntakeCommand autoIntakeCommand;
    AutoShootCommand autoShootCommand;
   AutoDriveCommand autoDriveCommand;
    PollenFlywheelSubsystem pollenFlywheelSubsystem;
    StorageSubsystem storageSubsystem;
    ElapsedTime elapsedTime;
    IntakeSubsystem intakeSubsystem;
    WheelSubsystem wheelSubsystem;
    @Override
    public void runOpMode(){
        //INITIALIZE STUFF HERE ////////////////
        pollenFlywheelSubsystem = new PollenFlywheelSubsystem(this);
        storageSubsystem = new StorageSubsystem(this);
        elapsedTime = new ElapsedTime();
        intakeSubsystem = new IntakeSubsystem(this);
        wheelSubsystem = new WheelSubsystem(this);
        autoDriveCommand = new AutoDriveCommand(wheelSubsystem);
        autoIntakeCommand = new AutoIntakeCommand(intakeSubsystem);
        autoShootCommand = new AutoShootCommand(pollenFlywheelSubsystem, storageSubsystem, elapsedTime,intakeSubsystem);


        /////////////////////////////////////


        waitForStart();
        //PUT THE BULK CONTENT HERE
        autoShootCommand.operate(0.5,5);
        autoDriveCommand.AutoStrafe(24, telemetry);
        autoDriveCommand.AutoDrive(-48, telemetry);
        autoDriveCommand.AutoStrafe(3000000, telemetry);







    }
}