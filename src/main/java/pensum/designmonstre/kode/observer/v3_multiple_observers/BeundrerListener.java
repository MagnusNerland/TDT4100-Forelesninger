package pensum.designmonstre.kode.observer.v3_multiple_observers;
import pensum.designmonstre.kode.observer.Color;

/**
 * Interface for beundrere som ønsker å bli varslet om endringer i Idol.
 *
 * Dette interfacet gir løs kobling - Idol trenger ikke å vite
 * noe om konkrete implementasjoner av beundrere.
 */
public interface BeundrerListener {
    /**
     * Kalles når Idols hårfarge endres.
     * @param newHairColor Den nye hårfargen
     */
    void hairColorChanged(Color newHairColor);
}
