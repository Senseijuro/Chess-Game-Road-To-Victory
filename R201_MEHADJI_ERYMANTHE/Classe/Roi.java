public class Roi extends Piece {

    public Roi(boolean estBlanc, Case position) {
        super(estBlanc, position);
    }

    public boolean deplacement(Case destination) {
        Case position = getPosition();
        int lig = position.getLigne();
        int col = position.getColonne();
        int ligCible = destination.getLigne();
        int colCible = destination.getColonne();

        int ecartLigne = ligCible - lig;
        if (ecartLigne < 0) ecartLigne = -ecartLigne;

        int ecartColonne = colCible - col;
        if (ecartColonne < 0) ecartColonne = -ecartColonne;

        if ((ecartLigne <= 1) && (ecartColonne <= 1) && !(lig == ligCible && col == colCible)) {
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
        return "R" + couleur;
    }
}
