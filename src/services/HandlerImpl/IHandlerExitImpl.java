package services.HandlerImpl;

import enums.SpotAvailabilityOperation;
import enums.VehicleState;
import models.Level;
import models.Spot;
import models.Vehicle;
import services.AvailabilityService;
import services.IHandler;
import util.Pair;

public class IHandlerExitImpl implements IHandler {

  @Override
  public void process(Vehicle vehicle, Pair<Level, Spot> spotLocation, AvailabilityService availabilityService) {

    Level parkedLevel = spotLocation.getKey();
    Spot parkedSpot = spotLocation.getValue();
    if(vehicle.isExiting()){
      vehicle.unPark();
      parkedSpot.markUnoccupied();
      parkedLevel.updateSpotAvailability(parkedSpot, SpotAvailabilityOperation.ADD);
      availabilityService.updateSpotsAvailability(spotLocation, vehicle.getVehicleType(), SpotAvailabilityOperation.ADD);
    }

  }
}
