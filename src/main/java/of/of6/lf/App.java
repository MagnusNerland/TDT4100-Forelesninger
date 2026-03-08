package of.of6.lf;

import java.util.ArrayList;
import java.util.List;

public class App {
    private List<AppListener> listeners = new ArrayList<>();

    public void subscribe(AppListener listener){
        if (this.listeners.contains(listener)) {
            throw new IllegalStateException("Already subscribed!");
        }
        this.listeners.add(listener);
    }

    public void unsubscribe(AppListener listener){
        if (!this.listeners.contains(listener)) {
            throw new IllegalStateException("Cannot unsubscribe without being subscribed first!");
        }
        this.listeners.remove(listener);
    }

    public void firePushNotification(String notification) {
        this.listeners.forEach(listener -> listener.receivePushNotification(notification));
    }
}
