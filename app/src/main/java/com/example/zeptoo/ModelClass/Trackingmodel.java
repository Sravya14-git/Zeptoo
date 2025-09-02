package com.example.zeptoo.ModelClass;

import android.os.Parcel;
import android.os.Parcelable;

public class Trackingmodel implements Parcelable {

   // private String orderId;
    private String arrivingTime;
    private String statusMessage;
    private String delayMessage;
    private String deliveryName;
    private String deliveryRole;
    private String itemCount;
    private String deliveryLocation;
    private String toPay;

    public Trackingmodel() {}
    public Trackingmodel(String arrivingTime, String statusMessage, String delayMessage, String deliveryName,
                         String deliveryRole, String itemCount, String deliveryLocation, String toPay) {
       // this.orderId = orderId;
        this.arrivingTime = arrivingTime;
        this.statusMessage = statusMessage;
        this.delayMessage = delayMessage;
        this.deliveryName = deliveryName;
        this.deliveryRole = deliveryRole;
        this.itemCount = itemCount;
        this.deliveryLocation = deliveryLocation;
        this.toPay = toPay;
    }

    protected Trackingmodel(Parcel in) {
        //orderId = in.readString();
        arrivingTime = in.readString();
        statusMessage = in.readString();
        delayMessage = in.readString();
        deliveryName = in.readString();
        deliveryRole = in.readString();
        itemCount = in.readString();
        deliveryLocation = in.readString();
        toPay = in.readString();
    }

    public static final Creator<Trackingmodel> CREATOR = new Creator<Trackingmodel>() {
        @Override
        public Trackingmodel createFromParcel(Parcel in) {
            return new Trackingmodel(in);
        }

        @Override
        public Trackingmodel[] newArray(int size) {
            return new Trackingmodel[size];
        }
    };

    // Getters
  //  public String getOrderId() { return orderId; }
    public String getArrivingTime() { return arrivingTime; }
    public String getStatusMessage() { return statusMessage; }
    public String getDelayMessage() { return delayMessage; }
    public String getDeliveryName() { return deliveryName; }
    public String getDeliveryRole() { return deliveryRole; }
    public String getItemCount() { return itemCount; }
    public String getDeliveryLocation() { return deliveryLocation; }
    public String getToPay() {
        return toPay;
    }


    //////setter/////
   // public void setOrderId(String orderId) { this.orderId = orderId; }
    public void setStatusMessage(String statusMessage) { this.statusMessage = statusMessage; }
    public void setArrivingTime(String arrivingTime) { this.arrivingTime = arrivingTime; }
    public void setDelayMessage(String delayMessage) { this.delayMessage = delayMessage; }
    public void setItemCount(String itemCount) { this.itemCount = itemCount; }
    public void setToPay(String toPay) { this.toPay = toPay; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeString(arrivingTime);
        parcel.writeString(statusMessage);
        parcel.writeString(delayMessage);
        parcel.writeString(deliveryName);
        parcel.writeString(deliveryRole);
        parcel.writeString(itemCount);
        parcel.writeString(deliveryLocation);
        parcel.writeString(toPay);
    }
}