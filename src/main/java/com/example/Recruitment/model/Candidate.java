package com.example.Recruitment.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String phone;
    private String resumeLink;  // URL or filename for uploaded CV
    private String skills;

    // 🔹 A candidate has one location
    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    // 🔹 A candidate can have multiple applications
    @OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications;

    // Backwards-compatible aliases: some services expect getName()/getResume()
    public String getName() {
        return this.fullName;
    }

    public void setName(String name) {
        this.fullName = name;
    }

    public String getResume() {
        return this.resumeLink;
    }

    public void setResume(String resume) {
        this.resumeLink = resume;
    }
}
