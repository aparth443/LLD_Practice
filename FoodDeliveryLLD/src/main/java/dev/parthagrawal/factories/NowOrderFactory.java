package dev.parthagrawal.factories;

import dev.parthagrawal.Model.*;
import dev.parthagrawal.Utils.TimeUtils;
import dev.parthagrawal.strategies.PaymentStrategy;

import java.sql.Time;
import java.util.List;

public class NowOrderFactory implements OrderFactory{
    @Override
    public Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems, PaymentStrategy paymentStrategy, double totalCost, String orderType) {
        Order order = null;
        if(orderType.equals("Delivery")){
            DeliveryOrder deliveryOrder = new DeliveryOrder();
            deliveryOrder.setUserAddress(user.getAddress());
            order = deliveryOrder;
        }else{
            PickupOrder pickupOrder = new PickupOrder();
            pickupOrder.setRestaurantAddress(restaurant.getLocation());
            order = pickupOrder;
        }
        order.setItems(menuItems);
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setTotal(totalCost);
        order.setScheduled(TimeUtils.getCurrentTime());
        order.setPaymentStrategy(paymentStrategy);
        return order;
    }
}
