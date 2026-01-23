package of.of2.lf;

public class Car {

    String brand;
    String model;
    String licensePlate;
    int productionYear;
    double distanceDriven;
    double speed;

    public Car(String model, String brand, String licensePlate, int productionYear, double distanceDriven) {
        this.brand = brand;
        this.model = model;
        this.licensePlate = licensePlate;
        this.productionYear = productionYear;
        this.distanceDriven = distanceDriven;
        this.speed = 0.0;
    }

    

    @Override
    public String toString() {
        return "Car [brand=" + brand + ", model=" + model + ", licensePlate=" + licensePlate + ", productionYear="
                + productionYear + ", distanceDriven=" + distanceDriven + ", speed=" + speed + "]";
    }



    public static void main(String[] args) {
        Car car = new Car("DMC-12", "DeLorean", "OUTATIME", 1981, 10);
        System.out.println(car);
    }

}
