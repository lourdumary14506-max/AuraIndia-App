package com.auraindia.app.data.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.auraindia.app.data.catalog.ProductModel;
import com.auraindia.app.data.db.AppDatabase;
import com.auraindia.app.data.db.entity.CartLineEntity;
import com.auraindia.app.data.db.entity.SavedItemEntity;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class CartRepository {

    private static volatile CartRepository INSTANCE;
    private final Executor io = Executors.newSingleThreadExecutor();
    private final AppDatabase db;

    private CartRepository(Context context) {
        db = AppDatabase.getInstance(context);
    }

    public static CartRepository getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (CartRepository.class) {
                if (INSTANCE == null) {
                    INSTANCE = new CartRepository(context.getApplicationContext());
                }
            }
        }
        return INSTANCE;
    }

    public LiveData<List<CartLineEntity>> observeCart() {
        return db.cartDao().observeAll();
    }

    public LiveData<List<SavedItemEntity>> observeSaved() {
        return db.savedDao().observeAll();
    }

    public void addToCart(ProductModel product, String destinationId, String destinationName) {
        io.execute(() -> {
            CartLineEntity existing = db.cartDao().findLine(product.id, destinationId);
            if (existing != null) {
                existing.quantity += 1;
                db.cartDao().update(existing);
                return;
            }
            CartLineEntity line = new CartLineEntity();
            line.productId = product.id;
            line.destinationId = destinationId;
            line.destinationName = destinationName;
            line.title = product.title;
            line.category = product.category;
            line.price = product.price;
            line.quantity = 1;
            line.imageUrl = product.imageUrl != null ? product.imageUrl : "";
            line.fallbackDrawableRes = product.localDrawableRes;
            db.cartDao().insert(line);
        });
    }

    public void saveForLater(ProductModel product, String destinationId, String destinationName) {
        io.execute(() -> {
            SavedItemEntity existing = db.savedDao().find(product.id, destinationId);
            if (existing != null) {
                return;
            }
            SavedItemEntity s = new SavedItemEntity();
            s.productId = product.id;
            s.destinationId = destinationId;
            s.destinationName = destinationName;
            s.title = product.title;
            s.category = product.category;
            s.price = product.price;
            s.imageUrl = product.imageUrl != null ? product.imageUrl : "";
            s.fallbackDrawableRes = product.localDrawableRes;
            s.savedAt = System.currentTimeMillis();
            db.savedDao().insert(s);
        });
    }

    public void updateCartQuantity(long lineId, int quantity) {
        io.execute(() -> {
            CartLineEntity line = db.cartDao().getById(lineId);
            if (line == null) {
                return;
            }
            if (quantity <= 0) {
                db.cartDao().delete(line);
            } else {
                line.quantity = quantity;
                db.cartDao().update(line);
            }
        });
    }

    public void removeCartLine(CartLineEntity line) {
        io.execute(() -> db.cartDao().delete(line));
    }
}
