package com.example.Recruitment.service;

import com.example.Recruitment.model.Location;
import com.example.Recruitment.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    // 🔹 Create or Update a Location
    public Location saveLocation(Location location) {
        return locationRepository.save(location);
    }

    // 🔹 Get All Locations 
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    // 🔹 Get Location by ID
    public Optional<Location> getLocationById(Long id) {
        return locationRepository.findById(id);
    }

    // 🔹 Delete Location by ID
    public void deleteLocation(Long id) {
        locationRepository.deleteById(id);
    }
}
