package com.smart_park.smart_park.service;

import com.smart_park.smart_park.entity.ParkingLot;
import com.smart_park.smart_park.entity.Vehicle;
import com.smart_park.smart_park.repository.ParkingLotRepository;
import com.smart_park.smart_park.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingService {

    @Autowired
    ParkingLotRepository parkingLotRepository;

    @Autowired
    VehicleRepository vehicleRepository;

    public String checkInVehicle(String lotId, String licensePlate) {
        ParkingLot parkingLot = parkingLotRepository.findById(lotId)
                .orElseThrow(() -> new RuntimeException("Lot not found"));

        Vehicle vehicle = vehicleRepository.findById(licensePlate)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        if(vehicle.getParkedLotId() != null){
            throw new RuntimeException("Vehicle already parked");
        }

        if(parkingLot.getOccupiedSpaces() >= parkingLot.getCapacity()){
            throw new RuntimeException("Parking lot is full");
        }

        parkingLot.setOccupiedSpaces(parkingLot.getOccupiedSpaces() + 1);
        vehicle.setParkedLotId(lotId);

        parkingLotRepository.save(parkingLot);
        vehicleRepository.save(vehicle);

        return "Vehicle Check-in Success";
    }

    public String checkOutVehicle(String licensePlate) {

        Vehicle vehicle = vehicleRepository.findById(licensePlate)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        if(vehicle.getParkedLotId() == null){
            throw new RuntimeException("Vehicle not parked");
        }

        ParkingLot lot = parkingLotRepository.findById(vehicle.getParkedLotId())
                .orElseThrow(() -> new RuntimeException("Lot not found"));

        lot.setOccupiedSpaces(lot.getOccupiedSpaces() - 1);
        vehicle.setParkedLotId(null);

        parkingLotRepository.save(lot);
        vehicleRepository.save(vehicle);

        return "Vehicle Check-out Success";
    }

    public List<Vehicle> getVehiclesInLot(String lotId){
        return vehicleRepository.findByParkedLotId(lotId);
    }
}
