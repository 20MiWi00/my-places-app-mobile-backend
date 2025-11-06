package com.example.placesApp.repository;

import com.example.placesApp.model.PlaceDAO;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlaceRepository extends MongoRepository<PlaceDAO, String> {
}