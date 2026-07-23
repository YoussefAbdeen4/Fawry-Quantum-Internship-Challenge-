package Rules;
import Enums.CarType;
import Models.Radar;
import Models.Violation;

public class PrivateCarSpeedRule implements IRadarRules {
    @Override
    public Violation rule(Radar radar) {

        if (radar.getCarType()== CarType.PrivateCar && radar.getSpeed() > 80) {
            return new Violation("Private Car Speed Rule","Speed of " + radar.getSpeed() + " exceeded max allowed 80", 300);
        }
        return null;
    }
}
