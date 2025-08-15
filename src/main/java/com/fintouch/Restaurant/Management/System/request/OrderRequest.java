package com.fintouch.Restaurant.Management.System.request;

import com.fintouch.Restaurant.Management.System.model.Address;
import lombok.Data;

@Data
public class OrderRequest {
    private Long restaurantId;
    private Address deliveryAddress;

}
