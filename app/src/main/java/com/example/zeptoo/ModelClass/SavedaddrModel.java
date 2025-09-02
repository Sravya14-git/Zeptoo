package com.example.zeptoo.ModelClass;

public class SavedaddrModel {
    private String title;
    private String details;
    private String label;

    String house;
    String building;
    String landmark;

    public String getHouse() {
        return house;
    }

    public void setHouse(String house) {
        this.house = house;
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }

    public SavedaddrModel(String title, String details, String house, String building, String landmark) {
        this.title = title;
        this.details = details;
        this.house = house;
        this.building = building;
        this.landmark = landmark;
        this.label = label;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
}
