package com.example;

import java.time.LocalDate;

public class Booking {

    private int id;
    private LocalDate startDate;
    private LocalDate endDate;
    private int carId;
    private long totalPrice;
    private String userUID;

    public Booking(int id, LocalDate startDate, LocalDate endDate, int carId, long totalPrice, String userUID) 
    {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.carId = carId;
        this.totalPrice = totalPrice;
        this.userUID = userUID;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", carId=" + carId +
                ", totalPrice=" + totalPrice +
                ", userUID='" + userUID + '\'' +
                '}';
    }

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(long totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getUserUID() {
        return userUID;
    }

    public void setUserUID(String userUID) {
        this.userUID = userUID;
    }

    
}
