package com.example.zeptoo;

//import static android.os.Build.VERSION_CODES.R;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zeptoo.Adapter.OrderAdapter;
import com.example.zeptoo.ModelClass.OrderModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.messaging.FirebaseMessaging;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvOrders;
    private OrderAdapter orderAdapter;
    private List<OrderModel> orders;
    private LinearLayout cartLayout;
    private TextView tvCartItems, tvViewCart;
    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvOrders    = findViewById(R.id.rvOrders);
        cartLayout  = findViewById(R.id.cartLayout);
        tvCartItems = findViewById(R.id.tvCartItem);
        tvViewCart  = findViewById(R.id.tvViewCart);

        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        Log.w("FCM_TOKEN", "Fetching FCM registration token failed", task.getException());
                        return;
                    }
                    String token = task.getResult();
                    Log.d("FCM_TOKEN", "Current token: " + token);
                });


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }

        rvOrders.setLayoutManager(new GridLayoutManager(this, 3));

        orders = new ArrayList<>();
        orders.add(new OrderModel("Freedom Refined Sunflower Oil", 150, 186, "1 pack (1L)", R.drawable.sunflower));
        orders.add(new OrderModel("Heritage Fresh Milk (Pouch)", 32, 42, "1 pack (500ml)", R.drawable.milk));
        orders.add(new OrderModel("Potato", 32, 54, "1 pack (900gm - 1000gm)", R.drawable.potato));
        orders.add(new OrderModel("Amul Butter", 62, 75, "1 pack (100g)", R.drawable.amulbutter));
        orders.add(new OrderModel("White Label Sugar", 54, 65, "1 pack (1kg)", R.drawable.download));
        orders.add(new OrderModel("Sneha White Eggs", 46, 75, "1 pack (6 pcs)", R.drawable.eggs));

        orderAdapter = new OrderAdapter(orders, totalItems -> {
            if (totalItems > 0) {
                cartLayout.setVisibility(View.VISIBLE);
                tvCartItems.setText(totalItems + (totalItems == 1 ? " item" : " items"));
            } else {
                cartLayout.setVisibility(View.GONE);
            }
        });
        rvOrders.setAdapter(orderAdapter);

        View.OnClickListener openCart = v -> startActivity(new Intent(MainActivity.this, CartActivity.class));
        cartLayout.setOnClickListener(openCart);
        if (tvViewCart != null) tvViewCart.setOnClickListener(openCart);

        bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setSelectedItemId(R.id.nav_home);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_categories) {
                startActivity(new Intent(MainActivity.this, CatergoriesActivity.class));
                return true;
            } else if (id == R.id.nav_settings) {
                startActivity(new Intent(MainActivity.this, SettingActivity.class));
                return true;
            } else if (id == R.id.nav_cart) {
                startActivity(new Intent(MainActivity.this, CartActivity.class));
                return true;
            }
            return false;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        bottomNavigation.setSelectedItemId(R.id.nav_home);

        int total = CartStore.getItemsCount();
        if (total > 0) {
            cartLayout.setVisibility(View.VISIBLE);
            tvCartItems.setText(total + (total == 1 ? " item" : " items"));
        } else {
            cartLayout.setVisibility(View.GONE);
        }

        for (OrderModel order : orders) {
            int count = CartStore.getItemCount(order.getProductName(), order.getQuantity());
            order.setCount(count);
        }

        orderAdapter.notifyDataSetChanged();
    }


}