package com.yuvraj.parking_lot.dto;

import java.util.Map;

import com.yuvraj.parking_lot.entity.enums.ParkingSpotType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailabilityResponse {

    private Map<ParkingSpotType, Long> availableSpots;
    private long totalAvailable;
}
