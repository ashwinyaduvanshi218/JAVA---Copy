import java.util.Scanner;

// Base class
class Vehicle {
    private String registrationNo;
    private String owner;

    public void setRegistrationNo(String registrationNo) {
        this.registrationNo = registrationNo;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public String getOwner() {
        return owner;
    }

    public void showInfo() {
        System.out.println("Registration No: " + registrationNo);
        System.out.println("Owner: " + owner);
    }
}

// Derived class
class Car extends Vehicle {
    private String brand;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Brand: " + brand);
    }
}

// Derived from Car
class ElectricCar extends Car {
    private int batteryCapacity;

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }
}

// Main class
public class VehicleRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ElectricCar e1 = new ElectricCar();

        System.out.print("Enter Registration Number: ");
        e1.setRegistrationNo(sc.nextLine());

        System.out.print("Enter Owner Name: ");
        e1.setOwner(sc.nextLine());

        System.out.print("Enter Car Brand: ");
        e1.setBrand(sc.nextLine());

        System.out.print("Enter Battery Capacity (in kWh): ");
        e1.setBatteryCapacity(sc.nextInt());

        System.out.println("\n--- Vehicle Details ---");
        e1.showInfo();

        sc.close();
    }
}
