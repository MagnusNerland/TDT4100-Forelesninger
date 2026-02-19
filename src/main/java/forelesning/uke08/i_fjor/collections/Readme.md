# Hva skjer her
Vel - det har jeg skrevet i javafilen!

Poenget med denne filen er å understreke at hva som står på *venstre* side av |`=` i `Collection<String> liste = new ArrayList<>();` er en kontrakt som sier hvilke metoder vi ønsker å benytte, mens det som står på *høyre* side er hvilken klasse vi bruker til å oppfylle det. I eksempelet over må altså klassen *ArrayList* implementere interfacet *Collection*. Selv om ArrayList kan mer enn dette er det kun disse metodene vi har tilgang til!