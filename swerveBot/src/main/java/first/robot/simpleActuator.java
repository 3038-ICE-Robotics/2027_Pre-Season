package first.robot;

import org.wpilib.hardware.bus.CANPort;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.*;

public class simpleActuator {
    private SparkBaseConfig actuatorMotorConfig;
    private SparkMax actuatorSparkMax;
    private SparkMax velSparkMax;

   public simpleActuator()
    {
        // TODO actually apply config
        // actuatorMotorConfig = new SparkMaxConfig();
        actuatorSparkMax = new SparkMax(CANPort.CAN_S0, 0, MotorType.kBrushless);
        velSparkMax = new SparkMax(CANPort.CAN_S1, 0, MotorType.kBrushless);
    }

    public void drive()
    {
        // Use a speed control NOT voltage. Just testing compilation.
        actuatorSparkMax.setThrottle(0.5);
        velSparkMax.setVoltage(5);
    }

    public void stop()
    {
        actuatorSparkMax.setThrottle(0.0);
        velSparkMax.setVoltage(0);
    }

}
