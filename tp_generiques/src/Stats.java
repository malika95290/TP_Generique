import java.util.List;

public class Stats<T extends Number> {

    private final List<T> valeurs;

    public Stats(List<T> valeurs) {
        if (valeurs == null || valeurs.isEmpty())
            throw new IllegalArgumentException("La liste ne peut pas être vide");
        this.valeurs = valeurs;
    }

    // 3.2 — méthode statique bornée
    /**
     * Retourne la somme de tous les éléments d'une liste de nombres.
     * T extends Number garantit l'accès à doubleValue().
     */
    public static <T extends Number> double somme(List<T> liste) {
        double total = 0.0;
        for (T n : liste) {
            total += n.doubleValue();
        }
        return total;
    }

    // 3.1 — méthodes d'instance

    public double moyenne() {
        return somme(valeurs) / valeurs.size();
    }

    public T min() {
        T minimum = valeurs.get(0);
        for (T n : valeurs) {
            if (n.doubleValue() < minimum.doubleValue()) {
                minimum = n;
            }
        }
        return minimum;
    }

    public T max() {
        T maximum = valeurs.get(0);
        for (T n : valeurs) {
            if (n.doubleValue() > maximum.doubleValue()) {
                maximum = n;
            }
        }
        return maximum;
    }

    public double ecartType() {
        double moy = moyenne();
        double sommeCarre = 0.0;
        for (T n : valeurs) {
            double diff = n.doubleValue() - moy;
            sommeCarre += diff * diff;
        }
        return Math.sqrt(sommeCarre / valeurs.size());
    }
}