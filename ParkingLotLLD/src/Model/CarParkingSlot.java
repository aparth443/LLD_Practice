package Model;

public class CarParkingSlot implements ParkingSlot{
    private int parkingId;
    private boolean isEmpty;
    private Vehicle vehicle;
    public static final int costPerHr = 20;


    public CarParkingSlot(int parkingId) {
        this.parkingId = parkingId;
        isEmpty = true;
    }

    @Override
    public boolean addVehicle(Vehicle vehicle) {
        if(isEmpty){
            this.vehicle = vehicle;
            isEmpty = false;
            return true;
        }
        return false;

    }

    @Override
    public void removeVehicle(Vehicle vehicle) {
        vehicle = null;
        isEmpty = true;
    }

    public int getParkingId() {
        return parkingId;
    }

    public void setParkingId(int parkingId) {
        this.parkingId = parkingId;
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty(boolean empty) {
        isEmpty = empty;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public int getCostPerHr() {
        return costPerHr;
    }
}
