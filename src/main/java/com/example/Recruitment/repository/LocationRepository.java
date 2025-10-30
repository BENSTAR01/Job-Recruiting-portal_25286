package com.example.Recruitment.repository;

import com.example.Recruitment.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {
    List<Location> findByCountryIgnoreCase(String country);
    List<Location> findByCityIgnoreCase(String city);
}
