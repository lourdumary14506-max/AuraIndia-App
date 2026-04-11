package com.auraindia.app.ui.product;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.auraindia.app.R;
import com.auraindia.app.data.CatalogRepository;
import com.auraindia.app.data.catalog.ProductModel;
import com.auraindia.app.data.repo.CartRepository;
import com.auraindia.app.ui.util.ImageLoader;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

public class ProductDetailActivity extends AppCompatActivity {

    public static final String EXTRA_PRODUCT_ID = "product_id";
    public static final String EXTRA_DESTINATION_ID = "destination_id";
    public static final String EXTRA_DESTINATION_NAME = "destination_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        String productId = getIntent().getStringExtra(EXTRA_PRODUCT_ID);
        String destinationId = getIntent().getStringExtra(EXTRA_DESTINATION_ID);
        String destinationName = getIntent().getStringExtra(EXTRA_DESTINATION_NAME);

        ProductModel p = productId != null ? CatalogRepository.getProductById(productId) : null;
        if (p == null || destinationId == null) {
            finish();
            return;
        }
        final String destName = destinationName != null ? destinationName : "";

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(p.title);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        ImageLoader.load(findViewById(R.id.image), p.imageUrl, p.localDrawableRes);
        ((TextView) findViewById(R.id.title)).setText(p.title);
        ((TextView) findViewById(R.id.destination)).setText(getString(R.string.destination_chip, destName));
        ((TextView) findViewById(R.id.price)).setText(getString(R.string.rs_format, (int) p.price));
        ((TextView) findViewById(R.id.details)).setText(p.details);

        CartRepository repo = CartRepository.getInstance(this);

        findViewById(R.id.btnCart).setOnClickListener(v -> {
            repo.addToCart(p, destinationId, destName);
            Toast.makeText(this, R.string.added_cart_toast, Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            repo.saveForLater(p, destinationId, destName);
            Toast.makeText(this, R.string.saved_toast, Toast.LENGTH_SHORT).show();
        });
    }
}
