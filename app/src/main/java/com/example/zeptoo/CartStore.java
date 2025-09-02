package com.example.zeptoo;

import com.example.zeptoo.ModelClass.CartItemModel;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CartStore {
    private static final Map<String, CartItemModel> CART = new LinkedHashMap<>();

    private static String makeId(String name, String pack) {
        return name + "|" + pack;
    }

    public static synchronized void addOrUpdate(String name, String pack, int imageResId, double price, double mrp, int qty) {
        String id = makeId(name, pack);
        if (qty <= 0) {
            CART.remove(id);
            return;
        }
        CartItemModel existing = CART.get(id);
        if (existing == null) {
            CART.put(id, new CartItemModel(name, pack, imageResId, price, mrp, qty));
        } else {
            existing.setQuantity(qty);
        }
    }

    public static synchronized void remove(String name, String pack) {
        CART.remove(makeId(name, pack));
    }

    public static synchronized List<CartItemModel> getItems() {
        return new ArrayList<>(CART.values());
    }

    public static synchronized boolean isEmpty() {
        return CART.isEmpty();
    }

    public static synchronized int getItemsCount() {
        int c = 0;
        for (CartItemModel i : CART.values()) c += i.getQuantity();
        return c;
    }

    public static synchronized double getTotal() {
        double t = 0;
        for (CartItemModel i : CART.values()) t += i.getPrice() * i.getQuantity();
        return t;
    }

    public static synchronized void clear() {
        CART.clear();
    }

    public static void addOrUpdate(CartItemModel it, int newQty) {
        addOrUpdate(
                it.getName(),
                it.getPackageSize(),
                it.getImageResId(),
                it.getPrice(),
                it.getMrp(),
                newQty
        );
    }

    // Fix iteration issue here
    public static void remove(String id) {
        CartItemModel toRemove = null;
        for (CartItemModel item : CART.values()) {
            if (item.getId().equals(id)) {
                toRemove = item;
                break;
            }
        }
        if (toRemove != null) {
            CART.remove(toRemove.getId());
        }
    }

    public static int getItemCount(String productName, String pack) {
        for (CartItemModel item : CART.values()) {
            if (item.getName().equals(productName) && item.getPackageSize().equals(pack)) {
                return item.getQuantity();
            }
        }
        return 0;
    }
}
