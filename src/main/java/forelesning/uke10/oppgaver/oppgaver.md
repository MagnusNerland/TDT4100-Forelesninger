[Forside](../../../index.md) / [Forelesninger](../../index.md) / [Uke 10](../index.md) / [Forberedelse](../forberedelse.md) / [Fasit](fasit.md)

# Oppgaver (Uke 10)
**Tema:** Delegering og Observatør-observert mønster

## Oppgave 1: Delegering (flervalg)
Velg det alternativet som passer best.

1. Hva er delegering?

   A) At en klasse kopierer all kode fra en annen klasse

   B) At et objekt sender oppgaver videre til et internt objekt som utfører logikken

   C) At en metode kaller seg selv rekursivt
   
   D) At vi bruker `static`-metoder i stedet for instansmetoder

2. Hva er en viktig fordel med å la den delegerende ta inn delegaten via et **interface**?
   
   A) Det gjør at koden kjører raskere
   
   B) Det gjør at vi slipper å skrive konstruktører
   
   C) Det gjør at vi kan bytte ut delegaten uten å endre den delegerende klassen
   
   D) Det gjør at delegaten automatisk blir `private`

3. Hvilken av disse er et eksempel på delegering vi allerede har brukt i faget?
   
   A) En `Person`-klasse som har en `getChildCount()`-metode som kaller `children.size()`
   
   B) En `main`-metode som printer "Hello World"
   
   C) En klasse som har et `private`-felt
   
   D) En `for`-løkke som itererer over en liste


## Oppgave 2: Observatør-observert (flervalg)
Velg det alternativet som passer best.

1. Hva er hovedidéen bak observatør-observert-mønsteret?
   
   A) Observatøren sjekker den observerte med jevne mellomrom for endringer
   
   B) Den observerte varsler observatørene automatisk når tilstanden endres
   
   C) Observatøren endrer tilstanden til den observerte direkte
   
   D) Den observerte arver fra observatøren

2. Hva er rollen til et **interface** (f.eks. `StockListener`) i observatør-observert-mønsteret?
   
   A) Det gjør at den observerte kjenner til de konkrete observatør-klassene
   
   B) Det definerer metoden(e) som den observerte kaller for å varsle observatørene
   
   C) Det hindrer at observatørene kan fjernes fra listen
   
   D) Det erstatter behovet for en liste med observatører

3. Hva skjer når `setPrice(...)` kalles i eksempelet med `Stock` og `StockListener`?
   
   A) Bare prisen endres, lytterne må selv sjekke etterpå
   
   B) Prisen endres, og deretter itereres det over alle registrerte lyttere som varsles om endringen
   
   C) En ny `Stock` opprettes med den nye prisen
   
   D) Lytterne fjernes fra listen


## Oppgave 3: Implementer observatør-observert
Du skal implementere et enkelt varslingssystem for en temperaturmåler. En `TemperatureSensor` (den observerte) holder på en temperatur og varsler alle registrerte lyttere når temperaturen endres.

Krav:
- Lag et interface `TemperatureListener` med metoden `temperatureChanged(double oldTemp, double newTemp)`.
- Lag klassen `TemperatureSensor` med felt for temperatur og en liste med lyttere.
- `TemperatureSensor` skal ha metoder for `addListener`, `removeListener` og `setTemperature`.
- `setTemperature` skal oppdatere temperaturen og varsle alle lyttere.

Starterkode:
```java
public interface TemperatureListener {
    // Fyll inn metoden
}

public class TemperatureSensor {
    private double temperature;
    // Fyll inn liste med lyttere

    public TemperatureSensor(double initialTemperature) {
        this.temperature = initialTemperature;
        // Fyll inn initialisering av listen
    }

    // Fyll inn addListener og removeListener

    public void setTemperature(double newTemperature) {
        // Fyll inn: oppdater temperatur og varsle lyttere
    }

    public double getTemperature() {
        return temperature;
    }
}
```
