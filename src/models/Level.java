package models;

import enums.SpotAvailabilityOperation;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Level {

  private String id;
  private List<Spot> allSpots;
  private Set<Spot> availableSpots;

  private boolean isVacant;

  public Level(String id, List<Spot> spots){
    this.id = id;
    this.allSpots = spots;
    this.availableSpots = spots.stream().collect(Collectors.toSet());
    this.isVacant = true;
  }

  public String getId() {
    return this.id;
  }

  public List<Spot> getAllSpots() {
    return this.allSpots;
  }

  public void addNewSpot(Spot spot){
    this.allSpots.add(spot);
    this.availableSpots.add(spot);
  }

  public int getAllSpotsCount(){
    return this.allSpots.size();
  }

  public int getAvailableSpotsCount(){
    return this.availableSpots.size();
  }

  public Set<Spot> getAvailableSpots() {
    return this.availableSpots;
  }

  public void updateSpotAvailability(Spot spot, SpotAvailabilityOperation operation){
  switch (operation){
    case ADD -> addSpotAvailability(spot);
    case REMOVE -> removeSpotAvailability(spot);
  }
  }

  public boolean isVacant(){
    return this.isVacant;
  }

  private void addSpotAvailability(Spot spot){
    this.availableSpots.add(spot);
  }

  private void removeSpotAvailability(Spot spot){
    this.availableSpots.remove(spot);
  }


}
