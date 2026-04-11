package com.auraindia.app.data.catalog;

public class ProductModel {
    public final String id;
    public final String destinationId;
    public final String title;
    public final String category;
    public final String details;
    public final double price;
    public final String imageUrl;
    public final int localDrawableRes;

    public ProductModel(String id, String destinationId, String title, String category, String details,
                       double price, String imageUrl, int localDrawableRes) {
        this.id = id;
        this.destinationId = destinationId;
        this.title = title;
        this.category = category;
        this.details = details;
        this.price = price;
        this.imageUrl = imageUrl;
        this.localDrawableRes = localDrawableRes;
    }
}
