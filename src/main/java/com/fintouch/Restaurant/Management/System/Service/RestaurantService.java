package com.fintouch.Restaurant.Management.System.Service;

import com.fintouch.Restaurant.Management.System.dto.RestaurantDto;
import com.fintouch.Restaurant.Management.System.model.Restaurant;
import com.fintouch.Restaurant.Management.System.model.User;
import com.fintouch.Restaurant.Management.System.request.CreateRestaurantRequest;

import java.util.List;

public interface RestaurantService {

    public Restaurant createRestaurant(CreateRestaurantRequest req, User user);

    public Restaurant updateRestaurent(Long restaurantId, CreateRestaurantRequest updateRestaurant) throws Exception;


    public void deleteRestaurant(long restaurantId) throws Exception;

    public List<Restaurant> getAllRestaurant();

    public List<Restaurant> searchRestaurant(String keyword);

    public Restaurant findRestaurantById(Long id) throws Exception;

    public Restaurant getRestaurantByUserId(Long userId) throws Exception;

    public RestaurantDto addToFavorites(Long restaurantId, User user) throws  Exception;

    public Restaurant updateRestaurantStatus(Long id) throws Exception;

}
