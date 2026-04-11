package com.auraindia.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.db.entity.CartLineEntity;
import com.auraindia.app.data.repo.CartRepository;
import com.auraindia.app.ui.util.ImageLoader;

import java.util.ArrayList;
import java.util.List;

public class CartLineAdapter extends RecyclerView.Adapter<CartLineAdapter.Holder> {

    private final CartRepository cartRepository;
    private final List<CartLineEntity> lines = new ArrayList<>();

    public CartLineAdapter(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public void submit(List<CartLineEntity> data) {
        lines.clear();
        if (data != null) {
            lines.addAll(data);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart_line, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        CartLineEntity line = lines.get(position);
        holder.title.setText(line.title);
        holder.destination.setText(holder.itemView.getContext().getString(R.string.destination_chip, line.destinationName));
        holder.priceLine.setText(holder.itemView.getContext().getString(R.string.cart_line_price,
                line.quantity, (int) line.price, (int) (line.quantity * line.price)));
        holder.qty.setText(String.valueOf(line.quantity));
        ImageLoader.load(holder.image, line.imageUrl, line.fallbackDrawableRes);

        holder.btnMinus.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            CartLineEntity l = lines.get(pos);
            cartRepository.updateCartQuantity(l.id, l.quantity - 1);
        });
        holder.btnPlus.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            CartLineEntity l = lines.get(pos);
            cartRepository.updateCartQuantity(l.id, l.quantity + 1);
        });
    }

    @Override
    public int getItemCount() {
        return lines.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;
        TextView destination;
        TextView priceLine;
        TextView qty;
        ImageButton btnMinus;
        ImageButton btnPlus;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);
            destination = itemView.findViewById(R.id.destination);
            priceLine = itemView.findViewById(R.id.priceLine);
            qty = itemView.findViewById(R.id.qty);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnPlus = itemView.findViewById(R.id.btnPlus);
        }
    }
}
