// Base Class
class Device {
    protected String deviceName;
    protected boolean status;

    // Constructor
    public Device(String deviceName) {
        this.deviceName = deviceName;
        this.status = false;
    }

    // Turn ON
    public void turnOn() {
        status = true;
        System.out.println(deviceName + " is ON");
    }

    // Turn OFF
    public void turnOff() {
        status = false;
        System.out.println(deviceName + " is OFF");
    }
}

// Light Class
class Light extends Device {

    public Light(String deviceName) {
        super(deviceName);
    }

    @Override
    public void turnOn() {
        System.out.println("Turning ON Light");
        super.turnOn();
    }

    @Override
    public void turnOff() {
        System.out.println("Turning OFF Light");
        super.turnOff();
    }
}

// Fan Class
class Fan extends Device {

    public Fan(String deviceName) {
        super(deviceName);
    }

    @Override
    public void turnOn() {
        System.out.println("Turning ON Fan");
        super.turnOn();
    }

    @Override
    public void turnOff() {
        System.out.println("Turning OFF Fan");
        super.turnOff();
    }
}

// Main Class
public class SmartHomeApp {
    public static void main(String[] args) {

        // Polymorphism
        Device d1 = new Light("Living Room Light");
        Device d2 = new Fan("Ceiling Fan");

        Device[] devices = {d1, d2};

        System.out.println("Smart Home Control\n");

        // Turn ON devices
        for (Device d : devices) {
            d.turnOn();
            System.out.println();
        }

        // Turn OFF devices
        for (Device d : devices) {
            d.turnOff();
            System.out.println();
        }
    }
}