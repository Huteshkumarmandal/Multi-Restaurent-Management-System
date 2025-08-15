package com.fintouch.Restaurant.Management.System.respository;

import com.fintouch.Restaurant.Management.System.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    public List<Category>findByRestaurantId(Long id);

}
