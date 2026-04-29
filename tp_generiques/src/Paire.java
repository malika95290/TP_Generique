public class Paire<A, B> {
    private A premier;
    private B second;

    // Constructeur
    public Paire(A premier, B second) {
        this.premier = premier;
        this.second = second;
    }

    // Getters
    public A getPremier() {
        return premier;
    }

    public B getSecond() {
        return second;
    }

    // méthode toString retournant "(premier, second)"
    @Override
    public String toString() {
        return "(" + premier +
                ", " + second +
                ") ";
    }

    // Méthode static générique
    public static <A, B> Paire<B, A> inverser(Paire<A, B> p) {
        // Retourne une nouvelle Paire avec premier et second échangés
        return new Paire<B, A>(p.getSecond(), p.getPremier());
    }

}
