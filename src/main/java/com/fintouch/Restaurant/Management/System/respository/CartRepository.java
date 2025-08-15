package com.fintouch.Restaurant.Management.System.respository;

import com.fintouch.Restaurant.Management.System.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart,Long>{

    public Cart findByCustomerId(Long userId);
}
