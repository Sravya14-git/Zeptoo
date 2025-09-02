package com.example.zeptoo.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zeptoo.ModelClass.SavedaddrModel;
import com.example.zeptoo.R;

import java.util.List;

public class SavedadrAdapter extends RecyclerView.Adapter<SavedadrAdapter.AddressViewHolder> {

    private List<SavedaddrModel> addressList;
    private OnAddressClickListener listener;

    public void addAddress(SavedaddrModel newAddress) {
        addressList.add(newAddress);
        notifyItemInserted(addressList.size() - 1);
    }

    public void updateAddress(int pos, SavedaddrModel newAddress) {
        addressList.set(pos, newAddress);
        notifyItemChanged(pos);
    }
    public interface OnAddressClickListener {
        void onMenuClick(int position, View view);
    }

    public SavedadrAdapter(List<SavedaddrModel> addressList, OnAddressClickListener listener) {
        this.addressList = addressList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AddressViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_address, parent, false);
        return new AddressViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddressViewHolder holder, int position) {
        SavedaddrModel model = addressList.get(position);
        holder.tvTitle.setText(model.getLabel());
        holder.tvDetails.setText(model.getDetails());

        holder.moreBtn.setOnClickListener(v -> listener.onMenuClick(position, v));
    }

    @Override
    public int getItemCount() {
        return addressList.size();
    }

    public static class AddressViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDetails;
        ImageView moreBtn;

        public AddressViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDetails = itemView.findViewById(R.id.tvDetails);
            moreBtn = itemView.findViewById(R.id.addedit);
        }
    }
}
