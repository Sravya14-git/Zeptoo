package com.example.zeptoo;


import android.content.Intent;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zeptoo.Adapter.CartAdapter;
import com.example.zeptoo.ModelClass.CartItemModel;
import com.example.zeptoo.ModelClass.OrderModel;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    RecyclerView cartRecyclerView;
    LinearLayout emptyCartLayout, cartItemsLayout, bottomCartBar;
    TextView btnProceedPay;
    Button btnBrowseProducts;
    ImageView button;
    List<CartItemModel> cartList = new ArrayList<>();
    CartAdapter cartAdapter;

    double totalAmount = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        button = findViewById(R.id.imagebackcart);
        cartRecyclerView = findViewById(R.id.cartRecyclerView);
        emptyCartLayout = findViewById(R.id.emptyCartLayout);
        cartItemsLayout = findViewById(R.id.cartItemsLayout);
        bottomCartBar   = findViewById(R.id.bottomCartBar);
        btnProceedPay   = findViewById(R.id.btnProceedPay);
        btnBrowseProducts = findViewById(R.id.btnBrowseProducts);

        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(cartList, this, () -> {
            updateTotal();
            toggleEmptyIfNeeded();
        });
        cartRecyclerView.setAdapter(cartAdapter);

        btnProceedPay.setOnClickListener(v -> {
            ArrayList<OrderModel> orderList = new ArrayList<>();
            for (CartItemModel item : cartList) {
                orderList.add(new OrderModel(
                        item.getName(),
                        (int) item.getPrice(),
                        (int) item.getMrp(),
                        String.valueOf(item.getQuantity()),
                        R.drawable.baseline_image_24
                ));
            }

            Intent intent = new Intent(CartActivity.this, MyOrderActivity.class);
            intent.putParcelableArrayListExtra("orderList", new ArrayList<>(orderList));

            intent.putExtra("totalPrice", totalAmount);
            startActivity(intent);
        });

        btnBrowseProducts.setOnClickListener(v -> {
          Intent i = new Intent(CartActivity.this,MainActivity.class);
          i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK);
          startActivity(i);

        });

        if (button != null) button.setOnClickListener(v -> onBackPressed());

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCartItems();
    }

    private void loadCartItems() {
        cartList.clear();
        cartList.addAll(CartStore.getItems());
        cartAdapter.notifyDataSetChanged();
        toggleEmptyIfNeeded();
        updateTotal();
    }

    private void toggleEmptyIfNeeded() {
        if (cartList.isEmpty()) {
            emptyCartLayout.setVisibility(View.VISIBLE);
            cartItemsLayout.setVisibility(View.GONE);
        } else {
            emptyCartLayout.setVisibility(View.GONE);
            cartItemsLayout.setVisibility(View.VISIBLE);
        }
    }

    private void updateTotal() {
        double total = CartStore.getTotal();
        totalAmount = total;
        btnProceedPay.setText("Click to Pay ₹" + String.format("%.2f", total));
    }
}
