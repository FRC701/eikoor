// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

public class Shootity extends SubsystemBase {
 private TalonFX Mority_1;
 private TalonFX Mority_2;
  /** Creates a new Shootity. */
  public Shootity() {
  
  Mority_1 = new TalonFX(Constants.ShootityConstants.Mority_1);
   Mority_2 = new TalonFX(Constants.ShootityConstants.Mority_2);

    Mority_2.setControl(
      new Follower(Mority_1.getDeviceID(), MotorAlignmentValue.Opposed)
    );
}
public void spinMority() {
    Mority_1.setVoltage(5);
  }
  public void stopMority() {
    Mority_1.setVoltage(0);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  
}
