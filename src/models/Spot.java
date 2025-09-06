package models;

import enums.VehicleType;

public class Spot {

  private String id;
  private VehicleType allowedVehicleType;
  private boolean isOccupied;

  public Spot(String id, VehicleType allowedVehicleType){
    this.id = id;
    this.allowedVehicleType = allowedVehicleType;
    this.isOccupied = false;
  }

  public String getId() {
    return this.id;
  }

  public VehicleType getAllowedVehicleType() {
    return this.allowedVehicleType;
  }

  public void updateAllowedVehicleType(VehicleType vehicleType){ this.allowedVehicleType = allowedVehicleType;}

  public boolean isOccupied() {
    return isOccupied;
  }

  public void markOccupied(){
    this.isOccupied = true;
  }

  public void markUnoccupied() { this.isOccupied = false; }
}

