package forelesning.uke10.observa.observerfx;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ObserverFx {
    
    public static void main(String[] args) {
        
        StringProperty stringProperty = new SimpleStringProperty("Hello");
        stringProperty.addListener((observable, oldValue, newValue) -> {
            System.out.println("String changed from " + oldValue + " to " + newValue);
        });

        stringProperty.set("World");
        
    }
}
