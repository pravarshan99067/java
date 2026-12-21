
abstract class SmartDevice {
    final int deviceId;

    SmartDevice(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device " + deviceId + " is switched OFF");
    }
}

class Light extends SmartDevice {

    Light(int deviceId) {
        super(deviceId);
    }

    void switchOn() {
        System.out.println("Light " + deviceId + " is switched ON");
    }
}

class Fan extends SmartDevice {

    Fan(int deviceId) {
        super(deviceId);
    }

    void switchOn() {
        System.out.println("Fan " + deviceId + " starts rotating");
    }
}

class AirConditioner extends SmartDevice {

    AirConditioner(int deviceId) {
        super(deviceId);
    }

    void switchOn() {
        System.out.println("AC " + deviceId + " starts cooling");
    }
}

public class SmartHome {
    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner ac = new AirConditioner(103);

        System.out.println("LIGHT");
        l.switchOn();
        l.switchOff();

        System.out.println();

        System.out.println("FAN");
        f.switchOn();
        f.switchOff();

        System.out.println();

        System.out.println("AIR CONDITIONER");
        ac.switchOn();
        ac.switchOff();
    }
}
