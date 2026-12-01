// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Climber extends SubsystemBase {
  /** Creates a new Climber. */
private TalonFX TrisketMotor;
  
  public Climber() {
  TrisketMotor = new TalonFX(Constants.IntakeConstants.kTrisketMotor1);
  TrisketMotor = new TalonFX(Constants.IntakeConstants.kTrisketMotor2);
  TrisketMotor = new
  }
  public void spinTrisketMotor() {
    TrisketMotor.setVoltage(99);
  }

  public void stopTrisketMotor(){
    TrisketMotor.setVoltage(0);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
