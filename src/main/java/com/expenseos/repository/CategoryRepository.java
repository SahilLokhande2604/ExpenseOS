package com.expenseos.repository;

import com.expenseos.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, String> {

    Optional<Category> findByCategoryId(String categoryId);

    List<Category> findByCreatedBy_UserId(String userId);


    boolean existsByCategoryNameIgnoreCaseAndCreatedBy_UserId(
            String categoryName,
            String userId
    );

    boolean existsByCategoryNameIgnoreCaseAndCreatedBy_UserIdAndCategoryIdNot(
            String categoryName,
            String userId,
            String categoryId
    );

    List<Category> findByIsDefaultTrueOrCreatedBy_UserIdOrderByCategoryNameAsc(
            String userId
    );

    List<Category> findByIsDefaultTrueOrderByCategoryNameAsc();

}