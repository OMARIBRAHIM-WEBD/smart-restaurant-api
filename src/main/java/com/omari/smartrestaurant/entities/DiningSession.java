package com.omari.smartrestaurant.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "dining_sessions")
public class DiningSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dining_session_id")
    private Long id;

    @OneToOne
    @JoinColumn(name = "table_id")
    private DiningTable table;

    @Column(name = "status")
    private String status;

    @Column(name = "started_at")
    private OffsetDateTime startedAt;

    @Column(name = "closed_at")
    private OffsetDateTime closedAt;

    @OneToMany(mappedBy = "session")
    private Set<Cart> carts = new LinkedHashSet<>();

    @OneToMany(mappedBy = "session")
    private Set<Order> orders = new LinkedHashSet<>();

    @OneToMany(mappedBy = "session")
    private Set<Payment> payments = new LinkedHashSet<>();
}