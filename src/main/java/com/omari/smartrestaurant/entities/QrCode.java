package com.omari.smartrestaurant.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "qr_codes")
public class QrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "qr_code_id")
    private Long id;

    @OneToOne
    @JoinColumn(name = "table_id")
    private DiningTable table;


    @Column(name = "qr_token", insertable = false, updatable = false)
    private UUID qrToken;

    @Column(name = "created_at")
    private OffsetDateTime createdAt;
}