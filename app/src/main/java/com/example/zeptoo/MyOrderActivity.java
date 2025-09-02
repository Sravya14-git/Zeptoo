package com.example.zeptoo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zeptoo.Adapter.TrackingAdapter;
import com.example.zeptoo.ModelClass.OrderModel;
import com.example.zeptoo.ModelClass.Trackingmodel;

import java.util.ArrayList;
import java.util.List;


public class MyOrderActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TrackingAdapter adapter;
    List<Trackingmodel> trackingList;
    ArrayList<OrderModel> cartOrders;
    double totalPrice;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_order);

        recyclerView = findViewById(R.id.ordersRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        cartOrders = getIntent().getParcelableArrayListExtra("orderList");
        totalPrice = getIntent().getDoubleExtra("totalPrice", 0.0);

        int totalItemsCount = 0;
        for (OrderModel order : cartOrders) {
            try {
                totalItemsCount += Integer.parseInt(order.getQuantity());
            } catch (NumberFormatException e) {
                totalItemsCount += 1;
            }
        }

        String totalItemsText = totalItemsCount + (totalItemsCount == 1 ? " item" : " items");


        String arrivingTime = "5 mins";
        String statusMessage = "Your order is getting packed";
        String delayMessage = "Expecting delay due to high demand";
        String deliveryName = "Rahul Sharma";
        String deliveryRole = "Delivery Partner";
        String deliveryLocation = "Delivering to Vanasthalipuram";
        String toPayText = "To Pay: ₹" + totalPrice + " | Ask for QR code to pay via UPI";

        trackingList = new ArrayList<>();
        trackingList.add(new Trackingmodel(
                arrivingTime,
                statusMessage,
                delayMessage,
                deliveryName,
                deliveryRole,
                totalItemsText,
                deliveryLocation,
                toPayText
        ));

        adapter = new TrackingAdapter(this, trackingList);
        recyclerView.setAdapter(adapter);
    }
}