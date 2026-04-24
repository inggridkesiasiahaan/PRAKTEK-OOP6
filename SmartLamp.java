public class SmartLamp extends SmartDevice implements Connectable {
    SmartLamp(String ipAddress){
        super(ipAddress);
    }

    @Override
    public void turnOn() {
        System.out.println("lampu menyala terang dengan IP [ipAddress]");
    }

    @Override
    public void connectWifi() {
        System.out.println("lampu terhubung ke Wifi rumah");

    }

}
