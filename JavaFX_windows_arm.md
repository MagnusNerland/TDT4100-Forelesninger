# Hvordan jeg fikk kjørt JavaFX på en Windows 11 mwed arm-prosessor

Løsningen er å installere ting for en x64-prosessor selv om du kjører på en aarm64-prosessor. Windows emulerer ting.

- Merk at **løsningen vil kjøre JavaFX gjennom maven** - ikke gjennom trykking på en run-knapp.
- Derfor må du også ha maven installert, selvfølgelig.
- Du må også *fjerne module-info.java*.

## Installerte basisting

Du må ha følgende ting installert for at ting skal virke:

- Editor: *VS Code*
- Java utviklingsomgivelse: En JDK fra *Adoptium*
- En javaprosjekthåndterer: *maven*
- Noe for å hente ned prosjektet: *git* 

### VS Code og git

Jeg brukte *winget* i terminalvindu, men du kan jo installere på en annen måte også.

- `winget install Microsoft.VisualStudioCode`
- `winget install Git.Git`

### Maven

Selv om installasjon av maven står som valgfritt [på wikien](https://www.ntnu.no/wiki/spaces/tdt4100/pages/234489366/Installasjon+av+VS+Code+og+Java+Development+Kit) så er den **ikke** valgfri for denne løsningen!

- Du gå til [nettsiden](https://maven.apache.org/download.cgi) og hente ned **Binary zip archive** (for tiden [denne](https://dlcdn.apache.org/maven/maven-3/3.9.14/binaries/apache-maven-3.9.14-bin.zip))

- Åpne denne zipfilen
- Kopier innholdet til `C:\Programfiler` (`C:\Program Files`)
  - Merk at det helt sikkert går bra å installere det en annen plass, men da må du jo endre sakene under tilsvarende.

Så må du fortelle Windows at når du åpner et nytt terminalvindu så vil den finne det du har installert:
- [Wikien](https://www.ntnu.no/wiki/spaces/tdt4100/pages/234489366/Installasjon+av+VS+Code+og+Java+Development+Kit#InstallasjonavVSCodeogJavaDevelopmentKit-InstallereMaven(valgfritt)) har bilder og greier, så følg gjerne den. Men les siste punkt!
- Åpne Windows sin `Rediger systemmiljøvariabler`
  - Trykk inn windows-tasten og skriv 'systemmilj' - og velg det som dukker opp 
- Setter `MAVEN_HOME` til `C:\Program Files\apache-maven-3.9.14`
- Setter `M2_HOME` til `C:\Program Files\apache-maven-3.9.14`
- Legger til i `PATH`: `C:\Program Files\apache-maven-3.9.14\bin\`
- **Avslutter hele systemvariabelgreia - det må til for å lagre - dette rotet jeg lenge med!**

Hvis du avslutter alle Windows-vinduer som har med oppsett å gjøre, åpner et terminalvindu (`cmd` eller `powershell`) og kommandoen `mvn` faktisk gjør noe, da har du installert det korrekt.

### JDK

Vi må jo ha en versjon av Java Development Kit for å kunne utvikle Java-kode, og vi har landet på [Adoptium](https://adoptium.net/temurin/releases). Du kan sikkert bruke andre, men denne virker. Det er noen viktige ting her:

- Du skal hente ned en **JDK** - ikke JRE
- Den skal være til Windows - **x64**.
- Hent ned filen som slutter på **.msi** 
  - Denne er en installasjonsfil. 
  - Zipfil vil medføre litt mer manuell flikking.
- Jeg hentet ned `OpenJDK25U-jdk_x64_windows_hotspot_25.0.2_10.msi`
- Kjør denne!
  - Når du får opp en installasjonsveileder, velg `Set or override JAVA_HOME variable` (den er ikke markert, jeg valgte `Entire feature will be installed on local hard drive` og bare for min bruker)

## Flikking på VS Code

Her forutsetter jeg at du har åpnet et terminalvindu, cd-et og mkdir-et deg til en passende mappe, og så kjørt
`> git clone git@git.ntnu.no:tdt4100/prosjekt-base.git` og så ta en cd inn i den mappen som lages.

- Åpne VS Code (i terminalvinduet kan du kjøre `code .` i mappen du ønsker å åpne, men uansett)
- Åpne prosjektmappen i VS Code. Hvis 
- Hvis det er første gang VS Code møter et java-prosjekt, tillat installasjon av `Extension Pack for Java`.

### En viktig endring du må gjøre for at DU skal få ting til å virke

Du må **fjerne en fil**, `src/main/java/module-info.java`. Vi kjører ikke ting på akkurat samme måte lenger. Du vil ikke være i stand til å kjøre JavaFX-apper ved å trykke på ´run´inni klassen, men du må kjøre det fra terminalvinduet.

- Åpne et terminalvindu i VS Code
- skriv `mvn clean compile``. Da bør den hente ned en drøss med ting som den trenger i fra nettet.
- Skriv kommandoen `mvn javafx:run`` Da BØR det dukket opp et javafx-vindu!
- Maven (som mvn-kommandoen er) leser filen `pom.xml` og leter seg frem til hovedklassen i maven-prosjektet, det er denne linjen: `<mainClass>exampleproject.ExampleProjectApp</mainClass>`
- Du må endre ting til ditt prosjekt, så denne linjen i stedet peker til *din* hovedklasse.

### ...men jeg vil kjøre på en annen måte enn via terminalvinduet

Det GÅR an. Du kan ikke endre hva 'run' gjør veldig lett, men du kan lage en kommando som gjør det. Og så binde kommandoen til en snarvei. Men dette er litt mer hackete, og er absolutt ikke nødvendig.

- Legg til følgende i pom.xml, sammen med andre plugins:

```xml
<plugin>
    <groupId>org.codehaus.mojo</groupId>
    <artifactId>exec-maven-plugin</artifactId>
    <version>3.1.0</version>
</plugin>
```

Deretter lager du dette i filen `.vscode/tasks.json` (i prosjektmappen):

```json
{
    "version": "2.0.0",
    "tasks": [
        {
            "label": "Run JavaFX App",
            "type": "shell",
            "command": "mvn",
            "args": ["javafx:run"],
            "group": {
                "kind": "build",
                "isDefault": false
            },
            "problemMatcher": [],
            "presentation": {
                "reveal": "always",
                "panel": "new"
            }
        }
    ]
}
```

Sikkert greit å kjøre en `Ctrl-Shift-P` - `reload window` nå. Nå skal det være mulig å trykke `ctrl-shift-p`- `tasks`- som vil peke på `Tasks: Run task`- trykke på den og så trykke på `Run JavaFX App`. Men spør du meg så er det ikke fryktelig mye tid å spare på å gjøre det. Det går helt fint å kjøre en kommando fra terminalvinduet!