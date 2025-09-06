import enums.VehicleState;
import enums.VehicleType;
import java.util.List;
import java.util.Map;
import models.Level;
import models.ParkingLot;
import models.Spot;
import models.Vehicle;
import services.AvailabilityService;
import services.HandlerImpl.IHandlerEntryImpl;
import services.HandlerImpl.IHandlerExitImpl;
import services.IHandler;
import util.Pair;

public class Main {

  public static void main(String[] args) {
    Spot spot1 = new Spot("SPOT1", VehicleType.CAR);
    Level level1 = new Level("LEVEL1", List.of(spot1));
    ParkingLot parkingLot = new ParkingLot("LOT1", List.of(level1));

    IHandler entryHandler = new IHandlerEntryImpl();
    IHandler exitHandler = new IHandlerExitImpl();
    AvailabilityService availabilityService = new AvailabilityService(List.of(level1));

    Vehicle vehicle = new Vehicle("VEHICLE1", VehicleType.CAR);
    vehicle.setVehicleState(VehicleState.ENTERING);
    Pair<Level, Spot> spotToPark = availabilityService.assignParkingSpot(vehicle.getVehicleType());
    entryHandler.process(vehicle, spotToPark, availabilityService );

    // CAR PARKED

    // NOW UNPARK
    vehicle.setVehicleState(VehicleState.EXITING);
    exitHandler.process(vehicle, vehicle.getParkedLocation(), availabilityService);

    // For the sake of verifying
    if(vehicle.getVehicleState() == VehicleState.LEFT){
      System.out.println("SUCCESS");
    }
  }
}