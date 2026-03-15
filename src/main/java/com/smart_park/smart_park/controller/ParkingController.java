package com.smart_park.smart_park.controller;

import com.smart_park.smart_park.entity.Vehicle;
import com.smart_park.smart_park.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking")
public class ParkingController {

    @Autowired
    ParkingService parkingService;

    @PostMapping("/checkin")
    public String checkIn(
            @RequestParam String lotId,
            @RequestParam String licensePlate){

        return parkingService.checkInVehicle(lotId, licensePlate);
    }

    @PostMapping("/checkout")
    public String checkOut(
            @RequestParam String licensePlate){

        return parkingService.checkOutVehicle(licensePlate);
    }

    @GetMapping("/lot/{lotId}/vehicles")
    public List<Vehicle> getVehiclesInLot(@PathVariable String lotId){
        return parkingService.getVehiclesInLot(lotId);
    }
}
