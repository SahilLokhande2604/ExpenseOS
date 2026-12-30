package com.expenseos.mapper;

import com.expenseos.dto.request.category.CreateCategoryRequest;
import com.expenseos.dto.request.category.UpdateCategoryRequest;
import com.expenseos.dto.response.category.CategoryResponse;
import com.expenseos.entity.Category;

public interface CategoryMapper {

    Category toCategory(CreateCategoryRequest request);

    void updateCategory(Category category,
                        UpdateCategoryRequest request);

    CategoryResponse toCategoryResponse(Category category);

}