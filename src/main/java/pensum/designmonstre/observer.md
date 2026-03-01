[Forside](../../index.md) / [Pensum](../index.md) / [Designmønstre](index.md)

# Observatør-observert-mønsteret

**Innhold:**

* [Problemstilling](#problemstilling)
* [Løsning: Observatør-observert-mønsteret](#løsning-observatør-observert-mønsteret)
  * [Generell struktur](#generell-struktur-av-observatør-observert-mønsteret)
* [Eksempel: Idol og Beundrer](#eksempel-idol-og-beundrer)
  * [Utvidelser av eksempelet](#utvidelser-av-eksempelet)
* [Observatør-observert-mønsteret i Java](#observatør-observert-mønsteret-i-java)
  * [PropertyChangeSupport og PropertyChangeListener](#propertychangesupport-og-propertychangelistener)

## Problemstilling
Innkapsling brukes blant annet for å sikre at objekter er i en gyldig tilstand. I et program vil flere objekter virke sammen for å utføre en oppgave. En gyldig tilstand for hele systemet kan kreve at endringer i ett objekt påvirker ett eller flere andre objekter. Hvordan kan vi sikre at alle objektene i systemet er i en gyldig tilstand? Og hvordan beholder vi løse koblinger mellom objektene?

### En Minecraft-mod som gjorde at du ikke døde... 
**Denne forklaringen er laget for å prøve å vise hva dette mønsteret kan brukes til, men det er ikke pensum å kunne lage en mod til Minecraft!**
Se for deg Minecraft - en verden stappfull av objekter. For øvrig laget i Java! Det skjer ting hele tiden. Nye monster spawner, spillere drikker en potion, noen dør... og det artige er at man kan lage utvidelser til dette spillet, helt selv! Da bruker man rammeverk som [Forge](https://docs.minecraftforge.net/en/latest/).Så har du lyst til å lage modden *DontDie* som hindrer at du dør. Jo, du må klare å lirke kjøring av koden din mellom at du holder på å miste all hp'en din og så stoppe at du faktisk dør. Du må vite om at noe holder på å skje (du mister hp og er i ferd med å ) og i Minecraft løses dette ved at man kan abonnere på [hendelser](https://events.serilum.com/) (samme som obs-obs), og så kan man bestemme hva man vil gjøre. Minecraft-tillegget [nodead](https://www.curseforge.com/minecraft/mc-mods/you-can-not-dead/download/7202158) gjør dette [ved å](./kode/observa/nodead-0.1.1/com/aquavie/nodead/Main.class) abonnere på hendelsen *LivingDeathEvent* og så rett og slett kansellere døden! Vår bruk av observatør-mønsteret er enklere, men på samme måte som en observatør her stopper døden så *er* det pensum å kunne bruke observatører som mer enn passive aktører i systemet.

## Løsning: Observatør-observert-mønsteret

Ofte må et objekt (observatøren) vite når et annet objekt (den observerte) endrer tilstand, for eksempel ved at en variabel endres eller at en metode kalles. Observatør-observert-mønsteret er et designmønster som løser dette problemet ved å etablere en relasjon mellom observatøren og den observerte, slik at observatøren automatisk blir varslet når den observerte endrer tilstand.

I stedet for at observatøren kontinuerlig sjekker den observerte for endringer (polling), kan den observerte sende en melding til observatøren når en endring skjer. Dette gjør at systemet blir mer effektivt og responsivt, samtidig som det opprettholder løse koblinger mellom objektene.

### Generell struktur av observatør-observert-mønsteret

* **Observert:** Dette er objektet som har en tilstand som kan endres. Det opprettholder en liste over observatører og har metoder for å legge til, fjerne og varsle observatørene når tilstanden endres.
* **Observatør:** Dette er objektet som ønsker å bli varslet om endringer i en eller flere observerte. Det implementerer en metode for å motta varsler.

## Eksempel: Idol og Beundrer

* Et Idol har en hårfarge som Beundrer ønsker å kopiere.
* Hver gang Idol skifter hårfarge ønsker Beundrer å gjøre det samme.
* Idolet på sin side nyter å bli beundret og vil gjerne hjelpe Beundrer.
* Idol går med på å si fra til Beundrer hver gang hårfargen skifter.
* Figurene viser norske metodeNavn, mens koden viser engelsk.


<table markdown="1">
<tr>
<td align="left" style="vertical-align: top;" markdown="1">

```java
public class Idol {
    private Color hairColor = Color.BLONDE;
    private Beundrer beundrer = new Beundrer();

    public Idol() {}

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
        beundrer.hairColorChanged(hairColor);
    }
}
```

</td>
<td align="left" style="vertical-align: top;" markdown="1">

```java
public class Beundrer {
    private Color hairColor;

    public Beundrer() {}

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
    }

    public void hairColorChanged(Color newHairColor) {
        setHairColor(newHairColor);
        System.out.println("Beundrer har nå " + hairColor + " hår!");
    }
}
```

</td>
</tr>
</table>


### Problemet med denne løsningen
Vi har et Idol, og en Beundrer. Men hvis vi ser på koden så er disse sterkt knyttet til hverandre. Et Idol lager sin egen instans av Beundrer. Vi kan gjøre denne koden litt løsere knyttet ved at Idol kan få satt en Beundrer utenfra:  


<table markdown="1">
<tr>
<td align="left" style="vertical-align: top;" markdown="1">

```java
public class Idol {
    private Color hairColor = Color.BLONDE;
    private Beundrer beundrer;

    public Idol() {}

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
        notifyBeundrer();
    }

    public void addBeundrer(Beundrer beundrer) {
        this.beundrer = beundrer;
    }

    public void removeBeundrer(Beundrer beundrer) {
        beundrer = null;
    }

    public void notifyBeundrer() {
        if (this.beundrer != null)
            beundrer.hairColorChanged(hairColor);
    }
}
```

</td>
<td align="left" style="vertical-align: top;" markdown="1">

```java
public class Beundrer {
    private Color hairColor;

    public Beundrer() {}

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
    }

    public void hairColorChanged(Color newHairColor) {
        setHairColor(newHairColor);
        System.out.println("Beundrer har nå " + hairColor + " hår!");
    }
}
```

</td>
</tr>
</table>

![Sekvensdiagram Idol-Beundrer](../figurer/designmonstre/idol-beundrer.png)

### Problemet med denne løsningen
Vi har en løsere kobling, og det er mulig å lage nye Beundrere ved å arve Beundrer og så overstyre hva som skjer i setHårFarge(), men den er allikevel mulig å gjøre dette enda enklere.  

### Utvidelser av eksempelet

#### Flere beundrere

Vi kan enkelt utvide eksempelet til å støtte flere beundrere ved å la `Idol` opprettholde en liste av `Beundrer`-objekter. La oss legge til dette i Idol. Når Idol.setHårFarge kalles vil så notifyBeundrere hente opp alle beundrere og kalle hårfargeEndret hos hver av dem:

```java
<...koden før>
private List<Beundrer> beundrere = new ArrayList<>();

public void addBeundrer(Beundrer beundrer) {
    beundrere.add(beundrer);
}

public void removeBeundrer(Beundrer beundrer) {
    beundrere.remove(beundrer);
}

public void notifyBeundrere() {
    for (Beundrer beundrer : beundrere) {
        beundrer.hairColorChanged(hairColor);
    }
}
<...>
```

#### Forskjellige typer beundrere

Når vi har forskjellige typer beundrere som vil håndtere endringer på ulike måter, bør vi skille ut det som er felles ved å definere et *Interface*:

```java
public interface BeundrerListener {
    void hairColorChanged(Color newHairColor);
}
```

`Idol`-klassen kan da referere til interfacet i stedet for den konkrete klassen:

```java
private List<BeundrerListener> beundrere = new ArrayList<>();
```

Dette gir oss løsere koblinger og gjør det enkelt å legge til nye typer beundrere uten å endre `Idol`-klassen.

#### Flere egenskaper som følges

Dersom vi ønsker å varsle observatørene om flere typer endringer, har vi to alternativer:

1. **Separate metoder** for hver type endring i interfacet:

```java
public interface IdolListener {
    void hairColorChanged(Color newHairColor);
    void outfitChanged(Outfit newOutfit);
}
```

1. **Sende med en beskjed** om hva som er endret, slik at observatøren selv kan avgjøre hvordan den skal reagere:

```java
public interface IdolListener {
    void idolChanged(String property, Object newValue);
}
```

Det første alternativet gir tydeligere kontrakter, mens det andre gir mer fleksibilitet ved mange egenskaper.

## Observatør-observert-mønsteret i Java

Fram til Java 9 var det en innebygd støtte for observatør-observert-mønsteret gjennom `java.util.Observable` og `java.util.Observer`. Disse klassene er nå utdaterte, og det anbefales å implementere mønsteret selv eller bruke `PropertyChangeSupport` og `PropertyChangeListener` fra `java.beans`-pakken for mer fleksible løsninger (disse er ikke pensum). Det finnes også mange tredjepartsbiblioteker som tilbyr implementasjoner av dette mønsteret, for eksempel RxJava for reaktiv programmering.

### PropertyChangeSupport og PropertyChangeListener (ikke pensum)

`PropertyChangeListener`-interfacet definerer en metode `propertyChange(PropertyChangeEvent evt)`, som blir kalt når en egenskap endres.

`PropertyChangeEvent`-klassen inneholder informasjon om hvilken egenskap som endret seg, den gamle og den nye verdien.

`PropertyChangeSupport`-klassen kan brukes av den observerte for å håndtere registrering og varsling av lyttere. Den tilbyr metoder for å legge til og fjerne lyttere, samt en metode `firePropertyChange` for å varsle alle registrerte lyttere om en endring.

Den **observerte** må:

* Implementere `add`/`removePropertyChangeListener`-metoder
* Definere en `String`-konstant med navnet på hver property
* Ha et privat felt for å holde verdien til hver property
* Implementere en `set<Property>`-metode som først endrer det private feltet og deretter kaller `firePropertyChange` for å sende endringshendelser

**Observatøren** må:

* Implementere `PropertyChangeListener`-interfacet
* Implementere `propertyChange(PropertyChangeEvent evt)`-metoden som håndterer varselet

```java
public class Idol {
        public static final String HAIR_COLOR_PROPERTY = "hairColor";
        private final PropertyChangeSupport support = new PropertyChangeSupport(this);
        private Color hairColor = Color.BLONDE;

        public void addPropertyChangeListener(PropertyChangeListener listener) {
                support.addPropertyChangeListener(listener);
        }

        public void removePropertyChangeListener(PropertyChangeListener listener) {
                support.removePropertyChangeListener(listener);
        }

        public void setHairColor(Color hairColor) {
                Color oldHairColor = this.hairColor;
                this.hairColor = hairColor;
                support.firePropertyChange(HAIR_COLOR_PROPERTY, oldHairColor, hairColor);
        }
}
```

```java
public class Beundrer implements PropertyChangeListener {
        private Color hairColor;

        @Override
        public void propertyChange(PropertyChangeEvent evt) {
                if (evt.getPropertyName().equals(Idol.HAIR_COLOR_PROPERTY)) {
                        this.hairColor = (Color) evt.getNewValue();
                        System.out.println("Beundrer har nå " + hairColor + " hår!");
                }
        }
}
```

Målet her er altså å skape en svært løs kobling mellom de ulike komponentene av et system. Ulike varianter av dette designmønsteret brukes massevis (ikke bare i Minecraft!)
