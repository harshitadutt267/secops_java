import android.location.LocationListener;
import android.location.LocationManager;
import android.content.Context;

/**
 * Test class to trigger the maintainability_use_fused_location_battery_power rule
 * This class contains separate location provider calls that should be detected by the scanner
 */
public class FusedLocationBatteryPowerTest {
    public void requestMultipleProviders(Context context, LocationListener locationListener) {
        LocationManager locationManager = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        // BAD: Requests updates from both GPS and NETWORK providers (should trigger the rule)
        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, locationListener);
        locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 0, 0, locationListener);
    }

    public static void main(String[] args) {
        System.out.println("Fused location battery power test class for vulnerability detection");
    }
}
