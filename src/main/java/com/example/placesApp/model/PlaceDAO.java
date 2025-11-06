package com.example.placesApp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "places")
public class PlaceDAO {

    @Id
    private String id;
    private String name;
    private String description;
    private double rating;
    private String photoUrl;
    private String phone;
    private Location location;

}
