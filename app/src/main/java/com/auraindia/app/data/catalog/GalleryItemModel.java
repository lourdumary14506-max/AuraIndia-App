package com.auraindia.app.data.catalog;

public class GalleryItemModel {
    public final String title;
    public final String subtitle;
    public final String imageUrl;
    public final int fallbackDrawableRes;

    public GalleryItemModel(String title, String subtitle, String imageUrl, int fallbackDrawableRes) {
        this.title = title;
        this.subtitle = subtitle;
        this.imageUrl = imageUrl;
        this.fallbackDrawableRes = fallbackDrawableRes;
    }
}
