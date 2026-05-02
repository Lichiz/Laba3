package org.example.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "missions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long internalId;

    @JsonProperty("missionId")
    private String id;
    private String date;
    private String location;

    @JsonProperty("damageCost")
    private int damage;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "curse_id")
    private Curse curse;

    @OneToMany(mappedBy = "mission", cascade = CascadeType.ALL)
    private List<Sorcerer> sorcerers = new ArrayList<>();

    @OneToMany(mappedBy = "mission", cascade = CascadeType.ALL)
    private List<Technique> techniques = new ArrayList<>();
    private String outcome;

    @ElementCollection
    @CollectionTable(name = "mission_extra_params", joinColumns = @JoinColumn(name = "mission_id"))
    @MapKeyColumn(name = "param_name")
    @Column(name = "param_value")
    private Map<String, String> extraFields = new LinkedHashMap<>();

    @JsonAnySetter
    public void addExtra(String key, Object value) {
        this.extraFields.put(key, value.toString());
    }
}