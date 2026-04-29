public class MainPaire {
    public static void main(String[] args) {
        // Création d'une paire puis affichage
        Paire<String, Integer> paire = new Paire<>("Alice", 42);
        System.out.println(paire);

        // Appelle de la méthode inverser et affichage du résultat
        Paire<Integer, String> paireInversee = Paire.inverser(paire);
        System.out.println(paireInversee);

        // Affichage du type de chaque valeur
        Paire<Double, Boolean> paire2 = new Paire<>(3.14, true);
        System.out.println(paire2 + paire2.getPremier().getClass().getSimpleName() + " - " + paire2.getSecond().getClass().getSimpleName());
    }
}