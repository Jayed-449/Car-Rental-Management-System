package model;

public abstract class Vehicle {
    private String vehicleId;
    private String brand;
    private String modelName;

    public Vehicle(String vehicleId, String brand, String modelName) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.modelName = modelName;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModelName() {
        return modelName;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public abstract void displayInfo();
}
