package com.auraindia.app.ui.util;

import android.text.TextUtils;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.LazyHeaders;

public final class ImageLoader {

    private ImageLoader() {
    }

    public static void load(ImageView target, String url, int placeholderRes) {
        if (TextUtils.isEmpty(url)) {
            Glide.with(target).load(placeholderRes).into(target);
            return;
        }
        LazyHeaders headers = new LazyHeaders.Builder()
                .addHeader("User-Agent", "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 AuraIndia/1.0")
                .build();
        GlideUrl glideUrl = new GlideUrl(url, headers);
        Glide.with(target)
                .load(glideUrl)
                .placeholder(placeholderRes)
                .error(placeholderRes)
                .centerCrop()
                .into(target);
    }
}
