import java.util.List;

public class FormeUtils {

    // Calcule la somme des aires de toutes les formes de la liste.

    public static double sommeAires(List<? extends Forme> formes) {
        double total = 0.0;
        for (Forme f : formes) {       // lecture seule : chaque élément est vu comme Forme
            total += f.aire();
        }
        return total;
    }

    //Transfère tous les éléments de source vers destination.

    public static <T> void transferer(List<? extends T> source, List<? super T> destination) {
        for (T element : source) {
            destination.add(element);  // écriture autorisée sur Consumer (? super T)
        }
    }

    // Affiche chaque forme et son aire.

    public static void afficher(List<? extends Forme> formes) {
        for (Forme f : formes) {
            System.out.println("  " + f);
        }
    }
}