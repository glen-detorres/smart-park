package com.smart_park.smart_park.entity;

import com.smart_park.smart_park.enums.VehicleType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Vehicle {

    @Id
    @Pattern(regexp = "^[A-Za-z0-9-]+$")
    private String licensePlate;

    @Enumerated(EnumType.STRING)
    private VehicleType type;

    @Pattern(regexp = "^[A-Za-z ]+$")
    private String ownerName;

    private String parkedLotId;
}
