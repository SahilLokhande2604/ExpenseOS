package com.expenseos.service;

import com.expenseos.dto.request.category.CreateCategoryRequest;
import com.expenseos.dto.request.category.UpdateCategoryRequest;
import com.expenseos.dto.response.category.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(CreateCategoryRequest request);

    List<CategoryResponse> getCategories();

    CategoryResponse updateCategory(String categoryId,
                                    UpdateCategoryRequest request);

    void deleteCategory(String categoryId);

}