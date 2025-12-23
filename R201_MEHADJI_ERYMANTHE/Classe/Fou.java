public class Fou extends Piece {

    public Fou(boolean estBlanc, Case position) {
        super(estBlanc, position);
    }

    public boolean deplacement(Case destination) {
        Case position = getPosition();
        int lig = position.getLigne();
        int col = position.getColonne();
        int ligCible = destination.getLigne();
        int colCible = destination.getColonne();

        int ecartLigne = Math.abs(ligCible - lig);
        int ecartColonne = Math.abs(colCible - col);

        if (ecartLigne == ecartColonne && ecartLigne != 0) {
            return true;
        }

        return false;
    }

    public String toString() {
        String couleur;
        if (estBlanc()) {
            couleur = "B";
        } else {
            couleur = "N";
        }
        return "F" + couleur;
    }
}
