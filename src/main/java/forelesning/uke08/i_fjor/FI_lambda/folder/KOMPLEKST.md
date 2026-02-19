# Dette er et ganske så komplekst eksempel
I fjor gikk vi igjennom dette eksempelet i uke 6, og så ble det utvidet rundt uke 8. Lysarkene som ligger [her](TDT4100%20-%20uke6%20-%20foldere%20og%20filer.pdf) forklarer strukturene til uke 6, koden her er det som ble ferdig i uke 8. For de av dere som vil myse på mer komplekse problemstillinger er det absolutt noe å tenke på.

Vi har to klasser:
- [Folder](./Folder.java)
- [Fil](./File.java)

En folder kan inneholder flere foldere og filer. Dette gjør at man kan bygge opp en mappestruktur, som vist i Folder sin main-metode.

Hva ved dette eksempelet dekkes av uke 8?
- Folder ble utvidet med metoder for å sende inn Predicate som filter til `findAllFiles`. 
    - Denne metoden finnes i to varianter
        - 1: kun filter inn: vil bare filtrere og returnere sitt eget innhold, men ikke rekursivt. Oppretter en ny arraylist of kaller den andre. 
        - 2: filter og en liste inn: Denne brukes for å søke i en mappe og alle dens undermapper etter filer som testes mot predikatet. Vi må ha noe vi kan lagre funnene underveis i, som vi så kan få tilbake på slutten, med alt innhold. Vi utnytter at ArrayList er mutable,derfor vil metode 1 etter at metode 2 er ferdig være oppdatert.
    - Det finnes også en metode findAllFolders() som er implementert i bare versjon 2.
- Folder implementerer `Iterable<Folder>` som gjør at man rekursivt kan gå igjennom alle undermapper av mappen den brukes på. Sånn for å vise prinsippet.
- 
