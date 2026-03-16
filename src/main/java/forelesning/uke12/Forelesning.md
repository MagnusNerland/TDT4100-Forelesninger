# Dagens tema:

- En rask introduksjon til JavaFX, med fokus på MVC
- Testing med JUnit
- Optional

## JavaFX med designmønsteret MVC

- Her kommer jeg til å vise en del lysark, faktisk, fordi de faktisk er veldig forklarende!

JavaFX er et bibliotek som brukes til å lage grafiske brukergrensesnitt. Det er kanskje ikke den kuleste, ei heller mest brukte, måten å lage GUI, men det er supert til å vise både objektorientering og MVC.


MVC står for *model-view-controller*. Det var kanskje ikke så mye enklere... men se for deg at du har laget et fullstendig system. Masse klasser som snakker sammen, og så har du en main-metode som gradvis bygger opp og manipulerer objektene. Så tenker du, *hadde det ikke vært mye kulere å lage et brukergrensesnitt der jeg kan manipulere systemet der og da, ved å skrive inn ulike ting eller trykke på noen knapper i et grafisk brukergrensesnitt?* Jepp - det hadde vært mye kulere! Men dersom en skal gjøre det på en smart måte, da er det viktig å ha en *løs kobling* mellom systemet du har laget (kall det fra nå **modellen**) og brukergrensesnittet. Designmønsteret MVC betyr at en deler alt opp i tre deler:

- **Model**: Dette er systemet som håndterer logikken, det som *gjør noe*. Denne bør idéelt sett ikke ane at det finnes noen av de to under. Alt den gjør er å håndtere kall fra en plass, og være tilfreds med det.
- **Controller**: Dette er koden som finnes for å *knytte model sammen med view*. Denne bør være så liten som mulig, og altså ikke inneholde mer logikk enn det som er nødvendig for å kjøre systemet. Hvis den blir for stor kan det være et tegn på at en heller burde utvidet modellen.
- **View**: Dette er koden som definerer det faktiske brukergrensesnittet. Denne er i JavaFX gjerne representert i en FXML-fil (men man kan også bygge den opp i Java-kode). Eksempelet viser FXML.

## Optional - En grei nok løsning på et kjipt problem.

Jeg skal holde forklaringen om Optional rimelig kort. De første lysarkene [her](./Null%20-%20The%20Billion%20Dollar%20mistake%20-%20and%20how%20to%20deal%20with%20it.pdf) sier det enkelt: *Det er kjipt at vi kan ha objekter med verdi `null`. Optional er en løsning på dette*. Ta en kikk på [Person.java](./Optional/person/Person.java). Der har jeg vist et typisk eksempel på hvordan man har en metode som skal returnere en Person, men denne personen *kan* være null også! Koden bør være rimelig forklarende.

Den beste måten jeg har for å tenkte når man skal bruke Optional og ikke kommer fra Vegard Hellem, som foreleste om nettopp dette:

- Aldri la en public metode kunne returnere null.
- Alle metoder som er public må returnere `Optional<T>` hvis resultatet kan være null, som `public Optional<Person> findFirstPerson(Predicate pred)`
- Hvis en public metode derimot potensielt er garantert å aldri returnere null, da kan den returnere en `T`, som `public Person getPerson()`.

Optional er ikke i noen øving, men det kommer rimelig sikkert en slik en på eksamen.
