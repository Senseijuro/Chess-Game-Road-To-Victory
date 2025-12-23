public class Tour extends Piece {

    public Tour(boolean estBlanc, Case position) {
        super(estBlanc, position);
    }

    public boolean deplacement(Case destination) {
        Case position = getPosition();
        int lig = position.getLigne();
        int col = position.getColonne();
        int ligCible = destination.getLigne();
        int colonneVise = destination.getColonne();

        if ((lig == ligCible && col != colonneVise) || (col == colonneVise && lig != ligCible)) {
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
        return "T" + couleur;
    }
}
