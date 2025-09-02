package com.example.zeptoo;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.zeptoo.ModelClass.CartItemModel;

public class ProductActivity extends AppCompatActivity {

    ImageView productImg,imageprodbck;
    TextView productName, productQuantity, productPrice, productMrp;

    LinearLayout addCartLayout, cartActionsLayout;
    Button addCart, viewCart;
    TextView btnProMinus, btnProPlus, proQuantity;

    int imageResId;
    String name, packText;
    double price, mrp;
    int currentQty = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        imageprodbck = findViewById(R.id.imageprback);
        productImg = findViewById(R.id.productimg);
        productName = findViewById(R.id.productname);
        productQuantity = findViewById(R.id.productquantity);
        productPrice = findViewById(R.id.productprice);
        productMrp = findViewById(R.id.productMrp);

        addCartLayout = findViewById(R.id.addCartLayout);
        cartActionsLayout = findViewById(R.id.cartActionsLayout);
        addCart = findViewById(R.id.addCart);
        viewCart = findViewById(R.id.viewCart);
        btnProMinus = findViewById(R.id.btnProMinus);
        btnProPlus = findViewById(R.id.btnProPlus);
        proQuantity = findViewById(R.id.proQuantity);

        addCartLayout.setVisibility(View.VISIBLE);
        cartActionsLayout.setVisibility(View.GONE);

       imageprodbck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              Intent i = new Intent(ProductActivity.this,MainActivity.class);
              i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK);
              startActivity(i);
            }
        });

        Intent intent = getIntent();
        if (intent != null) {
            imageResId = intent.getIntExtra("imageResId", 0);
            name = intent.getStringExtra("name");
            packText = intent.getStringExtra("quantity");
            price = intent.getIntExtra("price", 0);
            mrp = intent.getIntExtra("mrp", 0);

            productImg.setImageResource(imageResId);
            productName.setText(name);
            productQuantity.setText(packText);
            productPrice.setText("₹" + price);

            String mrpText = "₹" + (int) mrp;
            String fullText = mrpText + "  MRP (incl. of all taxes)";
            SpannableString spannable = new SpannableString(fullText);
            spannable.setSpan(new StrikethroughSpan(), 0, mrpText.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            productMrp.setText(spannable);
        }

        currentQty = CartStore.getItemCount(name, packText);
        if (currentQty > 0) {
            addCartLayout.setVisibility(View.GONE);
            cartActionsLayout.setVisibility(View.VISIBLE);
            proQuantity.setText(String.valueOf(currentQty));
        } else {
            addCartLayout.setVisibility(View.VISIBLE);
            cartActionsLayout.setVisibility(View.GONE);
        }

        addCart.setOnClickListener(v -> {
            currentQty = 1;
            proQuantity.setText(String.valueOf(currentQty));
            addCartLayout.setVisibility(View.GONE);
            cartActionsLayout.setVisibility(View.VISIBLE);

            CartItemModel item = new CartItemModel(name, packText, imageResId, price, mrp, currentQty);
            CartStore.addOrUpdate(item, currentQty);
        });

        btnProPlus.setOnClickListener(v -> {
            if (currentQty == 0) return;
            currentQty++;
            proQuantity.setText(String.valueOf(currentQty));
            CartItemModel item = new CartItemModel(name, packText, imageResId, price, mrp, currentQty);
            CartStore.addOrUpdate(item, currentQty);
        });

        btnProMinus.setOnClickListener(v -> {
            if (currentQty <= 0) return;
            currentQty--;
            if (currentQty == 0) {
                CartStore.addOrUpdate(new CartItemModel(name, packText, imageResId, price, mrp, 0), 0);
                addCartLayout.setVisibility(View.VISIBLE);
                cartActionsLayout.setVisibility(View.GONE);
            } else {
                CartItemModel item = new CartItemModel(name, packText, imageResId, price, mrp, currentQty);
                CartStore.addOrUpdate(item, currentQty);
                proQuantity.setText(String.valueOf(currentQty));
            }
        });

        viewCart.setOnClickListener(v -> startActivity(new Intent(ProductActivity.this, CartActivity.class)));
    }

}