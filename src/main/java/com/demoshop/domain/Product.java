package com.demoshop.domain;

import com.demoshop.domain.enums.ProductCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
@AllArgsConstructor
public class Product {

    private final String name;
    private final String sku;
    private final BigDecimal price;
    private final ProductCategory category;
    private final String detailsUrl;
}
