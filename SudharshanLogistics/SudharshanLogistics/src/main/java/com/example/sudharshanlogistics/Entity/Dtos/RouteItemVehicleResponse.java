package com.example.sudharshanlogistics.Entity.Dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RouteItemVehicleResponse {
  private String startLocation;
  private String endLocation;
  private Integer itemQuantity;
  private String itemDescription;
  private String vehicleNumber;

  public RouteItemVehicleResponse(String startLocation, String endLocation, Integer itemQuantity, String itemDescription, String vehicleNumber) {
    this.startLocation = startLocation;
    this.endLocation = endLocation;
    this.itemQuantity = itemQuantity;
    this.vehicleNumber = vehicleNumber;
    this.itemDescription = itemDescription;
  }
}
