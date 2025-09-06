package services.HandlerImpl;

import enums.SpotAvailabilityOperation;
import enums.VehicleState;
import models.Level;
import models.Spot;
import models.Vehicle;
import services.AvailabilityService;
import services.IHandler;
import util.Pair;

public class IHandlerEntryImpl implements IHandler {

  @Override
  public void process(Vehicle vehicle, Pair<Level, Spot> spotLocation, AvailabilityService availabilityService) {

    Level parkedLevel = spotLocation.getKey();
    Spot parkedSpot = spotLocation.getValue();
    if(vehicle.isEntering()){
      // Park the vehicle
      vehicle.park(spotLocation);
      //update spot
      parkedSpot.markOccupied();
      //update level
      parkedLevel.updateSpotAvailability(parkedSpot, SpotAvailabilityOperation.REMOVE);
     // Update availability service
      availabilityService.updateSpotsAvailability(spotLocation, vehicle.getVehicleType(), SpotAvailabilityOperation.REMOVE);
    }

  }
}
