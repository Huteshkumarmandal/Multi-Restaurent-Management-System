package com.fintouch.Restaurant.Management.System.request;


import com.fintouch.Restaurant.Management.System.model.Category;
import com.fintouch.Restaurant.Management.System.model.IngredientsItem;
import lombok.Data;

import java.security.PrivateKey;
import java.util.List;

@Data
public class CreateFoodRequest {

    private  String name;
    private String description;
    private String price;

    private Category category;
    private List<String> images;

    private Long restaurantId;
    private boolean vegetarin;
    private boolean seasional;
    private List<IngredientsItem> ingredients;

}
