package model;

public class RentalCar extends Vehicle {
    private String category;
    private double dailyRate;
    private String status;

    public RentalCar(String vehicleId, String brand, String modelName,
                     String category, double dailyRate, String status) {
        super(vehicleId, brand, modelName);
        this.category = category;
        this.dailyRate = dailyRate;
        this.status = status;
    }

    public String getCategory() {
        return category;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getStatus() {
        return status;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public void displayInfo() {
        System.out.println("Vehicle ID: " + getVehicleId());
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModelName());
        System.out.println("Category: " + category);
        System.out.println("Daily Rate: " + dailyRate);
        System.out.println("Status: " + status);
    }
}
