package com.example.placesApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PlaceShortResponse {
    private String id;
    private String name;
    private String photoUrl;
    private double rating;
}
