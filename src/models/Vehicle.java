package models;

import enums.VehicleState;
import enums.VehicleType;
import util.Pair;

public class Vehicle {

  private String id;
  private VehicleType vehicleType;
  private boolean isParked;
  private Pair<Level,Spot> parkedLocation;
  private VehicleState vehicleState;

  public Vehicle(String id, VehicleType vehicleType){
    this.id = id;
    this.vehicleType = vehicleType;
    this.isParked = false;
    this.parkedLocation = new Pair();
    this.vehicleState = VehicleState.UNKNOWN;
  }

  public String getId() {
    return id;
  }

  public VehicleType getVehicleType() {
    return vehicleType;
  }

  public boolean isParked() {
    return isParked;
  }

  public void park(Pair<Level, Spot> spotLocation) {
    isParked = true;
    this.setParkedLocation(spotLocation);
    this.vehicleState = VehicleState.PARKED;
  }

  public void unPark() {
    isParked = false;
    this.clearParkedLocation();
    this.vehicleState = VehicleState.LEFT;
  }

  public Pair<Level, Spot> getParkedLocation() {
    return parkedLocation;
  }

  public void setParkedLocation(Pair<Level, Spot> parkedLocation) {
    this.parkedLocation = parkedLocation;
  }

  public void clearParkedLocation(){
    this.parkedLocation = new Pair<>();
  }

  public VehicleState getVehicleState() {
    return vehicleState;
  }

  public void setVehicleState(VehicleState vehicleState) {
    this.vehicleState = vehicleState;
  }

  public boolean isEntering(){
    return this.vehicleState == VehicleState.ENTERING;
  }

  public boolean isExiting(){
    return this.vehicleState == VehicleState.EXITING;
  }
}
