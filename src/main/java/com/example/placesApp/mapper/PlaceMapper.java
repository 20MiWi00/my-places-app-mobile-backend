package com.example.placesApp.mapper;

import com.example.placesApp.model.*;

public class PlaceMapper {

    public static PlaceDAO toDAO(PlaceRequest placeRequest) {
        if (placeRequest == null)
            return null;

        Location location = null;
        if(placeRequest.getLatitude() != null && placeRequest.getLongitude() != null){
            location = new Location(placeRequest.getLatitude(), placeRequest.getLongitude());
        }

        return new PlaceDAO(
            null,
                placeRequest.getName(),
                placeRequest.getDescription(),
                placeRequest.getRating(),
                null,
                placeRequest.getPhone(),
                location
        );
    }

    public static PlaceShortResponse toShortDTO(PlaceDAO placeDAO){
        if (placeDAO == null)
            return null;

        return new PlaceShortResponse(
                placeDAO.getId(),
                placeDAO.getName(),
                placeDAO.getPhotoUrl(),
                placeDAO.getRating()
        );
    }

    public static PlaceResponse toDTO (PlaceDAO placeDAO){
        if(placeDAO == null)
            return null;

        return new PlaceResponse(
                placeDAO.getId(),
                placeDAO.getName(),
                placeDAO.getDescription(),
                placeDAO.getRating(),
                placeDAO.getPhotoUrl(),
                placeDAO.getPhone(),
                placeDAO.getLocation()
        );
    }
}
