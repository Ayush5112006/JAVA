interface Switchable {
    void turnOn();
    void turnOff();
    default void status() {
        System.out.println("Device is operational");
    }
    static void systemCheck() {
        System.out.println("Running system-wide switchable check...");
    }
}

interface Schedulable {
    void schedule(String time);
    default void cancelSchedule() {
        System.out.println("Schedule cancelled");
    }
}

interface SensorEnabled {
    void detectMotion();
    default void sensorStatus() {
        System.out.println("Sensor active");
    }
}

class Light implements Switchable, Schedulable {
    public void turnOn() { System.out.println("Light turned on"); }
    public void turnOff() { System.out.println("Light turned off"); }
    public void schedule(String time) { System.out.println("Light scheduled at " + time); }
}

class Fan implements Switchable, Schedulable {
    public void turnOn() { System.out.println("Fan turned on"); }
    public void turnOff() { System.out.println("Fan turned off"); }
    public void schedule(String time) { System.out.println("Fan scheduled at " + time); }
}

class Thermostat implements Switchable, Schedulable {
    public void turnOn() { System.out.println("Thermostat turned on"); }
    public void turnOff() { System.out.println("Thermostat turned off"); }
    public void schedule(String time) { System.out.println("Thermostat scheduled at " + time); }
}

class Camera implements Switchable, SensorEnabled {
    public void turnOn() { System.out.println("Camera turned on"); }
    public void turnOff() { System.out.println("Camera turned off"); }
    public void detectMotion() { System.out.println("Camera detected motion"); }
}

public class p321{
    public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();
        Thermostat thermostat = new Thermostat();
        Camera camera = new Camera();

        light.turnOn();
        light.schedule("07:00 PM");
        fan.turnOn();
        fan.schedule("08:00 PM");
        thermostat.turnOn();
        thermostat.schedule("06:00 AM");
        camera.turnOn();
        camera.detectMotion();

        light.status();
        camera.sensorStatus();
        Switchable.systemCheck();

        System.out.println("24DCS139 Ayush Thummar");
    }
}
