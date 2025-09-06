package models;

import java.util.List;

public class ParkingLot {

  private String id;
  private List<Level> levels;
  public ParkingLot(String id, List<Level> levels){
    this.id = id;
    this.levels = levels;
  }

  public String getId(){
    return this.id;
  }

  public List<Level> getLevels() {
    return levels;
  }

  public void addNewLevel(Level level){
    this.levels.add(level);
  }
}
