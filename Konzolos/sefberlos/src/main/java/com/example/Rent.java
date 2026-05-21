package com.example;

import java.time.LocalDate;

public class Rent {
//     uid – a bérlő azonosítója (egész szám),
// • chefid – a bérelt séf azonosítója (egész szám),
// • startdate – a bérlés kezdete (formátum: yyyy-MM-dd),
// • enddate – a bérlés vége (formátum: yyyy-MM-dd),
// • daily_rate – a séf napi bérleti díja (euróban),
// • name – a séf neve,
// • cuisine – a séf által képviselt konyhatípus (pl. Italian, French, Japanese stb.).

    private int uid;
    private int chefid;
    private LocalDate startdate;
    private LocalDate enddate;
    private double daily_rate;
    private String name;
    private String cuisine;

    public Rent(int uid, int chefid, LocalDate startdate, LocalDate enddate, double daily_rate, String name, String cuisine) {
        this.uid = uid;
        this.chefid = chefid;
        this.startdate = startdate;
        this.enddate = enddate;
        this.daily_rate = daily_rate;
        this.name = name;
        this.cuisine = cuisine;
    }

    public Rent() {}

    @Override
    public String toString() {
        return "Rent{" +
                "uid=" + uid +
                ", chefid=" + chefid +
                ", startdate=" + startdate +
                ", enddate=" + enddate +
                ", daily_rate=" + daily_rate +
                ", name='" + name + '\'' +
                ", cuisine='" + cuisine + '\'' +
                '}';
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

    public double getDaily_rate() {
        return daily_rate;
    }

    public void setDaily_rate(double daily_rate) {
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

    public double getTotalPrice() {
        long days = startdate.until(enddate, java.time.temporal.ChronoUnit.DAYS) + 1;
        return days * daily_rate;
    }
}
