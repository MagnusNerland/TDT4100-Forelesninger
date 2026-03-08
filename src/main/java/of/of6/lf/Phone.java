package of.of6.lf;

import java.util.ArrayList;
import java.util.List;

public class Phone implements AppListener{
    private List<String> notifications = new ArrayList<>();
    private List<App> subscribingTo = new ArrayList<>();

    @Override
    public void receivePushNotification(String notification) {
        this.notifications.add(notification);
        System.out.println("Phone received notification " + notification);
    }
    
    public void addApp(App app) {
        if (this.subscribingTo.contains(app)) {
            throw new IllegalStateException("Already subscribed!");
        }
        this.subscribingTo.add(app);
        app.subscribe(this);
    }
    
    public void removeApp(App app) {
        if (!this.subscribingTo.contains(app)) {
            throw new IllegalStateException("Cannot unsubscribe when not subscribed!");
        }
        this.subscribingTo.remove(app);
        app.unsubscribe(this);
    }
}