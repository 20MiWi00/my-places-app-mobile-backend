package com.example.placesApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaceResponse {
    private String id;
    private String name;
    private String description;
    private double rating;
    private String photoUrl;
    private String phone;
    private Location location;
}
