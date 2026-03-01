[Forside](../../../index.md) / [Forelesninger](../../index.md) / [Uke 10](../index.md) / [Forberedelse](../forberedelse.md) / [Oppgaver](oppgaver.md)

# Fasit (Uke 10)
**Tema:** Delegering og Observatør-observert mønster

## Fasit – Oppgave 1: Delegering (flervalg)

1. Riktig svar: 

    **B) At et objekt sender oppgaver videre til et internt objekt som utfører logikken**
	Begrunnelse: Delegering handler om at den delegerende overlater selve jobben til et annet objekt (delegaten), uten at dette nødvendigvis er synlig utenfra.

2. Riktig svar: 

    **C) Det gjør at vi kan bytte ut delegaten uten å endre den delegerende klassen**
	Begrunnelse: Ved å bruke et interface kan vi sende inn ulike implementasjoner som delegat, og dermed endre oppførsel uten å endre den delegerende klassen.

3. Riktig svar: 

    **A) En `Person`-klasse som har en `getChildCount()`-metode som kaller `children.size()`**
	Begrunnelse: Her delegerer `Person` til den interne listen `children` for å utføre logikken. Dette er et klassisk eksempel på delegering vi har brukt gjennom hele faget.


## Fasit – Oppgave 2: Observatør-observert (flervalg)

1. Riktig svar: 

    **B) Den observerte varsler observatørene automatisk når tilstanden endres**
	Begrunnelse: Kjernen i mønsteret er at den observerte sier ifra til observatørene, i stedet for at observatørene aktivt spør (polling).

2. Riktig svar: 

    **B) Det definerer metoden(e) som den observerte kaller for å varsle observatørene**
	Begrunnelse: Interfacet fungerer som en kontrakt som spesifiserer *hvordan* varsling skjer, og gir løs kobling fordi den observerte ikke trenger å kjenne de konkrete klassene.

3. Riktig svar: 

    **B) Prisen endres, og deretter itereres det over alle registrerte lyttere som varsles om endringen**
	Begrunnelse: `setPrice` oppdaterer prisen og kaller deretter `priceChanged(...)` på alle registrerte lyttere i en løkke.


## Fasit – Oppgave 3: Implementer observatør-observert
En mulig løsning:

```java
public interface TemperatureListener {
    void temperatureChanged(double oldTemp, double newTemp);
}
```

```java
import java.util.ArrayList;
import java.util.List;

public class TemperatureSensor {
    private double temperature;
    private List<TemperatureListener> listeners = new ArrayList<>();

    public TemperatureSensor(double initialTemperature) {
        this.temperature = initialTemperature;
    }

    public void addListener(TemperatureListener listener) {
        listeners.add(listener);
    }

    public void removeListener(TemperatureListener listener) {
        listeners.remove(listener);
    }

    public void setTemperature(double newTemperature) {
        double oldTemperature = this.temperature;
        this.temperature = newTemperature;
        for (TemperatureListener listener : listeners) {
            listener.temperatureChanged(oldTemperature, newTemperature);
        }
    }

    public double getTemperature() {
        return temperature;
    }
}
```

Eksempel på bruk:

```java
TemperatureSensor sensor = new TemperatureSensor(20.0);

sensor.addListener((oldTemp, newTemp) -> {
    System.out.println("Temperatur endret fra " + oldTemp + " til " + newTemp);
});

sensor.setTemperature(25.0);  // Skriver ut: "Temperatur endret fra 20.0 til 25.0"
sensor.setTemperature(18.5);  // Skriver ut: "Temperatur endret fra 25.0 til 18.5"
```
