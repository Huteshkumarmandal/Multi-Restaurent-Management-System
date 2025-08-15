package com.fintouch.Restaurant.Management.System.Service;

import com.fintouch.Restaurant.Management.System.model.IngredientCategory;
import com.fintouch.Restaurant.Management.System.model.IngredientsItem;
import org.apache.catalina.LifecycleState;

import java.util.List;

public interface IngredientsService {


    public IngredientCategory createIngredientCategory(String name, Long restaurantId) throws  Exception;

    public  IngredientCategory findIngredientCategoryById(Long id) throws  Exception;

    public List<IngredientCategory> findIngredientCategoryByRestaurantId(Long id) throws  Exception;

    public IngredientsItem createIngredientItem(Long restaurantId, String ingredientName, Long categoryId) throws Exception;

    public List<IngredientsItem> findRestaurantsIngredients (Long restaurantId);

    public IngredientsItem updateStock(Long id ) throws Exception;
}
