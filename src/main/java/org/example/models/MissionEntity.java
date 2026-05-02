package org.example.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "missions")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class MissionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long internalId;
    public String externalId;
    public String date;
    public String location;
    public String outcome;
    public int damage;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "curse_id")
    private Curse curse;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "mission_id")
    private List<Sorcerer> sorcerers = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "mission_id")
    private List<Technique> techniques = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "mission_extra_params", joinColumns = @JoinColumn(name = "mission_id"))
    @MapKeyColumn(name = "param_name")
    @Column(name = "param_value", columnDefinition = "TEXT")
    private Map<String, String> extraFields = new LinkedHashMap<>();
}