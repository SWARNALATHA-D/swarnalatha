package com.example.ridesurge.service;

import com.example.ridesurge.entity.Ride;
import com.example.ridesurge.response.RideResponse;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RideService {

    public RideResponse getSurgeRides() {

        List<Ride> rides = Arrays.asList(
                new Ride(1, 200, true, 60),
                new Ride(2, 150, false, 40),
                new Ride(3, 300, true, 80)
        );

        List<Ride> surgeRides = rides.stream()
                .filter(ride -> ride.isPeakTime() && ride.getDemand() > 50)
                .map(ride -> new Ride(
                        ride.getId(),
                        ride.getFare() + (ride.getFare() * 25 / 100),
                        ride.isPeakTime(),
                        ride.getDemand()
                ))
                .collect(Collectors.toList());

        double totalFare = surgeRides.stream()
                .mapToDouble(Ride::getFare)
                .sum();

        return new RideResponse(surgeRides.size(), totalFare, surgeRides);
    }
}
