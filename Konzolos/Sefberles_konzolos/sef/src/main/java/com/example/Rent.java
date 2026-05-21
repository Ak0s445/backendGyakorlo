package com.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rent {
    private int uid;
    private int chefid;
    private LocalDate startdate;
    private LocalDate enddate;
    private int daily_rate;
    private String name;
    private String cuisine;
    private long totalPrice;

    public Rent() {}

    public Rent(int uid, int chefid, LocalDate startdate, LocalDate enddate, int daily_rate, String name, String cuisine) {
        this.uid = uid;
        this.chefid = chefid;
        this.startdate = startdate;
        this.enddate = enddate;
        this.daily_rate = daily_rate;
        this.name = name;
        this.cuisine = cuisine;
        calcAndSetTotalPrice();
    }


    @Override
    public String toString() {
        return "Rent [uid=" + uid + ", chefid=" + chefid + ", startdate=" + startdate + ", enddate=" + enddate
                + ", daily_rate=" + daily_rate + ", name=" + name + ", cuisine=" + cuisine + ", totalPrice="
                + totalPrice + "]";
    }

    
    public void calcAndSetTotalPrice() {
        long days = ChronoUnit.DAYS.between(startdate, enddate) +1;
        totalPrice = days * daily_rate;
    }
    public int getUid() {
        return uid;
    }
    public void setUid(int uid) {
        this.uid = uid;
    }
    public int getChefid() {
        return chefid;
    }
    public void setChefid(int chefid) {
        this.chefid = chefid;
    }
    public LocalDate getStartdate() {
        return startdate;
    }
    public void setStartdate(LocalDate startdate) {
        this.startdate = startdate;
    }
    public LocalDate getEnddate() {
        return enddate;
    }
    public void setEnddate(LocalDate enddate) {
        this.enddate = enddate;
    }
    public int getDaily_rate() {
        return daily_rate;
    }
    public void setDaily_rate(int daily_rate) {
        this.daily_rate = daily_rate;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCuisine() {
        return cuisine;
    }
    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }
    public long getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(long totalPrice) {
        this.totalPrice = totalPrice;
    }

    
}