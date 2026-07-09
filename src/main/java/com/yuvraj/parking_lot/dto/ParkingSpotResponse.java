package com.yuvraj.parking_lot.dto;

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
public class ParkingSpotResponse {

    private Long id;
    private String spotNumber;
    private ParkingSpotType type;
    private Boolean isOccupied;
    private Long floorId;
    private Integer floorNumber;
}
