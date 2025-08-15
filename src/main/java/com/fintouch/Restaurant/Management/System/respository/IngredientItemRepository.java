package com.fintouch.Restaurant.Management.System.respository;

import com.fintouch.Restaurant.Management.System.model.IngredientsItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IngredientItemRepository extends JpaRepository<IngredientsItem,Long> {

    @Query("SELECT i FROM IngredientsItem i WHERE i.restaurant.id = :restaurantId")

    List<IngredientsItem> findRestaurantId(@Param("restaurantId") Long restaurantId);
}
