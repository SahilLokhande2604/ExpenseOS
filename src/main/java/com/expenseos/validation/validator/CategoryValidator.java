package com.expenseos.validation.validator;

import com.expenseos.entity.Category;

public interface CategoryValidator {

    void validateCreate(String categoryName,
                        String currentUserId);

    void validateUpdate(Category category,
                        String newCategoryName,
                        String currentUserId);

    void validateDelete(Category category,
                        String currentUserId);

}
