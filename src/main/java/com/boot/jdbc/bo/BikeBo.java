package com.boot.jdbc.bo;

public class BikeBo {

    protected int bikeNo;
    protected String bikeName;
    protected String bikeColor;
    protected String bikeModel;


    public BikeBo(int bikeNo, String bikeName, String bikeColor, String bikeModel) {
        this.bikeNo = bikeNo;
        this.bikeName = bikeName;
        this.bikeColor = bikeColor;
        this.bikeModel = bikeModel;
    }

    public BikeBo() {
        super();
    }

    public int getBikeNo() {
        return bikeNo;
    }

    public void setBikeNo(int bikeNo) {
        this.bikeNo = bikeNo;
    }

    public String getBikeName() {
        return bikeName;
    }

    public void setBikeName(String bikeName) {
        this.bikeName = bikeName;
    }

    public String getBikeColor() {
        return bikeColor;
    }

    public void setBikeColor(String bikeColor) {
        this.bikeColor = bikeColor;
    }

    public String getBikeModel() {
        return bikeModel;
    }

    public void setBikeModel(String bikeModel) {
        this.bikeModel = bikeModel;
    }

    @Override
    public String toString() {
        return "BikeBo{" +
                "bikeNo=" + bikeNo +
                ", bikeName='" + bikeName + '\'' +
                ", bikeColor='" + bikeColor + '\'' +
                ", bikeModel='" + bikeModel + '\'' +
                '}';
    }
}
