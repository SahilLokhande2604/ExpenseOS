package com.expenseos.service.impl;

import com.expenseos.dto.request.category.CreateCategoryRequest;
import com.expenseos.dto.request.category.UpdateCategoryRequest;
import com.expenseos.dto.response.category.CategoryResponse;
import com.expenseos.entity.AppUser;
import com.expenseos.entity.Category;
import com.expenseos.exception.category.CategoryNotFoundException;
import com.expenseos.mapper.CategoryMapper;
import com.expenseos.repository.CategoryRepository;
import com.expenseos.security.SecurityUtils;
import com.expenseos.service.CategoryService;
import com.expenseos.service.UserResolverService;
import com.expenseos.validation.validator.CategoryValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final CategoryValidator categoryValidator;
    private final UserResolverService userResolverService;

    @Override
    public CategoryResponse createCategory(CreateCategoryRequest request) {

        AppUser currentUser = getCurrentUser();

        categoryValidator.validateCreate(
                request.getCategoryName(),
                currentUser.getUserId()
        );

        Category category = categoryMapper.toCategory(request);

        category.setCategoryId(UUID.randomUUID().toString());
        category.setCreatedBy(currentUser);
        category.setIsDefault(false);

        Category savedCategory = categoryRepository.save(category);

        return categoryMapper.toCategoryResponse(savedCategory);
    }

//    @Override
//    @Transactional(readOnly = true)
//    public List<CategoryResponse> getCategories() {
//
//        AppUser currentUser = getCurrentUser();
//
//        return categoryRepository
//                .findByIsDefaultTrueOrCreatedBy_UserIdOrderByCategoryNameAsc(
//                        currentUser.getUserId()
//                )
//                .stream()
//                .map(categoryMapper::toCategoryResponse)
//                .toList();
//    }

    @Override
    public List<CategoryResponse> getCategories() {

        return categoryRepository
                .findByIsDefaultTrueOrderByCategoryNameAsc()
                .stream()
                .map(categoryMapper::toCategoryResponse)
                .toList();
    }

    @Override
    public CategoryResponse updateCategory(String categoryId,
                                           UpdateCategoryRequest request) {

        AppUser currentUser = getCurrentUser();

        Category category = getCategory(categoryId);

        categoryValidator.validateUpdate(
                category,
                request.getCategoryName(),
                currentUser.getUserId()
        );

        categoryMapper.updateCategory(category, request);

        Category updatedCategory = categoryRepository.save(category);

        return categoryMapper.toCategoryResponse(updatedCategory);
    }

    @Override
    public void deleteCategory(String categoryId) {

        AppUser currentUser = getCurrentUser();

        Category category = getCategory(categoryId);

        categoryValidator.validateDelete(
                category,
                currentUser.getUserId()
        );

        categoryRepository.delete(category);
    }

    private Category getCategory(String categoryId) {

        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new CategoryNotFoundException(
                                "Category not found with id: " + categoryId
                        )
                );

    }

    private AppUser getCurrentUser() {

        return userResolverService.getRegisteredUser(
                SecurityUtils.getCurrentUserId()
        );

    }

}