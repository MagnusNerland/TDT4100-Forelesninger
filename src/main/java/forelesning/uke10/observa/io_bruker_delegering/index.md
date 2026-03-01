# Hva skjer

## Innlesing fra terminal
Vi bruker *java.util.Scanner* til å lese inn fra terminalen. Dette er en typisk måte å lese inn på.

## Deklarasjoner av interface og klasser inni samme fil
Inni filen [ObserverScanner](./ObserverScanner.java) vil du finne interfacet *Observer* og klassen *EventSource*. Dette er en typisk ting dersom man kun ønsker å bruke disse i hovedklassen selv. Du slipper en del filer...


## Observering
Klassen [ObserverScanner](./ObserverScanner.java) implementerer den typiske oppførselen for den observerte, ved at man kan legge til observatører. Det som er litt annerledes her er at alle observatørene er lagt til som lambdaer. Hvordan i all verden er dette mulig? Vel, hvor mange abstrakte metoder har interfacet for observatøren? En! Det er et funksjonelt interface, og da er det jo lov.

For enkelthets skyld har vi lagt til alle observatørene i main-metoden. Du vil også se at den siste observatøren er rimelig komplisert, den skriver alle ting den observerer til en fil (som du vil finne i samme mappe, fordi mappen er hardkodet til dette). 

## Delegering
java.io bruker delegering - hver gang du plugger inn en ny rørstuss som i denne kodesnutten, da *delegerer* du ansvaret for å gjøre en jobb til det du sender med som argument. Poenget her er jo at det er mange måter å lese fra, eller skrive til, noe. Det kan være en lokal fil, noe en leser fra nettet, en database... Men dette er beskrevet i mer detalj i [uke09](../../../uke09/TDT4100%20-%20uke%209%20-%20io%20-%20filhåndtering%202026.pdf).
```java
                try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(logFile, true)))) {
                    System.out.println("Skriver til filen "+pw.getClass().toGenericString());
                    pw.println(LocalDateTime.now() + ": " + event);
                }

```
Vi kunne brukt andre rørstusser dersom vi ønsket en annen oppførsel (eksemplene er ikke del av pensum, men for å skape forståelse for konseptet):
```java
// → Fil
PrintWriter pw1 = new PrintWriter(new FileWriter("file.txt"));        
// → Denne brukes for å skrive til en fil i minnet, ikke på disk:
PrintWriter pw2 = new PrintWriter(new StringWriter());                 
// → En slik ville skrevet til nettverket:
PrintWriter pw3 = new PrintWriter(new OutputStreamWriter(socket.getOutputStream())); 
```

