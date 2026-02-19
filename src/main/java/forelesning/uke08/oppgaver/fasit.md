[Forside](../../../index.md) / [Forelesninger](../../index.md) / [Uke 8](../index.md) / [Forberedelse](../forberedelse.md) / [Oppgaver](oppgaver.md)

# Fasit (Uke 8) 
**Tema:** Funksjonelle grensesnitt, lambda, `Iterator` og `Iterable`

## Fasit – Oppgave 1: Funksjonelle grensesnitt 

1. Riktig svar: **B) `Predicate<Student>`**  
   Begrunnelse: `Predicate<T>` er laget for tester som returnerer `boolean`.

2. Riktig svar: **A) `Function<Student, String>`**  
   Begrunnelse: `Function<T, R>` transformerer fra `T` til `R`.

3. Riktig svar: **B) `Supplier<Integer>`**  
   Begrunnelse: `Supplier<T>` leverer en verdi uten input.



## Fasit – Oppgave 2: Lambda og metodereferanser 

1. Riktig svar: **B) Lambda blir en instans av et funksjonelt interface (et objekt)**  
   Begrunnelse: I Java er lambda “syntaks-sukker” for å lage et objekt som implementerer ett funksjonelt interface.

2. Riktig svar: **A) `String::toUpperCase`**  
   Begrunnelse: Dette matcher signaturen `String -> String`.

3. Riktig svar: **C) `ArrayList::new`**  
   Begrunnelse: `::new` viser til konstruktøren og tilsvarer “lag en ny instans”.

