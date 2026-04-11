package com.auraindia.app.ui.destination;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.auraindia.app.R;
import com.auraindia.app.data.CatalogRepository;
import com.auraindia.app.data.catalog.DestinationModel;
import com.auraindia.app.ui.product.ProductListActivity;
import com.auraindia.app.ui.util.ImageLoader;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

public class DestinationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_DESTINATION_ID = "destination_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destination_detail);

        String id = getIntent().getStringExtra(EXTRA_DESTINATION_ID);
        DestinationModel dest = id != null ? CatalogRepository.getDestinationById(id) : null;
        if (dest == null) {
            finish();
            return;
        }

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        toolbar.setTitle(dest.name);

        ImageLoader.load(findViewById(R.id.hero), dest.imageUrl, dest.localDrawableRes);
        ((android.widget.TextView) findViewById(R.id.title)).setText(dest.name);
        ((android.widget.TextView) findViewById(R.id.summary)).setText(dest.summary);
        ((android.widget.TextView) findViewById(R.id.festivals)).setText(dest.festivals);

        MaterialButton explore = findViewById(R.id.btnExplore);
        explore.setOnClickListener(v -> {
            Intent i = new Intent(this, ProductListActivity.class);
            i.putExtra(ProductListActivity.EXTRA_DESTINATION_ID, dest.id);
            i.putExtra(ProductListActivity.EXTRA_DESTINATION_NAME, dest.name);
            startActivity(i);
        });
    }
}
