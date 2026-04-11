package com.auraindia.app.data.catalog;

import java.util.List;

public class TourismSectionModel {
    public final String typeKey;
    public final int titleRes;
    public final int iconRes;
    public final int accentColorRes;
    public final List<DestinationModel> destinations;

    public TourismSectionModel(String typeKey, int titleRes, int iconRes, int accentColorRes,
                              List<DestinationModel> destinations) {
        this.typeKey = typeKey;
        this.titleRes = titleRes;
        this.iconRes = iconRes;
        this.accentColorRes = accentColorRes;
        this.destinations = destinations;
    }
}
