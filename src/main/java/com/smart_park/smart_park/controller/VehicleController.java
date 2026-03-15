package com.smart_park.smart_park.controller;

import com.smart_park.smart_park.entity.Vehicle;
import com.smart_park.smart_park.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    VehicleService vehicleService;

    @PostMapping
    public Vehicle registerVehicle(@RequestBody Vehicle vehicle){
        return vehicleService.registerVehicle(vehicle);
    }

}
