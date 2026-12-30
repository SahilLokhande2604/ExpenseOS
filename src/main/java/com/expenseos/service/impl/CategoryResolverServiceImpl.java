package com.expenseos.service.impl;

import com.expenseos.entity.Category;
import com.expenseos.exception.category.CategoryNotFoundException;
import com.expenseos.repository.CategoryRepository;
import com.expenseos.service.CategoryResolverService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryResolverServiceImpl
        implements CategoryResolverService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category getCategory(String categoryId) {

        return categoryRepository
                .findByCategoryId(categoryId)
                .orElseThrow(() ->
                        new CategoryNotFoundException(
                                "Category not found with id: " + categoryId
                        ));

    }

}