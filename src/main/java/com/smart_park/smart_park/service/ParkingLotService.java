package com.smart_park.smart_park.service;

import com.smart_park.smart_park.entity.ParkingLot;
import com.smart_park.smart_park.repository.ParkingLotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ParkingLotService {

    @Autowired
    private ParkingLotRepository parkingLotRepository;

    private static final int INITIAL_PARKING_SPACE = 0;

    public ParkingLot registerLot(ParkingLot parkingLot) {
        parkingLot.setOccupiedSpaces(INITIAL_PARKING_SPACE);
        return parkingLotRepository.save(parkingLot);
    }

    public Map<String, Integer> getLotStatus(String lotId) {

        ParkingLot lot = parkingLotRepository.findById(lotId)
                .orElseThrow(() -> new RuntimeException("Lot not found"));

        Map<String, Integer> response = new HashMap<>();

        response.put("capacity", lot.getCapacity());
        response.put("occupied", lot.getOccupiedSpaces());
        response.put("available", lot.getCapacity() - lot.getOccupiedSpaces());

        return response;
    }
}
