// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;
import frc.robot.subsystems.Shooter;
import edu.wpi.first.wpilibj2.command.InstantCommand;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class SuperDuperCoolAndEpicAndSwagAndBasedInstantCommand extends InstantCommand {
  private static final Shooter TrisketShooter1 = null;
    Shooter mShooter;
  
    public SuperDuperCoolAndEpicAndSwagAndBasedInstantCommand(Shooter mShooter) {
      mShooter = TrisketShooter1;

  }
  public SuperDuperCoolAndEpicAndSwagAndBasedInstantCommand() {
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(mShooter);
  }
  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    mShooter.ShootTrisketMotor();
  }
  }
