package com.example.Recruitment.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "locations",
    indexes = {
        @Index(name = "idx_location_country", columnList = "country"),
        @Index(name = "idx_location_city", columnList = "city")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "country", length = 100, nullable = false)
    private String country;

    @Column(name = "city", length = 100, nullable = false)
    private String city;

    @Column(name = "district", length = 100)
    private String district;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id", foreignKey = @ForeignKey(name = "fk_location_candidate"))
    private Candidate candidate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employer_id", foreignKey = @ForeignKey(name = "fk_location_employer"))
    private Employer employer;
}
