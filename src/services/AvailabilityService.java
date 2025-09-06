package services;

import enums.SpotAvailabilityOperation;
import enums.VehicleType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import models.Level;
import models.Spot;
import util.Pair;

public class AvailabilityService {

  private List<Level> allLevels;

  private Map<VehicleType, List<Pair<Level, Spot>>> vehicleTypeAvailabilityMap;

  public AvailabilityService(List<Level> allLevels) {
    this.allLevels = allLevels;
    this.vehicleTypeAvailabilityMap = new HashMap<>();
    initVehicleTypeAvailabilityMap();
  }

  private void initVehicleTypeAvailabilityMap() {
    for (Level level : this.allLevels) {
      for (Spot spot : level.getAllSpots()) {
        VehicleType vehicleType = spot.getAllowedVehicleType();
        vehicleTypeAvailabilityMap
            .computeIfAbsent(vehicleType, k -> new ArrayList<>())
            .add(new Pair<>(level, spot));
      }
    }
  }

  // need to assign spot based on vehicle type
  public Pair<Level, Spot> assignParkingSpot(VehicleType vehicleType){
    return this.vehicleTypeAvailabilityMap.get(vehicleType).get(0);
  }

  public boolean isLotVacant() {
    return allLevels != null && allLevels.stream().anyMatch(Level::isVacant);
  }

  public boolean isLotVacant(VehicleType vehicleType){
    return !vehicleTypeAvailabilityMap.get(vehicleType).isEmpty();
  }

  // helper method to update availability map
  public void updateSpotsAvailability(Pair<Level, Spot> spot, VehicleType vehicleType, SpotAvailabilityOperation operation){
    switch (operation){
      case REMOVE -> removeSpot(vehicleType, spot);
      case ADD -> addSpot(vehicleType, spot);
    }
  }

  private void addSpot(VehicleType vehicleType, Pair<Level, Spot> spot) {
    this.vehicleTypeAvailabilityMap.get(vehicleType).add(spot);
  }

  private void removeSpot(VehicleType vehicleType, Pair<Level, Spot> spot) {
    this.vehicleTypeAvailabilityMap.get(vehicleType).remove(spot);
  }


}
