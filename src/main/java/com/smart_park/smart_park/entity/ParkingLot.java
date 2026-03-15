package com.smart_park.smart_park.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ParkingLot {

    @Id
    @Column(length = 50)
    private String lotId;

    private String location;

    private int capacity;

    private int occupiedSpaces;
}
