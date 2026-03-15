package com.smart_park.smart_park.repository;

import com.smart_park.smart_park.entity.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingLotRepository
        extends JpaRepository<ParkingLot, String> {
}
