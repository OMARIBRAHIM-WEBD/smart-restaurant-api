package com.omari.smartrestaurant.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@Entity
@Table(name = "dining_tables")
public class DiningTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "table_id", nullable = false)
    private Long id;

    @Column(name = "table_number", nullable = false)
    private String tableNumber;

    @Column(name = "seating_capacity", nullable = false)
    private Short seatingCapacity;

    @ColumnDefault("'INACTIVE'")
    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @OneToOne(mappedBy = "table")
    private DiningSession diningSession;

    @OneToOne(mappedBy = "table")
    private QrCode qrCode;


}