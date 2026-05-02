package org.example.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sorcerers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sorcerer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long internalId;
    private String name;
    private String rank;

    @ManyToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;
}