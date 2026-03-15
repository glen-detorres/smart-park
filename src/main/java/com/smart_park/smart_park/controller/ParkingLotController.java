package com.smart_park.smart_park.controller;

import com.smart_park.smart_park.entity.ParkingLot;
import com.smart_park.smart_park.service.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/parking-lot")
public class ParkingLotController {

    @Autowired
    ParkingLotService parkingLotService;

    @PostMapping
    public ParkingLot createLot(@RequestBody ParkingLot parkingLot){
        return parkingLotService.registerLot(parkingLot);
    }

    @GetMapping("/{lotId}/status")
    public Map<String,Integer> getLotStatus(@PathVariable String lotId){
        return parkingLotService.getLotStatus(lotId);
    }
}
