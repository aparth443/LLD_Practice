package dev.parthagrawal.Model;

public class PickupOrder extends Order{
    private String restaurantAddress;

    public PickupOrder(){
        restaurantAddress = "";
    }
    @Override
    public String getType() {
        return "Pickup";
    }
    public void setRestaurantAddress(String address){
        restaurantAddress = address;
    }

    public String getRestaurantAddress(){
        return restaurantAddress;
    }
}
