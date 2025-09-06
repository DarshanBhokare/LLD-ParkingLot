package services;

import models.Level;
import models.Spot;
import models.Vehicle;
import util.Pair;

public interface IHandler {

  void process(Vehicle vehicle, Pair<Level, Spot> spotLocation, AvailabilityService availabilityService);

}
