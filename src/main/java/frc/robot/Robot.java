// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import com.ctre.phoenix.led.CANdle;
import com.ctre.phoenix.led.CANdle.LEDStripType;
import com.ctre.phoenix.led.CANdleConfiguration;
import com.ctre.phoenix6.signals.StatusLedWhenActiveValue;
import com.ctre.phoenix6.signals.StripTypeValue;
import com.ctre.phoenix6.controls.SolidColor;
import com.ctre.phoenix6.signals.RGBWColor;
import com.ctre.phoenix.led.RainbowAnimation;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.util.Color; 

/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {

  // CAN ID of the CANdle
  private final CANdle candle = new CANdle(1);

  // Xbox controller on USB port 0
  private final XboxController controller = new XboxController(0);

  private final RainbowAnimation rianbow = new RainbowAnimation(1.0, 0.7, 68);

  private boolean rainbowRunning = false;

  @Override
  public void robotInit() {

     CANdleConfiguration config = new CANdleConfiguration();

     config.stripType = LEDStripType.RGB;   // WS2812 / NeoPixel
     config.brightnessScalar = 1.0;         // 100% brightness
     config.disableWhenLOS = false;

      candle.configAllSettings(config);

      // Optional: turn off LEDs at startup
      candle.clearAnimation(0);
      rainbowRunning = false;
  }

  @Override
  public void teleopPeriodic() {

    boolean xPressed = controller.getXButton();

      // X button = button 3
      if (xPressed && !rainbowRunning) {
          // Solid red
          candle.animate(rianbow,0);
          rainbowRunning = true;
      } 
      if (!xPressed && rainbowRunning) {
          // Turn LEDs off
          candle.animate(rianbow,0);
          rainbowRunning = false;
      }
  
}
  @Override
  public void autonomousInit() {}

  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {}

  /** This function is called once when teleop is enabled. */
  @Override
  public void teleopInit() {}

  /** This function is called periodically during operator control. */

  /** This function is called once when the robot is disabled. */
  @Override
  public void disabledInit() {}

  /** This function is called periodically when disabled. */
  @Override
  public void disabledPeriodic() {}

  /** This function is called once when test mode is enabled. */
  @Override
  public void testInit() {}

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {}

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {}

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {}
}
