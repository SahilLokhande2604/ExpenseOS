package com.expenseos.dto.response.category;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CategoryResponse {

    private String categoryId;

    private String categoryName;

    private String icon;

    private String color;

    private Boolean isDefault;

}