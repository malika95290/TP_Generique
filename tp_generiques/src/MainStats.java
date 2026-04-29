import java.util.List;

public class MainStats {
    public static void main(String[] args) {

        // --- Test avec Integer ---
        List<Integer> entiers = List.of(4, 8, 15, 16, 23, 42);
        Stats<Integer> statsInt = new Stats<>(entiers);

        System.out.println("=== Stats<Integer> ===");
        System.out.println("Valeurs   : " + entiers);
        System.out.printf("Somme     : %.1f%n", Stats.somme(entiers));
        System.out.printf("Moyenne   : %.2f%n", statsInt.moyenne());
        System.out.println("Min       : " + statsInt.min());
        System.out.println("Max       : " + statsInt.max());
        System.out.printf("Écart-type: %.4f%n", statsInt.ecartType());

        System.out.println();

        // --- Test avec Double ---
        List<Double> doubles = List.of(1.5, 2.5, 3.5, 4.5);
        Stats<Double> statsDouble = new Stats<>(doubles);

        System.out.println("=== Stats<Double> ===");
        System.out.println("Valeurs   : " + doubles);
        System.out.printf("Somme     : %.1f%n", Stats.somme(doubles));
        System.out.printf("Moyenne   : %.2f%n", statsDouble.moyenne());
        System.out.println("Min       : " + statsDouble.min());
        System.out.println("Max       : " + statsDouble.max());
        System.out.printf("Écart-type: %.4f%n", statsDouble.ecartType());

    }
}