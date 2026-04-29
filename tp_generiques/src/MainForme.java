import java.util.ArrayList;
import java.util.List;

public class MainForme {
    public static void main(String[] args) {

        List<Cercle> cercles = new ArrayList<>();
        cercles.add(new Cercle(3));
        cercles.add(new Cercle(5));

        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(4, 6));
        rectangles.add(new Rectangle(2, 9));

        // sommeAires accepte List<Cercle> grâce à "? extends Forme"
        System.out.println("=== Cercles ===");
        FormeUtils.afficher(cercles);
        System.out.printf("Somme des aires : %.2f%n%n", FormeUtils.sommeAires(cercles));

        System.out.println("=== Rectangles ===");
        FormeUtils.afficher(rectangles);
        System.out.printf("Somme des aires : %.2f%n%n", FormeUtils.sommeAires(rectangles));

        // transfert : List<Cercle> → List<Forme>  (PECS)
        List<Forme> toutes = new ArrayList<>();
        FormeUtils.transferer(cercles, toutes);
        FormeUtils.transferer(rectangles, toutes);

        System.out.println("=== Toutes les formes (après transfert) ===");
        FormeUtils.afficher(toutes);
        System.out.printf("Somme totale des aires : %.2f%n", FormeUtils.sommeAires(toutes));

    }
}