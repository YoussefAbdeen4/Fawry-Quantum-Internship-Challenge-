package Rules;
import Models.Radar;
import Models.Violation;

public interface IRadarRules {
    Violation rule(Radar radar);
}
