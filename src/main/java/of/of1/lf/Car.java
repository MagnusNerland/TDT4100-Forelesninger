package of.of1.lf;

public class Car {
    
    String brand;
    String model;
    int productionYear;
    double distanceDriven;
    double speed;
    
    public Car(String brand, String model, int productionYear, double distanceDriven) {
        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
        this.distanceDriven = distanceDriven;
        this.speed = 0.0;
    }
    
    public void accelerate(double amount) {
        if (amount <= 0) {
            return;
        }
        this.speed += amount;
    }
    
    public void brake(double amount) {
        if (amount <= 0) {
            return;
        }
        this.speed = Math.max(this.speed-amount, 0);
    }

    public double getSpeed() {
        return this.speed;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
    }

    public double getDistanceDriven() {
        return distanceDriven;
    }

    public void driveDistance(double amount) {
        if (amount <= 0) {
            return;
        }
        this.distanceDriven += amount;
    }



    @Override
    public String toString() {
        return "Car [brand=" + brand + ", model=" + model + ", productionYear=" + productionYear + ", distanceDriven="
                + distanceDriven + ", speed=" + speed + "]";
    }
    
    public static void main(String[] args) {
        // Produsent, Modell, Produksjonsår, Kilometerstand
        Car car = new Car("S-MAX", "Ford", 2019, 356.0);
        System.out.println(car);
        
        car.accelerate(50);
        car.brake(20);
        System.out.println(car);
        
        car.brake(60);
        System.out.println(car);
        
        car.driveDistance(256.0);
        System.out.println(car);
    }

}
