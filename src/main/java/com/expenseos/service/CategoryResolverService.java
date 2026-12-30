package com.expenseos.service;

import com.expenseos.entity.Category;

public interface CategoryResolverService {

    Category getCategory(String categoryId);

}