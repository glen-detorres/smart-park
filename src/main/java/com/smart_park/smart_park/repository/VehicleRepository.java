package com.smart_park.smart_park.repository;

import com.smart_park.smart_park.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    List<Vehicle> findByParkedLotId(String lotId);
}
