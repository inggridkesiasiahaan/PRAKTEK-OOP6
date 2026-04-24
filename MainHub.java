public class MainHub {

    public static void main(String[] args) {

        SmartDevice device = new SmartLamp("192.168.1.1");

        device.turnOn();

        SmartLamp lamp = (SmartLamp) device;
        
        lamp.connectWifi();
    }
}