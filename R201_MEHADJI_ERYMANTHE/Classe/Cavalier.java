public class Cavalier extends Piece {

    public Cavalier(boolean estBlanc, Case position) {
        super(estBlanc, position);
    }

    public boolean deplacement(Case destination) {
        Case position = getPosition();
        int lig = position.getLigne();
        int col = position.getColonne();
        int ligCible = destination.getLigne();
        int colCible = destination.getColonne();

        int dLigne = Math.abs(ligCible - lig);
        int dCol = Math.abs(colCible - col);

        if ((dLigne == 2 && dCol == 1) || (dLigne == 1 && dCol == 2)) {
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
        return "C" + couleur;
    }
}
