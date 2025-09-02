package com.example.zeptoo.Adapter;

import android.content.Intent;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zeptoo.CartStore;
import com.example.zeptoo.ModelClass.OrderModel;
import com.example.zeptoo.ProductActivity;
import com.example.zeptoo.R;

import java.util.ArrayList;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    public interface OnCartChangeListener {
        void onCartChanged(int totalItems);
    }

    private final List<OrderModel> orderList;
    private final OnCartChangeListener cartListener;

    public OrderAdapter(List<OrderModel> orders, OnCartChangeListener listener) {
        this.orderList = (orders != null) ? orders : new ArrayList<>();
        this.cartListener = listener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        OrderModel order = orderList.get(position);

        holder.tvProductName.setText(order.getProductName());
        holder.tvQuantity.setText(order.getQuantity());
        holder.tvPrice.setText("₹" + order.getPrice());
        holder.tvMrp.setText("₹" + order.getMrp());
        holder.ivProduct.setImageResource(order.getImageResId());
        holder.tvMrp.setPaintFlags(holder.tvMrp.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);


        if (order.getCount() <= 0) {
            holder.txtAdd.setVisibility(View.VISIBLE);
            holder.layoutCounter.setVisibility(View.GONE);
        } else {
            holder.txtAdd.setVisibility(View.GONE);
            holder.layoutCounter.setVisibility(View.VISIBLE);
            holder.tvCount.setText(String.valueOf(order.getCount()));
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ProductActivity.class);
            intent.putExtra("imageResId", order.getImageResId());
            intent.putExtra("name", order.getProductName());
            intent.putExtra("quantity", order.getQuantity());
            intent.putExtra("price", order.getPrice());
            intent.putExtra("mrp", order.getMrp());
            v.getContext().startActivity(intent);
        });

        holder.txtAdd.setOnClickListener(v -> {
            order.setCount(1);
            holder.tvCount.setText("1");

            holder.txtAdd.setVisibility(View.GONE);
            holder.layoutCounter.setVisibility(View.VISIBLE);


            CartStore.addOrUpdate(
                    order.getProductName(),
                    order.getQuantity(),
                    order.getImageResId(),
                    order.getPrice(),
                    order.getMrp(),
                    1
            );
            notifyCartChanged();
        });

        holder.btnPlus.setOnClickListener(v -> {
            int c = order.getCount() + 1;
            order.setCount(c);
            holder.tvCount.setText(String.valueOf(c));

            CartStore.addOrUpdate(
                    order.getProductName(),
                    order.getQuantity(),
                    order.getImageResId(),
                    order.getPrice(),
                    order.getMrp(),
                    c
            );
            notifyCartChanged();
        });

        holder.btnMinus.setOnClickListener(v -> {
            int c = order.getCount() - 1;
            if (c <= 0) {
                order.setCount(0);

                holder.txtAdd.setVisibility(View.VISIBLE);
                holder.layoutCounter.setVisibility(View.GONE);

                CartStore.remove(order.getProductName(), order.getQuantity());
            } else {
                order.setCount(c);
                holder.tvCount.setText(String.valueOf(c));

                CartStore.addOrUpdate(
                        order.getProductName(),
                        order.getQuantity(),
                        order.getImageResId(),
                        order.getPrice(),
                        order.getMrp(),
                        c
                );
            }
            notifyCartChanged();
        });

        int screenWidth = holder.itemView.getContext().getResources().getDisplayMetrics().widthPixels;
        holder.itemView.getLayoutParams().width = screenWidth / 3;

    }

    private void notifyCartChanged() {
        if (cartListener != null) cartListener.onCartChanged(CartStore.getItemsCount());
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvPrice, tvMrp, tvQuantity, tvCount;
        TextView txtAdd;
        ImageView ivProduct;
        TextView btnMinus, btnPlus;
        LinearLayout layoutCounter;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvPrice       = itemView.findViewById(R.id.tvPrice);
            tvMrp         = itemView.findViewById(R.id.tvMrp);
            tvQuantity    = itemView.findViewById(R.id.tvQuantity);
            ivProduct     = itemView.findViewById(R.id.ivProduct);

            txtAdd        = itemView.findViewById(R.id.btnAdd);
            layoutCounter = itemView.findViewById(R.id.layoutCounter);
            btnMinus      = itemView.findViewById(R.id.btnMinus);
            btnPlus       = itemView.findViewById(R.id.btnPlus);
            tvCount       = itemView.findViewById(R.id.tvCount);
        }
    }

}