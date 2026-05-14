package com.example.lostfoundmap;

public class LostFoundItem {
    public int id;
    public String postType;
    public String name;
    public String phone;
    public String description;
    public String date;
    public String locationName;
    public double latitude;
    public double longitude;
    public String category;
    public String timestamp;

    public LostFoundItem(int id, String postType, String name, String phone, String description,
                         String date, String locationName, double latitude, double longitude,
                         String category, String timestamp) {
        this.id = id;
        this.postType = postType;
        this.name = name;
        this.phone = phone;
        this.description = description;
        this.date = date;
        this.locationName = locationName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.category = category;
        this.timestamp = timestamp;
    }
}