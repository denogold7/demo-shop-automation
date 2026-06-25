package com.demoshop.domain.enums;

public enum ProductCategory {
    BOOKS("books"),
    COMPUTERS("computers"),
    ELECTRONICS("electronics"),
    APPREL_AND_SHOES("apparel-shoes"),
    DIGITAL_DOWNLOADS("digital-downloads"),
    JEWELRY("jewelry"),
    GIFT_CARDS("gift-cards");

    private final String slug;

    ProductCategory(String slug) {
        this.slug = slug;
    }

    public String getSlug() {
        return slug;
    }
}
