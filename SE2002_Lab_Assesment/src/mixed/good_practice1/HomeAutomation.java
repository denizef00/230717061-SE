public class HomeAutomation {

    public void activateDevice(Switchable device) {
        device.turnOn();
    }

    public void setRoomTemperature(Thermostat device, int temp) {
        device.adjustTemperature(temp);
    }

}
