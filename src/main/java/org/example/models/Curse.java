package org.example.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "curses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long internalId;

    private String name;
    private String level;

    @ManyToOne
    @JoinColumn(name = "mission_id")
    private Mission mission;
}