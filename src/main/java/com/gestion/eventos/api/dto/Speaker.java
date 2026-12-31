package com.gestion.eventos.api.dto;

import com.gestion.eventos.api.domain.Event;
import io.jsonwebtoken.security.MacAlgorithm;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "speakers")
public class Speaker {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false, unique = true)
    private String email;
    private String bio;

    @ManyToMany(mappedBy = "speakers")
    private Set<Event> events = new HashSet<>();
}
