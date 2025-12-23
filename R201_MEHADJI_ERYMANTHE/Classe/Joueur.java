public class Joueur {
    private String nom;
    private boolean estBlanc;

    public Joueur(String nom, boolean b) {
        this.nom = nom;
        this.estBlanc = b;
    }

    public String getNom() {
        return nom;
    }

    public boolean estBlanc() {
        return estBlanc;
    }
}
