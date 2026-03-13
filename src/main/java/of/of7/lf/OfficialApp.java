package of.of7.lf;

public class OfficialApp extends PushNotificationSender{
    

    public static void main(String[] args) {
        Phone p1 = new Phone();
        PushNotificationSender oa1 = new OfficialApp();
        PushNotificationSender a1 = new App();

        p1.subscribe(oa1);
        p1.subscribe(a1);

        oa1.firePushNotification("test1");
        oa1.firePushNotification("test2");

    }
}
