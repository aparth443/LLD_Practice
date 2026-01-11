import Model.ParkingLot;
import Model.Ticket;
import Model.Vehicle;
import Model.VehicleType;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot(20,10);
        Vehicle myBike = new Vehicle("GJ01CD0294", VehicleType.Bike);
        Vehicle myCar = new Vehicle("KA01CD1653",VehicleType.Car);
        Ticket bikeTicket = parkingLot.ParkVehicle(myBike);
        Ticket carTicket = parkingLot.ParkVehicle(myCar);

        parkingLot.UnparkVehicle(bikeTicket);
        parkingLot.UnparkVehicle(carTicket);
    }
}