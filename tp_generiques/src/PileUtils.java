public class PileUtils {
    /**
     * Retourne une nouvelle pile qui est l'inversion de la pile donnée.
     * La pile d'origine ne doit PAS être modifiée.
     */
    public static <T> Pile<T> inverser(Pile<T> source) {
        Pile<T> temp1 = new Pile<>();
        Pile<T> temp2 = new Pile<>();
        Pile<T> result = new Pile<>();

        // Étape 1 : source → temp1  (temp1 = inverse de source, source vidée)
        while (!source.estVide()) {
            temp1.empiler(source.depiler());
        }

        // Étape 2 : temp1 → source ET temp2  (source restaurée, temp2 = ordre original)
        while (!temp1.estVide()) {
            T elem = temp1.depiler();
            source.empiler(elem);
            temp2.empiler(elem);
        }

        // Étape 3 : temp2 → result  (result = inverse de source)
        while (!temp2.estVide()) {
            result.empiler(temp2.depiler());
        }

        return result;
    }
}
