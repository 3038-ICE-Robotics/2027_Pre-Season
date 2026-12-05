package first.robot;

import org.wpilib.hardware.bus.CANPort;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.*;

public class simpleActuator {
    private SparkBaseConfig actuatorMotorConfig;
    private SparkMax actuatorSparkMax;

   public simpleActuator()
    {
        // TODO actually apply config
        actuatorMotorConfig = new SparkMaxConfig();
        actuatorSparkMax = new SparkMax(CANPort.CAN_S0, 0, MotorType.kBrushed);
    }

    public void drive()
    {
        // Use a speed control NOT voltage. Just testing compilation.
        actuatorSparkMax.setVoltage(5.0);
    }

    public void stop()
    {
        actuatorSparkMax.setVoltage(0.0);
    }

}
