// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.Constants.ShooterConstants;
import frc.robot.subsystems.Shooter;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class NewAndImprovedInstantCommand extends InstantCommand {
  Shooter mShooter;
  
    public NewAndImprovedInstantCommand(Shooter TrisketShooter1, Shooter TrisketShooter2) {
      mShooter = TrisketShooter1;
      mShooter = TrisketShooter2;

      addRequirements(mShooter);
      // Use addRequirements() here to declare subsystem dependencies.
    }
  
    // Called when the command is initially scheduled.
    @Override
    public void initialize() {
      mShooter.m_ShooterState = ShooterState.S_Shoot;
  }
}
