package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Commands.Autonomous.AutoDriveCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.AutoIntakeCommand;
import org.firstinspires.ftc.teamcode.Commands.Autonomous.AutoShootCommand;
import org.firstinspires.ftc.teamcode.Subsystems.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.StorageSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.WheelSubsystem;

@Autonomous (name = "ShhotAndPark", group = "Linear OpMode")
public class AutoShootAndPark extends LinearOpMode {
    private AutoShootCommand autoShootCommand;
    private AutoDriveCommand autoDriveCommand;
    private AutoIntakeCommand autoIntakeCommand;
    private IntakeSubsystem intakeSubsystem;
    private FlywheelSubsystem flywheelSubsystem;
    private WheelSubsystem wheelSubsystem;
    private StorageSubsystem storageSubsystem;
    private ElapsedTime elapsedTime;

    @Override
    public void runOpMode(){
        storageSubsystem = new StorageSubsystem(this);
        elapsedTime = new ElapsedTime();
        wheelSubsystem = new WheelSubsystem(this);
        intakeSubsystem = new IntakeSubsystem(this);
        flywheelSubsystem = new FlywheelSubsystem(this);
        autoDriveCommand = new AutoDriveCommand(wheelSubsystem);
        autoIntakeCommand = new AutoIntakeCommand(intakeSubsystem);
        autoShootCommand = new AutoShootCommand(flywheelSubsystem, storageSubsystem, intakeSubsystem, elapsedTime);

        waitForStart();

        autoShootCommand.operate(2, 6);
        autoDriveCommand.AutoStrafe(-24);
        autoDriveCommand.AutoDrive(-84);
        autoDriveCommand.AutoStrafe(24);

    }
}

