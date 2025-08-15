package com.fintouch.Restaurant.Management.System.respository;

import com.fintouch.Restaurant.Management.System.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {

}
