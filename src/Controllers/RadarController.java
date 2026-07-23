package Controllers;
import Enums.*;
import Models.*;
import Rules.*;
import java.time.LocalDateTime;
import java.util.*;

public class RadarController {
    private final List<Radar> observations = new ArrayList<>();
    private final List<IRadarRules> rules = new ArrayList<>();
    private final Map<String, Integer> fines = new HashMap<>();
    private final Map<String, Integer> violatedRules = new HashMap<>();
    public RadarController(){
        rules.add(new PrivateCarSpeedRule());
        rules.add(new SeatbeltRule());
        rules.add(new TruckSpeedRule());
    }
    public void addRule(IRadarRules rule){
        rules.add(rule);
    }
    public void createObservation(String plateNumber, CarType carType, int speed, SeatbeltStatus seatbeltStatus){
        Radar radar = new Radar(plateNumber, LocalDateTime.now(),carType,speed,seatbeltStatus);
        observations.add(radar);
        createViolation(radar);
    }
    private void createViolation(Radar radar){
        List<Violation> violations = new ArrayList<>();
        int total = 0;
        for (IRadarRules rule: rules) {
            Violation violation = rule.rule(radar);
            if (violation != null){
                violations.add(violation);
                total+=violation.getFee();
                violatedRules.put(violation.getName(),
                        violatedRules.getOrDefault(violation.getName(), 0) + 1);
            }
        }
        if (!violations.isEmpty()){
            fines.put(radar.getPlateNumber(),
                    fines.getOrDefault(radar.getPlateNumber(),0)+total);
            printFine(radar,violations,total);
        }
    }
    private void printFine(Radar radar,List<Violation>violations, int total){
        System.out.println("Traffic");
        System.out.println("for car " + radar.getPlateNumber());
        System.out.println("Total amount: " + total + " EGP");
        System.out.println("Violations:");
        for (Violation violation : violations) {
            System.out.println("- " + violation.getDesc() + " : " + violation.getFee() + " EGP");
        }
        System.out.println();
    }
    public void getAllPossibleFines() {
        System.out.println("===== All Fines =====");
        for (String plate : fines.keySet()) {
            System.out.println(plate + " -> " + fines.get(plate) + " EGP");
        }
    }
    public void getAllViolatedRules() {
        System.out.println("===== Violated Rules =====");
        for (String rule : violatedRules.keySet()) {
            System.out.println(rule + " -> " + violatedRules.get(rule));
        }
    }
}
