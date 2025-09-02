package com.example.zeptoo.ModelClass;

import android.os.Parcel;
import android.os.Parcelable;

public class OrderModel implements Parcelable {

    private String productName;
    private int price;
    private int mrp;
    private String quantity;
    private int imageResId;
    private int count;


    public OrderModel(String productName, int price, int mrp, String quantity, int imageResId) {
        this.productName = productName;
        this.price = price;
        this.mrp = mrp;
        this.quantity = quantity;
        this.imageResId = imageResId;
        this.count = 0;
    }




    //////getter/////
    public String getProductName() { return productName; }
    public int getPrice() { return price; }
    public int getMrp() { return mrp; }
    public String getQuantity() { return quantity; }
    public int getImageResId() { return imageResId; }
    public int getCount() { return count; }



   ////setter/////
    public void setCount(int count) { this.count = count; }

    protected OrderModel(Parcel in) {
        productName = in.readString();
        price = in.readInt();
        mrp = in.readInt();
        quantity = in.readString();
        imageResId = in.readInt();
        count = in.readInt();
    }

    public static final Creator<OrderModel> CREATOR = new Creator<OrderModel>() {
        @Override
        public OrderModel createFromParcel(Parcel in) {
            return new OrderModel(in);
        }

        @Override
        public OrderModel[] newArray(int size) {
            return new OrderModel[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(productName);
        dest.writeInt(price);
        dest.writeInt(mrp);
        dest.writeString(quantity);
        dest.writeInt(imageResId);
        dest.writeInt(count);


    }

}
