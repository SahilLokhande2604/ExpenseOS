package com.expenseos.validation.validator.impl;

import com.expenseos.entity.Category;
import com.expenseos.exception.category.CategoryAlreadyExistsException;
import com.expenseos.exception.category.DefaultCategoryModificationException;
import com.expenseos.exception.category.UnauthorizedCategoryAccessException;
import com.expenseos.repository.CategoryRepository;
import com.expenseos.validation.validator.CategoryValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoryValidatorImpl implements CategoryValidator {

    private final CategoryRepository categoryRepository;

    @Override
    public void validateCreate(String categoryName,
                               String currentUserId) {

        final String normalizedCategoryName = normalizeCategoryName(categoryName);

        validateDuplicate(normalizedCategoryName, currentUserId, null);

    }

    @Override
    public void validateUpdate(Category category,
                               String categoryName,
                               String currentUserId) {

        final String normalizedCategoryName = normalizeCategoryName(categoryName);

        validateOwner(category, currentUserId);

        validateNotDefault(category);

        validateDuplicate(
                normalizedCategoryName,
                currentUserId,
                category.getCategoryId()
        );

    }

    @Override
    public void validateDelete(Category category,
                               String currentUserId) {

        validateOwner(category, currentUserId);

        validateNotDefault(category);

    }

    private void validateOwner(Category category,
                               String currentUserId) {

        final String ownerId = category.getCreatedBy().getUserId();

        if (!ownerId.equals(currentUserId)) {

            throw new UnauthorizedCategoryAccessException(
                    "You are not authorized to perform this operation on this category."
            );

        }

    }

    private void validateNotDefault(Category category) {

        if (Boolean.TRUE.equals(category.getIsDefault())) {

            throw new DefaultCategoryModificationException(
                    "Default categories cannot be modified or deleted."
            );

        }

    }

    private void validateDuplicate(String categoryName,
                                   String currentUserId,
                                   String excludeCategoryId) {

        final boolean exists;

        if (excludeCategoryId == null) {

            exists = categoryRepository
                    .existsByCategoryNameIgnoreCaseAndCreatedBy_UserId(
                            categoryName,
                            currentUserId
                    );

        } else {

            exists = categoryRepository
                    .existsByCategoryNameIgnoreCaseAndCreatedBy_UserIdAndCategoryIdNot(
                            categoryName,
                            currentUserId,
                            excludeCategoryId
                    );

        }

        if (exists) {

            throw new CategoryAlreadyExistsException(
                    "Category '" + categoryName + "' already exists."
            );

        }

    }

    private String normalizeCategoryName(String categoryName) {

        return categoryName.trim();

    }

}