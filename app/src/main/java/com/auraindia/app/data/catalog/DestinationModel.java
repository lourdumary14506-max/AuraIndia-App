package com.auraindia.app.data.catalog;

public class DestinationModel {
    public final String id;
    public final String name;
    public final String tourismTypeKey;
    public final String summary;
    public final String festivals;
    public final String imageUrl;
    public final int localDrawableRes;

    public DestinationModel(String id, String name, String tourismTypeKey, String summary, String festivals,
                           String imageUrl, int localDrawableRes) {
        this.id = id;
        this.name = name;
        this.tourismTypeKey = tourismTypeKey;
        this.summary = summary;
        this.festivals = festivals;
        this.imageUrl = imageUrl;
        this.localDrawableRes = localDrawableRes;
    }
}
