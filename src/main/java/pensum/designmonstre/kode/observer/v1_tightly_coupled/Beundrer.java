package pensum.designmonstre.kode.observer.v1_tightly_coupled;

import pensum.designmonstre.kode.observer.Color;

/**
 * Versjon 1: Beundrer som er sterkt koblet til Idol.
 *
 * Beundrer kopierer hårfargen til Idol når den får beskjed om endring.
 */

public class Beundrer {
    private Color hairColor;

    public Beundrer() {}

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
