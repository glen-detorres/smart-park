package com.smart_park.smart_park.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.smart_park.smart_park.entity.ParkingLot;
import com.smart_park.smart_park.entity.Vehicle;
import com.smart_park.smart_park.repository.ParkingLotRepository;
import com.smart_park.smart_park.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class ParkingServiceTest {

    @Mock
    private ParkingLotRepository lotRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private ParkingService parkingService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCheckInVehicle_success() {

        ParkingLot lot = new ParkingLot();
        lot.setLotId("LOT-99");
        lot.setCapacity(10);
        lot.setOccupiedSpaces(5);

        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("ABC-123");
        vehicle.setParkedLotId(null);

        when(lotRepository.findById("LOT-99")).thenReturn(Optional.of(lot));
        when(vehicleRepository.findById("ABC-123")).thenReturn(Optional.of(vehicle));

        parkingService.checkInVehicle("LOT-99", "ABC-123");

        assertEquals(6, lot.getOccupiedSpaces());
        assertEquals("LOT-99", vehicle.getParkedLotId());

        verify(lotRepository).save(lot);
        verify(vehicleRepository).save(vehicle);
    }
}