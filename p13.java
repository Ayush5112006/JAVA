import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface VehicleInfo {
    String value() default "";
}

abstract class Vehicle {
    @VehicleInfo("Registration Number")
    private final String regNumber;
    @VehicleInfo("Owner Name")
    private String owner;
    public Vehicle(String regNumber, String owner) {
        this.regNumber = regNumber;
        this.owner = owner;
    }
    public final String getRegNumber() {
        return regNumber;
    }
    public String getOwner() {
        return owner;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }
    public abstract void displayDetails();
}

class Car extends Vehicle {
    private int seats;
    public Car(String regNumber, String owner, int seats) {
        super(regNumber, owner);
        this.seats = seats;
    }
    public void displayDetails() {
        System.out.println("Car: " + getRegNumber() + ", Owner: " + getOwner() + ", Seats: " + seats);
    }
}

class Bike extends Vehicle {
    private int cc;
    public Bike(String regNumber, String owner, int cc) {
        super(regNumber, owner);
        this.cc = cc;
    }
    public void displayDetails() {
        System.out.println("Bike: " + getRegNumber() + ", Owner: " + getOwner() + ", CC: " + cc);
    }
}

class Truck extends Vehicle {
    private int capacity;
    public Truck(String regNumber, String owner, int capacity) {
        super(regNumber, owner);
        this.capacity = capacity;
    }
    public void displayDetails() {
        System.out.println("Truck: " + getRegNumber() + ", Owner: " + getOwner() + ", Capacity: " + capacity + " tons");
    }
}

final class VehicleUtils {
    public static void printAnnotatedFields(Object obj) {
        Class<?> cls = obj.getClass().getSuperclass();
        for (Field field : cls.getDeclaredFields()) {
            if (field.isAnnotationPresent(VehicleInfo.class)) {
                field.setAccessible(true);
                VehicleInfo info = field.getAnnotation(VehicleInfo.class);
                try {
                    System.out.println(info.value() + ": " + field.get(obj));
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

public class p13 {
    public static void main(String[] args) {
        Car car = new Car("REG123", "Alice", 4);
        Bike bike = new Bike("REG456", "Bob", 150);
        Truck truck = new Truck("REG789", "Charlie", 10);
        car.displayDetails();
        bike.displayDetails();
        truck.displayDetails();
        System.out.println("Reflection Metadata:");
        VehicleUtils.printAnnotatedFields(car);
        VehicleUtils.printAnnotatedFields(bike);
        VehicleUtils.printAnnotatedFields(truck);
        System.out.println("24DCS139 Ayush Thummar");
    }
}
