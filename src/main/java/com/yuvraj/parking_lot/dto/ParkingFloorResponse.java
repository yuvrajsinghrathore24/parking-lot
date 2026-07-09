package com.yuvraj.parking_lot.dto;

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
public class ParkingFloorResponse {

    private Long id;
    private Integer floorNumber;
    private Long parkingLotId;
    private String parkingLotName;
    private int totalSpots;
}
