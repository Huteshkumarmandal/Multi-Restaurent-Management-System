package com.fintouch.Restaurant.Management.System.Service;

import com.fintouch.Restaurant.Management.System.model.Category;
import com.fintouch.Restaurant.Management.System.model.Food;
import com.fintouch.Restaurant.Management.System.model.Restaurant;
import com.fintouch.Restaurant.Management.System.request.CreateFoodRequest;

import java.util.List;

public interface FoodService {

    public Food createFood(CreateFoodRequest req, Category category, Restaurant restaurant);

    void deleteFood (Long foodId) throws Exception;

    public List<Food> getRestaurantFood(Long restaurandId,
                                        boolean isVegitarain,
                                        boolean isNonveg,
                                        boolean isSeasonal,
                                        String Category);

    public  List<Food> searchFood(String keyword);

    public  Food findById(Long foodId) throws  Exception;

    public Food updateAvailibilityStatus(Long foodId) throws Exception;

}
