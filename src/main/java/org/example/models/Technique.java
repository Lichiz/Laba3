package org.example.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "techniques")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Technique {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(name = "technique_user")
    private String user;
    private int power;
    @ManyToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;
}