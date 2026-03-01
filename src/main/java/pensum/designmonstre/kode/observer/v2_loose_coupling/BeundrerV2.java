package pensum.designmonstre.kode.observer.v2_loose_coupling;
import pensum.designmonstre.kode.observer.Color;

/**
 * Versjon 2: Beundrer som er løsere koblet til Idol.
 *
 * Beundrer kopierer hårfargen til Idol når den får beskjed om endring.
 * Samme implementasjon som i v1, men Idol kan nå sette Beundrer utenfra.
 */
public class BeundrerV2 {
    private Color hairColor;

    public BeundrerV2() {}

    public Color getHairColor() {
        return hairColor;
    }

    public void setHairColor(Color hairColor) {
        this.hairColor = hairColor;
    }

    /**
     * Kalles av Idol når hårfargen endres.
     */
    public void hairColorChanged(Color newHairColor) {
        setHairColor(newHairColor);
        System.out.println("Beundrer har nå " + hairColor + " hår!");
    }
}
