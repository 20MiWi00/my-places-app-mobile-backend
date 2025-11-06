package com.example.placesApp.controller;

import com.example.placesApp.mapper.PlaceMapper;
import com.example.placesApp.model.PlaceDAO;
import com.example.placesApp.model.PlaceRequest;
import com.example.placesApp.model.PlaceResponse;
import com.example.placesApp.model.PlaceShortResponse;
import com.example.placesApp.repository.PlaceRepository;
import com.example.placesApp.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/places")
public class PlaceController {

    @Autowired
    private PlaceRepository placeRepository;

    @Autowired
    private FileStorageService fileStorageService;

    @Autowired
    private ObjectMapper objectMapper;

    @Value("${app.server.address}")
    private String serverAddress;

    @GetMapping
    public ResponseEntity<List<PlaceShortResponse>> getPlaces() {
        List<PlaceDAO> placeDAOList = placeRepository.findAll();
        return ResponseEntity.ok(
                placeDAOList.stream()
                .map(PlaceMapper::toShortDTO)
                .collect(Collectors.toList())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlaceResponse> getPlaceById(@PathVariable String id){
        return placeRepository.findById(id)
                .map(PlaceMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<PlaceDAO> createPlace(
            @RequestPart("placeData") String placeDataJson,
            @RequestPart("photo") MultipartFile photo
    ) {
        PlaceRequest placeData;
        try {
            placeData = objectMapper.readValue(placeDataJson, PlaceRequest.class);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid placeData JSON format", e);
        }
        PlaceDAO newPlace = PlaceMapper.toDAO(placeData);
        String photoFileName = fileStorageService.store(photo);
        String photoUrl = serverAddress + "/images/" + photoFileName;

        newPlace.setPhotoUrl(photoUrl);
        PlaceDAO savedPlace = placeRepository.save(newPlace);
        return ResponseEntity.ok(savedPlace);
    }
}
