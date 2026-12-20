package service;

import java.util.ArrayList;
import model.RentalCar;

public class CarService {
    private ArrayList<RentalCar> cars = new ArrayList<>();

    public CarService() {
        cars.add(new RentalCar("CAR-101", "Toyota", "Corolla", "Sedan", 3500.0, "Available"));
        cars.add(new RentalCar("CAR-102", "Honda", "CR-V", "SUV", 5500.0, "Rented"));
        cars.add(new RentalCar("CAR-103", "Mitsubishi", "Pajero", "SUV", 6500.0, "Available"));
        cars.add(new RentalCar("CAR-104", "Nissan", "X-Trail", "Crossover", 4800.0, "Maintenance"));
    }

    public boolean addCar(RentalCar car) {
        if (searchCar(car.getVehicleId()) != null) {
            return false;
        }
        cars.add(car);
        return true;
    }

    public ArrayList<RentalCar> getAllCars() {
        return cars;
    }

    public RentalCar searchCar(String id) {
        for (RentalCar c : cars) {
            if (c.getVehicleId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public boolean updateCar(String id, String brand, String modelName,
                             String category, double dailyRate, String status) {
        RentalCar c = searchCar(id);
        if (c != null) {
            c.setBrand(brand);
            c.setModelName(modelName);
            c.setCategory(category);
            c.setDailyRate(dailyRate);
            c.setStatus(status);
            return true;
        }
        return false;
    }

    public boolean deleteCar(String id) {
        RentalCar c = searchCar(id);
        if (c != null) {
            cars.remove(c);
            return true;
        }
        return false;
    }

    public int countByStatus(String status) {
        int count = 0;
        for (RentalCar c : cars) {
            if (c.getStatus().equalsIgnoreCase(status)) {
                count++;
            }
        }
        return count;
    }
}
