package com.gestion.eventos.api.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString(exclude = {"roles", "attendedEvents"})
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String username;
    private String email;
    private String password;

    @ManyToMany(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id")
    )
    private Set<Role> roles = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "user_attended_events",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "event_id")
    )
    private Set<Event> attendedEvents = new HashSet<>();

    public void addAttendedEvent(Event event) {
        this.attendedEvents.add(event);
        event.getAttendedUsers().add(this);
    }

    public void removeAttendedEvent(Event event) {
        this.attendedEvents.remove(event);
        event.getAttendedUsers().remove(this);
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Entity
    @Table(name = "categories")
    public static class Category {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(unique = false,updatable = true)
        private String name;
        @Column(length = 500)
        private String descripcion;

         }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Entity
    @Table(name = "speakers")
    public static class Speaker {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;
        @Column(nullable = false, unique = true)
        private String email;
        private String bio;

        @ManyToMany(mappedBy = "speakers")
        private Set<Event> events = new HashSet<>();
    }
}
