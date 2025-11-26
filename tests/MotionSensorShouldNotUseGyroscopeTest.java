import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;

public class MotionSensorShouldNotUseGyroscopeTest {
    public void setupSensors(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        Sensor gyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE); // Using gyroscope unnecessarily
    }
}
