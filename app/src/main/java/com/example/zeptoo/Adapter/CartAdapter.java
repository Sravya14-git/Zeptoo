package com.example.zeptoo.Adapter;

//import static android.os.Build.VERSION_CODES.R;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.zeptoo.CartActivity;
import com.example.zeptoo.CartStore;
import com.example.zeptoo.ModelClass.CartItemModel;
import com.example.zeptoo.R;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    public interface OnCartChangeListener { void onCartUpdated(); }

    private final List<CartItemModel> cartList;
    private final Context context;
    private final OnCartChangeListener listener;

    public CartAdapter(List<CartItemModel> cartList, Context context, OnCartChangeListener listener) {
        this.cartList = cartList;
        this.context = context;
        this.listener = listener;
    }

    @NonNull @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItemModel item = cartList.get(position);

        holder.productName.setText(item.getName());
        holder.productPackage.setText(item.getPackageSize());
        holder.cartQuantity.setText(String.valueOf(item.getQuantity()));
        holder.productPrice.setText("₹" + item.getPrice());
        holder.productMrp.setText("₹" + item.getMrp());
        holder.productMrp.setPaintFlags(holder.productMrp.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

        holder.productImage.setImageResource(R.drawable.cart);


        holder.btnPlus.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            CartItemModel it = cartList.get(pos);
            int newQty = it.getQuantity() + 1;
            it.setQuantity(newQty);
            CartStore.addOrUpdate(it, newQty);
            notifyItemChanged(pos);
            if (listener != null) listener.onCartUpdated();
        });

        holder.btnMinus.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            CartItemModel it = cartList.get(pos);
            int newQty = it.getQuantity() - 1;
            if (newQty <= 0) {
                CartStore.remove(it.getId());
                cartList.remove(pos);
                notifyItemRemoved(pos);
                notifyItemRangeChanged(pos, cartList.size() - pos);
            } else {
                it.setQuantity(newQty);
                CartStore.addOrUpdate(it, newQty);
                notifyItemChanged(pos);
            }
            if (listener != null) listener.onCartUpdated();
        });
    }

    @Override public int getItemCount() { return cartList.size(); }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName, productPackage, productPrice, productMrp;
        TextView btnMinus, btnPlus, cartQuantity;

        CartViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage   = itemView.findViewById(R.id.cartproductImage);
            productName    = itemView.findViewById(R.id.cartproductName);
            productPackage = itemView.findViewById(R.id.cartproductPackage);
            productPrice   = itemView.findViewById(R.id.cartproductPrice);
            productMrp     = itemView.findViewById(R.id.cartproductMrp);
            btnMinus       = itemView.findViewById(R.id.btncartMinus);
            btnPlus        = itemView.findViewById(R.id.btncartPlus);
            cartQuantity   = itemView.findViewById(R.id.cartQuantity);
        }
    }
}
