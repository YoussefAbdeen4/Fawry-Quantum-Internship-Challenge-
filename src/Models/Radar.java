package Models;

import Enums.*;

import java.time.LocalDateTime;


public class Radar {
    private String plateNumber;
    private LocalDateTime date;
   private CarType carType;
   private int speed;
   private SeatbeltStatus seatbeltStatus;

    public Radar() {
    }

    public Radar(String plateNumber, LocalDateTime date, CarType carType, int speed, SeatbeltStatus seatbeltStatus) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltStatus = seatbeltStatus;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public SeatbeltStatus getSeatbeltStatus() {
        return seatbeltStatus;
    }

    public void setSeatbeltStatus(SeatbeltStatus seatbeltStatus) {
        this.seatbeltStatus = seatbeltStatus;
    }
}
