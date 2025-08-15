package com.fintouch.Restaurant.Management.System.Service;

import com.fintouch.Restaurant.Management.System.model.Order;
import com.fintouch.Restaurant.Management.System.model.User;
import com.fintouch.Restaurant.Management.System.request.OrderRequest;

import java.util.List;

public interface OrderService {

    public com.fintouch.Restaurant.Management.System.model.Order createOrder(OrderRequest order, User user) throws  Exception;

    public com.fintouch.Restaurant.Management.System.model.Order updateOrder(Long orderId, String orderStatus) throws  Exception;

    public void cancelOrder(Long orderId) throws Exception;

    public List<com.fintouch.Restaurant.Management.System.model.Order> getUsersOrder(Long userId) throws Exception;

    public List<com.fintouch.Restaurant.Management.System.model.Order> getRestaurantOrder(Long restaurantId, String orderStatus) throws  Exception;

    public Order findOrderById(Long orderId) throws  Exception;
}
