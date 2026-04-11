package com.auraindia.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.catalog.ProductModel;
import com.auraindia.app.ui.util.ImageLoader;

import java.util.List;

public class ProductCatalogAdapter extends RecyclerView.Adapter<ProductCatalogAdapter.Holder> {

    public interface Actions {
        void onAddToCart(ProductModel p);

        void onSave(ProductModel p);

        void onDetails(ProductModel p);
    }

    private final List<ProductModel> products;
    private final Actions actions;

    public ProductCatalogAdapter(List<ProductModel> products, Actions actions) {
        this.products = products;
        this.actions = actions;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product_row, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        ProductModel p = products.get(position);
        holder.title.setText(p.title);
        holder.category.setText(p.category);
        holder.price.setText(holder.itemView.getContext().getString(R.string.rs_format, (int) p.price));
        ImageLoader.load(holder.image, p.imageUrl, p.localDrawableRes);
        holder.btnCart.setOnClickListener(v -> actions.onAddToCart(p));
        holder.btnSave.setOnClickListener(v -> actions.onSave(p));
        holder.btnDetails.setOnClickListener(v -> actions.onDetails(p));
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;
        TextView category;
        TextView price;
        View btnCart;
        View btnSave;
        View btnDetails;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);
            category = itemView.findViewById(R.id.category);
            price = itemView.findViewById(R.id.price);
            btnCart = itemView.findViewById(R.id.btnCart);
            btnSave = itemView.findViewById(R.id.btnSave);
            btnDetails = itemView.findViewById(R.id.btnDetails);
        }
    }
}
