package com.expenseos.mapper.impl;

import com.expenseos.dto.request.category.CreateCategoryRequest;
import com.expenseos.dto.request.category.UpdateCategoryRequest;
import com.expenseos.dto.response.category.CategoryResponse;
import com.expenseos.entity.Category;
import com.expenseos.mapper.CategoryMapper;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toCategory(CreateCategoryRequest request) {

        return Category.builder()
                .categoryName(request.getCategoryName().trim())
                .icon(normalize(request.getIcon()))
                .color(normalize(request.getColor()))
                .build();
    }

    @Override
    public void updateCategory(Category category,
                               UpdateCategoryRequest request) {

        category.setCategoryName(request.getCategoryName().trim());
        category.setIcon(normalize(request.getIcon()));
        category.setColor(normalize(request.getColor()));
    }

    @Override
    public CategoryResponse toCategoryResponse(Category category) {

        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .categoryName(category.getCategoryName())
                .icon(category.getIcon())
                .color(category.getColor())
                .isDefault(category.getIsDefault())
                .build();
    }

    private String normalize(String value) {
        return value == null || value.isBlank()
                ? null
                : value.trim();
    }

}