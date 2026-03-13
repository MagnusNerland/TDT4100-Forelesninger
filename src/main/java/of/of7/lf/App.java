package of.of7.lf;

import java.time.LocalDate;

public class App extends PushNotificationSender{
    private int lastPushNotificationSent = 0;

    @Override
    public void firePushNotification(String notification) {
        if (lastPushNotificationSent == (int) LocalDate.now().toEpochDay()) {
            throw new IllegalStateException("Daily notification already sent!");
        }
        super.firePushNotification(notification);
        this.lastPushNotificationSent = (int) LocalDate.now().toEpochDay();
    }
}
