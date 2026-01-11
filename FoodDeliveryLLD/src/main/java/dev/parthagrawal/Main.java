package dev.parthagrawal;

import dev.parthagrawal.Model.Order;
import dev.parthagrawal.Model.Restaurant;
import dev.parthagrawal.Model.User;
import dev.parthagrawal.strategies.UpiPaymentStrategy;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        //happy flow
        ZomatoApp zomato = new ZomatoApp();

        User user = new User(1001, "Parth", "Delhi");
        System.out.println("User with name " + user.getName() + " is active.");
        List<Restaurant> restaurants = zomato.searchRestaurants(user.getAddress());
        if(restaurants.isEmpty()){
            System.out.println("No restaurants found!");
            return;
        }
        System.out.println("Found Restaurants: ");
        for(Restaurant r: restaurants){
            System.out.println(" - " + r.getName());
        }

        zomato.selectRestaurant(user, restaurants.get(0));
        System.out.println("Selected restaurant: " + restaurants.get(0).getName());

        zomato.addToCart(user, "P1");
        zomato.addToCart(user, "P2");

        zomato.printUserCart(user);

        Order order = zomato.checkoutNow(user, "Delivery", new UpiPaymentStrategy("9999911111"));
        zomato.payForOrder(user, order);

    }
}