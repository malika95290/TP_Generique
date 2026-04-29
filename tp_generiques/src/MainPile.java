public class MainPile {
    public static void main(String[] args) {
        // Création et remplissage de la pile
        Pile<Integer> pile = new Pile<>();
        pile.empiler(1);
        pile.empiler(2);
        pile.empiler(3);
        pile.empiler(4);
        pile.empiler(55);

        // 6. Affichage de la pile
        System.out.println("Pile : " + pile);

        // 7. Dépilage du sommet
        int sommetRetire = pile.depiler();
        System.out.println("Valeur retirée : " + sommetRetire);
        System.out.println("Pile après dépilage : " + pile);

        // Affichage de la pile inversée (source non modifiée)
        Pile<Integer> pileInversee = PileUtils.inverser(pile);
        System.out.println("Pile inversée : " + pileInversee);
        System.out.println("Pile originale (inchangée) : " + pile);
    }
}