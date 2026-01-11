package Model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ParkingLot {
    private List<BikeParkingSlot> bikeParkingSlots;
    private List<CarParkingSlot> carParkingSlots;
    private int bikeSlots;
    private int carSlots;

    public ParkingLot(int bikeSlots, int carSlots){
        this.bikeSlots = bikeSlots;
        this.carSlots = carSlots;
        bikeParkingSlots = new ArrayList<>(bikeSlots);
        carParkingSlots = new ArrayList<>(carSlots);
        for(int i=0;i<bikeSlots;i++){
            BikeParkingSlot bikeParkingSlot = new BikeParkingSlot(i+1);
            bikeParkingSlots.add(bikeParkingSlot);
        }
        for(int i=0;i<carSlots;i++){
            CarParkingSlot carParkingSlot = new CarParkingSlot(i+1);
            carParkingSlots.add(carParkingSlot);
        }
    }

    public Ticket ParkVehicle(Vehicle vehicle){
        VehicleType vehicleType = vehicle.getVehicleType();
        if(vehicleType.equals(VehicleType.Bike)){
            BikeParkingSlot bikeParkingSlot = null;
            for(int i=0;i<bikeParkingSlots.size();i++){
                if(bikeParkingSlots.get(i).isEmpty()){
                    bikeParkingSlot = bikeParkingSlots.get(i);
                }
            }
            if(bikeParkingSlot == null){
                return null;
            }
            bikeParkingSlot.addVehicle(vehicle);
            Ticket ticket = new Ticket(vehicle, LocalDateTime.now(),bikeParkingSlot);
            return ticket;
        }
        if(vehicleType.equals(VehicleType.Car)){
            CarParkingSlot carParkingSlot = null;
            for(int i=0;i<carParkingSlots.size();i++){
                if(carParkingSlots.get(i).isEmpty()){
                    carParkingSlot = carParkingSlots.get(i);
                }
            }
            if(carParkingSlot == null){
                return null;
            }
            carParkingSlot.addVehicle(vehicle);
            Ticket ticket = new Ticket(vehicle, LocalDateTime.now(),carParkingSlot);
            return ticket;
        }
        return null;
    }

    public double calculateFee(LocalDateTime entryTime, LocalDateTime exitTime, int hourlyRate){
        long minutes = Duration.between(entryTime, exitTime).toMinutes() + 200;
        double hours = minutes*(1.0)/60;
        return hours*hourlyRate;
    }

    public double UnparkVehicle(Ticket ticket){
        ParkingSlot parkingSlot = ticket.getParkingSlot();
        LocalDateTime exitTime = LocalDateTime.now();
        LocalDateTime entryTime = ticket.getEntryTime();
        parkingSlot.removeVehicle(ticket.getVehicle());
        int hourlyRate = (parkingSlot instanceof BikeParkingSlot ? BikeParkingSlot.costPerHr : CarParkingSlot.costPerHr);
        double parkingFee = calculateFee(entryTime, exitTime, hourlyRate);
        System.out.println("Unparked vehicle with plate no: " + ticket.getVehicle().getVehicleNo());
        System.out.println("Parking fee collected: " + parkingFee);
        return parkingFee;
    }

}
