package Rules;

import Enums.CarType;
import Models.Radar;
import Models.Violation;

public class TruckSpeedRule implements IRadarRules{
    @Override
    public Violation rule(Radar radar) {

        if (radar.getCarType()== CarType.Truck &&radar.getSpeed() > 60) {
            return new Violation("Truck Speed Rule","Speed of " + radar.getSpeed() + " exceeded max allowed 60", 300);
        }
        return null;
    }
}
