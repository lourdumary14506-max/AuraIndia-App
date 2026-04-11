package com.auraindia.app.ui.product;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.CatalogRepository;
import com.auraindia.app.data.catalog.ProductModel;
import com.auraindia.app.data.repo.CartRepository;
import com.auraindia.app.ui.adapter.ProductCatalogAdapter;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.List;

public class ProductListActivity extends AppCompatActivity {

    public static final String EXTRA_DESTINATION_ID = "destination_id";
    public static final String EXTRA_DESTINATION_NAME = "destination_name";

    private String destinationId;
    private String destinationName;
    private CartRepository cartRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        destinationId = getIntent().getStringExtra(EXTRA_DESTINATION_ID);
        destinationName = getIntent().getStringExtra(EXTRA_DESTINATION_NAME);
        if (destinationId == null) {
            finish();
            return;
        }
        if (destinationName == null || destinationName.isEmpty()) {
            if (CatalogRepository.getDestinationById(destinationId) != null) {
                destinationName = CatalogRepository.getDestinationById(destinationId).name;
            } else {
                destinationName = "India";
            }
        }

        cartRepository = CartRepository.getInstance(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        toolbar.setSubtitle(destinationName);

        List<ProductModel> products = CatalogRepository.productsForDestination(destinationId);
        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new ProductCatalogAdapter(products, new ProductCatalogAdapter.Actions() {
            @Override
            public void onAddToCart(ProductModel p) {
                cartRepository.addToCart(p, destinationId, destinationName);
                Toast.makeText(ProductListActivity.this, R.string.added_cart_toast, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onSave(ProductModel p) {
                cartRepository.saveForLater(p, destinationId, destinationName);
                Toast.makeText(ProductListActivity.this, R.string.saved_toast, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDetails(ProductModel p) {
                Intent i = new Intent(ProductListActivity.this, ProductDetailActivity.class);
                i.putExtra(ProductDetailActivity.EXTRA_PRODUCT_ID, p.id);
                i.putExtra(ProductDetailActivity.EXTRA_DESTINATION_ID, destinationId);
                i.putExtra(ProductDetailActivity.EXTRA_DESTINATION_NAME, destinationName);
                startActivity(i);
            }
        }));
    }
}
