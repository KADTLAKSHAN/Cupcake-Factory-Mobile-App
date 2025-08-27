package com.example.thecupcakefactory;

public class Product {

    private String pID;
    private String pName;
    private double prices;
    private byte[] image;
    private String pCatname;

    public String getpID() {
        return pID;
    }

    public void setpID(String pID) {
        this.pID = pID;
    }

    public String getpName() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

    public double getPrices() {
        return prices;
    }

    public void setPrices(double prices) {
        this.prices = prices;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getpCatname() {
        return pCatname;
    }

    public void setpCatname(String pCatname) {
        this.pCatname = pCatname;
    }
}
