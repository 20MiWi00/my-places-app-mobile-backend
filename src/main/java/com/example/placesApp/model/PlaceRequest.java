package com.example.placesApp.model;

import lombok.Data;

@Data
public class PlaceRequest {
    private String name;
    private String description;
    private double rating;
    private String phone;
    private String latitude;
    private String longitude;

}
