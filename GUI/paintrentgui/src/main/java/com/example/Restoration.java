package com.example;

import java.time.LocalDate;

public class Restoration {
    //id;paintingid;datum;muvelet;megjegyzes

    private int id;
    private int paintingid;
    private LocalDate datum;
    private String muvelet;
    private String megjegyzes;

    public Restoration() {
        
    }

    public Restoration(int paintingid, LocalDate datum, String muvelet, String megjegyzes) {
        this.paintingid = paintingid;
        this.datum = datum;
        this.muvelet = muvelet;
        this.megjegyzes = megjegyzes;
    }

    public Restoration(int id, int paintingid, LocalDate datum, String muvelet, String megjegyzes) {
        this.id = id;
        this.paintingid = paintingid;
        this.datum = datum;
        this.muvelet = muvelet;
        this.megjegyzes = megjegyzes;
    }

    @Override
    public String toString() {
        return "Restoration{" +
                "id=" + id +
                ", paintingid=" + paintingid +
                ", datum=" + datum +
                ", muvelet='" + muvelet + '\'' +
                ", megjegyzes='" + megjegyzes + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPaintingid() {
        return paintingid;
    }

    public void setPaintingid(int paintingid) {
        this.paintingid = paintingid;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public String getMuvelet() {
        return muvelet;
    }

    public void setMuvelet(String muvelet) {
        this.muvelet = muvelet;
    }

    public String getMegjegyzes() {
        return megjegyzes;
    }

    public void setMegjegyzes(String megjegyzes) {
        this.megjegyzes = megjegyzes;
    }

    
}
