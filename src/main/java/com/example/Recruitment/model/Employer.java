package com.example.Recruitment.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String contactPerson;
    private String email;
    private String phone;
    private String address;

    // 🔹 An employer can post multiple job applications
    @OneToMany(mappedBy = "employer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications;

    // 🔹 Employer can also have a location (optional)
    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    // Backwards-compatible alias: service layer may expect getName()/setName() for contact person
    public String getName() {
        return this.contactPerson;
    }

    public void setName(String name) {
        this.contactPerson = name;
    }
}
