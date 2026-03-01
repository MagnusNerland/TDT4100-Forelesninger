package pensum.designmonstre.kode.observer.v3_multiple_observers;
import pensum.designmonstre.kode.observer.Color;

/**
 * En superfan som følger med på alt Idol gjør.
 * Implementerer BeundrerListener for å motta varsler.
 */
public class SuperFan implements BeundrerListener {
    private String name;
    private Color hairColor;

    public SuperFan(String name) {
        this.name = name;
    }

    @Override
    public void hairColorChanged(Color newHairColor) {
        this.hairColor = newHairColor;
        System.out.println(name + " (SuperFan): " + "Jeg må også ha " + hairColor + " hår! *farger håret*");
    }
}
