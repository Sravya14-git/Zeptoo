package com.example.zeptoo.ModelClass;

public class CartItemModel {
    private String id;
    private String name;
    private String packageSize;
    private int imageResId;
    private double price;
    private double mrp;
    private int quantity;

    public CartItemModel(String name, String packageSize, int imageResId, double price, double mrp, int quantity) {
        this.id = name + "|" + packageSize;
        this.name = name;
        this.packageSize = packageSize;
        this.imageResId = imageResId;
        this.price = price;
        this.mrp = mrp;
        this.quantity = quantity;
    }


    /////getter/////----
    public String getId() { return id; }
    public String getName() { return name; }

    public int getImageResId() {
        return imageResId;
    }


    public String getPackageSize() { return packageSize; }
    public double getPrice() { return price; }
    public double getMrp() { return mrp; }
    public int getQuantity() { return quantity; }


    ////setter/////------
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

}
