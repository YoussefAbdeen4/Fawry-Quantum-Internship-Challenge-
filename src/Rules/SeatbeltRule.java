package Rules;
import Enums.SeatbeltStatus;
import Models.Radar;
import Models.Violation;

public class SeatbeltRule implements IRadarRules{
    @Override
    public Violation rule(Radar radar) {
        if (radar.getSeatbeltStatus() == SeatbeltStatus.NotFastened) {
            return new Violation("Seatbelt Rule","Seatbelt not fastened", 100);
        }
        return null;
    }
}
