public class GmailService implements  MsgService{
    @Override
    public void send(String msg) {
        System.out.println("Gmail: " + msg);
    }
}
