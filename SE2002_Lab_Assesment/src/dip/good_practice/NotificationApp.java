public class NotificationApp {
    private MsgService service;

    public NotificationApp(MsgService service) {
        this.service = service;
    }

    public void notify(String message) {
        service.send(message);
    }
}
