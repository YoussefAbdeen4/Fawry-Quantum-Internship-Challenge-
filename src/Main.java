import Controllers.RadarController;
import Enums.*;

public class Main {
    public static void main(String[] args) {
        RadarController radar = new RadarController();
        radar.createObservation("ABC1234", CarType.PrivateCar, 94, SeatbeltStatus.NotFastened);
        radar.createObservation("XYZ555", CarType.Truck, 70, SeatbeltStatus.Fastened);
        radar.createObservation("MMM111", CarType.PrivateCar, 60, SeatbeltStatus.Fastened);
        radar.createObservation("KKK222", CarType.Truck, 90, SeatbeltStatus.NotFastened);
        radar.createObservation("KKK222", CarType.Truck, 55, SeatbeltStatus.NotFastened);
        System.out.println();
        radar.getAllPossibleFines();
        System.out.println();
        radar.getAllViolatedRules();

    }
}