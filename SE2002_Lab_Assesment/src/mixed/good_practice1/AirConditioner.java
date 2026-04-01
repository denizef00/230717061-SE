public class AirConditioner implements Thermostat, Switchable{
    @Override
    public void adjustTemperature(int t) {
        System.out.println("AC On");
    }

    @Override
    public void turnOn() {
        System.out.println("AC On");
    }
}
