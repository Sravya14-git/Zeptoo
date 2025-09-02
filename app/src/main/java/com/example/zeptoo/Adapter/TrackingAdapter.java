package com.example.zeptoo.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.zeptoo.ModelClass.Trackingmodel;
import com.example.zeptoo.MyOrderActivity;
import com.example.zeptoo.R;

import java.util.List;

public class TrackingAdapter extends RecyclerView.Adapter<TrackingAdapter.TrackingViewHolder> {

    private List<Trackingmodel> trackingList;
    private MyOrderActivity myOrderActivity;

    public TrackingAdapter(MyOrderActivity myOrderActivity, List<Trackingmodel> trackingList) {
        this.trackingList = trackingList;
        this.myOrderActivity = myOrderActivity;
    }

    @NonNull
    @Override
    public TrackingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tracking, parent, false);
        return new TrackingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrackingViewHolder holder, int position) {
        Trackingmodel model = trackingList.get(position);

        holder.tvArrivingTime.setText("" + model.getArrivingTime());
        holder.tvStatusMessage.setText("Status:  " + model.getStatusMessage());
        holder.tvDelayMessage.setText(model.getDelayMessage());

        holder.tvDeliveryName.setText(model.getDeliveryName());
        holder.tvDeliveryRole.setText(model.getDeliveryRole());
        holder.tvItemCount.setText(model.getItemCount());
        holder.tvDeliveryLocation.setText(model.getDeliveryLocation());
        holder.tvToPay.setText(model.getToPay());
    }

    @Override
    public int getItemCount() {
        return trackingList.size();
    }

    static class TrackingViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId,tvArrivingTime, tvStatusMessage, tvDelayMessage,
                tvDeliveryName, tvDeliveryRole, tvItemCount, tvDeliveryLocation, tvToPay;

        public TrackingViewHolder(@NonNull View itemView) {
            super(itemView);
            tvArrivingTime = itemView.findViewById(R.id.text3);
            tvStatusMessage = itemView.findViewById(R.id.textpacked);
            tvDelayMessage = itemView.findViewById(R.id.textdelay);
            tvDeliveryName = itemView.findViewById(R.id.statusname);
            tvDeliveryRole = itemView.findViewById(R.id.statustxt);
            tvItemCount = itemView.findViewById(R.id.itemcount);
            tvDeliveryLocation = itemView.findViewById(R.id.statustxt1);
            tvToPay = itemView.findViewById(R.id.topaytxt);
        }
    }
}
