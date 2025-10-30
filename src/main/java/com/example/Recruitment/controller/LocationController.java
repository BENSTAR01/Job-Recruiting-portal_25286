package com.example.Recruitment.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Recruitment.model.Location;
import com.example.Recruitment.repository.LocationRepository;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*")
public class LocationController {

    @Autowired
    private LocationRepository locationRepository;

    // ✅ Create a new location
    @PostMapping
    public Location createLocation(@RequestBody Location location) {
        return locationRepository.save(location);
    }

    // ✅ Get all locations
    @GetMapping
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    // ✅ Get paginated locations (page, size)
    @GetMapping("/page")
    public Page<Location> getPaginatedLocations(@RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "5") int size) {
        return locationRepository.findAll(PageRequest.of(page, size));
    }

    // ✅ Get location by ID
    @GetMapping("/{id}")
    public Optional<Location> getLocationById(@PathVariable Long id) {
        return locationRepository.findById(id);
    }

    // ✅ Update location
    @PutMapping("/{id}")
    public Location updateLocation(@PathVariable Long id, @RequestBody Location updatedLocation) {
        return locationRepository.findById(id).map(location -> {
            location.setCountry(updatedLocation.getCountry());
            location.setCity(updatedLocation.getCity());
            location.setDistrict(updatedLocation.getDistrict());
            return locationRepository.save(location);
        }).orElseThrow(() -> new RuntimeException("Location not found with id " + id));
    }

    // ✅ Delete location
    @DeleteMapping("/{id}")
    public String deleteLocation(@PathVariable Long id) {
        locationRepository.deleteById(id);
        return "Location deleted successfully!";
    }

    // ✅ Custom queries
    @GetMapping("/search/country/{country}")
    public List<Location> findByCountry(@PathVariable String country) {
        List<Location> all = locationRepository.findAll();
        return all.stream()
                .filter(l -> l.getCountry() != null && l.getCountry().equalsIgnoreCase(country))
                .toList();
    }

    @GetMapping("/search/city/{city}")
    public List<Location> findByCity(@PathVariable String city) {
        List<Location> all = locationRepository.findAll();
        return all.stream()
                .filter(l -> l.getCity() != null && l.getCity().equalsIgnoreCase(city))
                .toList();
    }
}
