# Ikke pensum

Det er ikke pensum å klare å lage dette, det er kun for å vise hvordan designmønsteret fungerer i mer reell produksjonskode. Selve koblingen mot hendelser skjer på en annen måte enn vi bruker i dette faget.

Jeg innser nå at class-filer blir stoppet fra å legges inn på git, så vil heller referere til den delen av koden som er spennende:

```java
<...>
@SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onEntityDeath(LivingDeathEvent event) {
      Entity entity = event.getEntity();
      if (isEntityProtected(entity)) {
         event.setCanceled(true);
         LivingEntity livingEntity = (LivingEntity)entity;
         livingEntity.m_21153_(livingEntity.m_21233_());
         if (entity instanceof Player && !entity.m_9236_().m_5776_()) {
            ((Player)entity).m_5661_(Component.m_237113_("You cannot die!"), true);
         }
      }
<...>
```

## De viktige elementene er

- Man forteller her at man ønsker å abonnere på hendelsen LivingDeathEvent ved å implementere en metode som tar inn denne hendelsen, og før dette skriver man @SubscribeEvent. Dette er som sagt ikke pensum, men man kan tenke på dette som at man man legger seg til på en liste over lyttere, og sier at 'dersom noe er i ferd med å dø, kall metoden onEntityDeath i meg er du snill'.
- Så har koden en sjekk på om man har satt på at man ikke skal dø, ved å sjekke `isEntityProtected(entity)`.
- Hvis den har det, da kansellerer man rett og slett at man dør, ved å kalle `event.setCanceled(true)`!

Som du ser kan man bruke løsninger lik observatør-observert til å gjøre ganske mye.

## Hvor fant jeg denne koden, da

Nok en gang lite pensum-relevant, men jeg er sikker på at én (kanskje to!) liker det. Jeg hentet ned jar-filen fra [You can't dead !](https://www.curseforge.com/minecraft/mc-mods/you-can-not-dead) på CurseForge, og åpnet den. Der var det noen class-filer. Hvis du åpner en class-fil i VS Code vil du kunne lese den akkurat som om den var en .java-fil!
