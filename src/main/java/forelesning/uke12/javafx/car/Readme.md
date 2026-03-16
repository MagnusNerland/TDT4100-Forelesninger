# Noen tanker om eksempelet


## Modellen

Modellen består av en tre klasser, ["Plate.java"](./model/Plate.java), ["Person.java"](./model/Person.java) og ["Car.java"](./model/Car.java). 

I utgangspunktet er det Car som inneholder alle metoder som trengs for å styre tilstanden i dette systemet. ´Plate´ brukes kun internt for å representere et legalt registreringsskilt - så dette er et eksempel på ´komposisjon´. Bilen tillater derimot Person-objekter direkte inn som argumenter. Disse kan jo leve sitt eget liv, og vil ikke 'dø' når Car-objektet skulle finne på å fjerne personen, for eksempel når man fjerner en passasjer (delegering ved ´aggregering´). Dette er for øvrig et veldig forenklet eksempel, en drøss med sjekker som ikke er laget. Du kan for eksempel lage en bil med -1 seter!

Men det er heller ikke poenget å vise en fullstendig greie. Det som er viktig er å vise at vi har et fungerende system som virker gjennom å opprette en ´Car´ og så kalle metoder for å legge til fører og passasjerer, og så be bilen om å skrive ut en tekstrepresentasjon av hele tilstanden sin.

## To implementasjoner av brukergrensesnitt!

For å vise at modellen her er helt løst koblet til brukergrensesnittet har jeg laget *to* separate brukergrensesnitt, ett du kan manipulere gjennom et terminalvindu og ett som bruker JavaFX. Begge disse bruker modellen uten å røre dennes kode.

### Terminal

I denne løsningen har jeg ikke laget noe skille mellom kontrolleren og brukergrensesnittet, alt er implementert i ["TerminalCar.java"](./terminal/TerminalCar.java). I denne løsningen synes jeg det ville blitt litt for kunstig å faktisk skille dem. Vi bruker *Scanner* til å lese fra terminalen - en klassisk løsning. Vi bruker en sekvensiell måte å manipulere innhold.

### JavaFX

Her er derimot MVC helt separert: [CarGUI.fxml](./gui/CarGUI.fxml) og controller ["CarAppController.java"](./gui/CarAppController.java) separert klart. I tillegg har vi ["CarApp.java"](./gui/CarApp.java), som tar seg av å faktisk kjøre JavaFX-applikasjonen.

### Hvordan skjer koblingen egentlig mellom M, V og C?

- Les [CarApp.java](./gui/CarApp.java). Den laster inn [CarGUI.fxml](./gui/CarGUI.fxml).
- Les [CarGUI.fxml](./gui/CarGUI.fxml). På .linje 9, heeeelt til høyre, der står det hvilken controller som skal hentes inn. Her heter den [CarAppController.java](./gui/CarAppController.java).
- Les [CarAppController.java](./gui/CarAppController.java). Denne har noen merkelige saker. En drøss med felt og metoder har *tagger* som `@FXML` foran seg. Dette er metoder, og felt, som brukes inni selve grensesnittet. Dersom du henter opp [CarGUI.fxml](./gui/CarGUI.fxml) vil du finne dem igjen! Noen refererer til navn på tekstfelt, andre er for eksempel navn på en metode som skal kalles når en knapp blir trykket på.
- Den enkleste måten å lage en slik fxml-fil er å bruke SceneBuilder. Wikien har en oppskrift på hvordan dette installeres.
