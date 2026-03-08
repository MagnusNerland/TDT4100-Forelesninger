[Forside](../index.md) / [Pensum](index.md)

# Innkapsling

*Innkapsling er en programmeringsteknikk som har som formål å hindre direkte tilgang til tilstanden til et objekt fra objekter av andre klasser.*

**Innhold:**
* [Motivasjon](#motivasjon)
* [Eksempel](#eksempel)
* [Synlighetsmodifikatorer](#synlighetsmodifikatorer)
  * [Synlighetsmodifikatorer i diagrammer](#synlighetsmodifikatorer-i-diagrammer)
* [Oppsummering](#oppsummering)

## Motivasjon
Motivasjonen for innkapsling er todelt:
1. Det er viktig å sikre at [tilstanden til alle objektene er gyldig](gyldig_tilstand.md). Dette gjøres best ved at alle endringer av tilstanden skjer ved å kalle objektets metoder, heller enn å endre på attributtene direkte. På denne måten slipper andre objekter å kjenne til alle reglene for gyldighet og konsistens, og koden blir mer robust ved at all logikk om attributter og regler samles i én klasse.
2. Det er viktig at koden for en klasse ikke er avhengig av detaljer i en annen, f.eks. eksakt hvilke attributter og datatyper som brukes for å representere data, fordi dette gjør det lettere å endre koden i etterkant.

## Eksempel

Ta som eksempel representasjon av fornavn og etternavn i et `Person`-objekt. Dette kan gjøres med ett String-attributt, med fornavn og etternavn skilt med mellomrom, eller to separate String-attributter, ett for fornavn og ett for etternavn. Uansett hvilken konkret representasjon som velges, så handler det logisk sett om å håndtere to (uavhengige) verdier og det er ingen grunn til at detaljer om hvordan representasjonen gjøres skal være kjent for andre klasser. Klassen definerer derfor operasjoner for både å lese og endre disse to verdiene, som lar seg implementere av begge løsningsalternativene. Hvilket alternativ man faktisk velger er en detalj som andre klasser ikke behøver bry seg om. Dette er illustrert i følgende figur:

![Person varianter](figurer/innkapsling/person-varianter.png)

Innkapslingen av fornavn- og etternavn-verdiene er representert ved den første klassen, mens de to andre klassene er alternative implementasjoner som støtter denne innkapslingen. Andre klasser bruker bare operasjonene og trenger ikke bry seg om eller gjøre seg avhengig av hvilket alternativ som er valgt. En kan dermed bytte mellom implementasjonsalternativ 1 og 2 uten at andre klasser blir påvirket.

Her er koden for de to alternative implementasjonene av Person, navngitt som `Person1` og `Person2`, for å gjøre det enklere å importere dem. `Person1` har to String-felt, en for fornavn og en for etternavn, mens `Person2` har ett String-felt for fullt navn. Begge implementerer som sagt de samme metodene og kan i praksis erstatte hverandre (bortsett fra konstruktørene).

<table style="width:100%;" markdown="1">
<tr>
<th style="width:50%;"> Alternativ 1 </th> 
<th style="width:50%;"> Alternativ 2 </th>
</tr>
<tr>
<td style="width:50%; vertical-align:top;" markdown="1">

```java
package encapsulation;

public class Person1 {

    private String givenName;
    private String familyName;

    public Person1(String givenName, String familyName) {
        this.givenName = givenName;
        this.familyName = familyName;
    }

    public String getGivenName() {
        return this.givenName;
    }
    public void setGivenName(String givenName) {
        this.givenName = givenName;
    }
    
    public String getFamilyName() {
        return this.familyName;
    }
    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }
    
    public String getFullName() {
        return this.givenName + " " + this.familyName;
    }
    public void setFullName(String fullName) {
        int pos = fullName.indexOf(' ');
        this.givenName = fullName.substring(0, pos);
        this.familyName = fullName.substring(pos + 1);
    }
}
```
</td>
<td style="width:50%; vertical-align:top;" markdown="1">

```java
package encapsulation;

public class Person2 {

    private String fullName;

    public Person2(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return this.fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public String getGivenName() {
        return this.fullName.substring(0, this.fullName.indexOf(' '));
    }
    public void setGivenName(String givenName) {
        this.fullName = givenName + " " + getFamilyName();
    }
    
    public String getFamilyName() {
        return this.fullName.substring(this.fullName.indexOf(' ') + 1);
    }
    public void setFamilyName(String familyName) {
        this.fullName = getGivenName() + " " + familyName;
    }
}
```
</td>
</tr>
</table>

## Synlighetsmodifikatorer
Gitt at man ønsker å endre navnet til en person i eksempelet over. Hvordan skal man håndheve at navnendring skjer på en sikker og indirekte måte via metoder framfor å gi direkte tilgang til attributter og dermed lekke detaljer om implementasjonsteknikken til andre klasser?

Mange objektorienterte språk tilbyr *synlighetsmodifikatorer* for å deklarere hvor i koden operasjoner og attributter skal være tilgjengelige. I Java har vi følgende synlighetsmodifikatorer `public`, `protected`, `private` og såkalt *package-private*. Den sistnevnte er standard modifikatoren som brukes dersom du ikke oppgir en eksplisitt synlighetsmodifikator.

Denne tabellen viser hvor i koden en metode/attributt er tilgjengelig for de forskjellige synlighetsmodifikatorene:

| Modifikator                 | Samme klasse  | Samme pakke | Subklasse | Overalt |
| --------------------------- | ----------    | ------------ | -------------------- | -------- |
| `public`                    | ✅            | ✅            | ✅                    | ✅        |
| `protected`                 | ✅          | ✅            | ✅                    | ❌        |
| standard (*package-private*)  | ✅          | ✅            | ❌                    | ❌        |
| `private`                   | ✅          | ❌            | ❌                    | ❌        |

Det er opp til programmereren å tenke gjennom hvilke modifikatorer som skal brukes hvor, men en god grunnregel er at alle attributter er `private`, mens utvalgte metoder, de som er en del av innkapslingen, er `public`. `protected` brukes i sammenheng med [arv](https://www.ntnu.no/wiki/spaces/tdt4100/pages/65936876/Arv). Standardsynlighet, altså *package-private*, er ikke så relevant i TDT4100 da vi stortsett jobber i samme pakke.


Alternativ 1 fra Person-eksempelet over vil kodes som følger:
```java
class Person {
	// private fields
	private String givenName;
	private String familyName;
	// public methods
	public String getGivenName() { ... }
	public void setGivenName(String givenName) { ... }
	public String getFamilyName() { ... }
	public void setFamilyName(String familyName) { ... }
}
```

### Synlighetsmodifikatorer i diagrammer
For å gjøre innkapslingen tydelig kan man angi synligheten til metoder og attributter i diagrammer. Under vises hvordan diagrammet ville sett ut for alternativ 1 i Person-eksempelet. 
* `public` angis med enten <span style="color:green">grønn farge</span> eller +
* `protected` angis med enten <span style="color:orange">gul farge</span> eller #
* `private`angis med enten <span style="color:red">rød farge</span> eller -

![Synlighetsmodifikator med grønn og rød farge](figurer/innkapsling/synlighetsmodifikatorer_1.png)
![Synlighetsmodifikator med + og -](figurer/innkapsling/synlighetsmodifikatorer_2.png)

## Oppsummering
* Endringer i tilstand bør alltid skje gjennom metoder for å sikre gyldighet og konsistens.
* Innkapsling reduserer avhengigheter mellom klasser ved å skjule spesifikke implementasjonsdetaljer.
* Synlighetsmodifikatorer brukes for å kontrollere tilgang til attributter og metoder.
* En vanlig praksis er å gjøre attributter `private` og eksponere nødvendige metoder som `public`.