public class Pion extends Piece {

    public Pion(boolean estBlanc, Case position) {
        super(estBlanc, position);
    }

    public boolean deplacement(Case destination) {
        Case position = getPosition();
        int lig = position.getLigne();
        int col = position.getColonne();

        int ligCible = destination.getLigne();
        int colCible = destination.getColonne();

        int mouvement;
        if (estBlanc()) {
            mouvement = -1;
        } else {
            mouvement = 1;
        }

        if (col == colCible && ligCible == lig + mouvement) {
            return true;
        }

        if (col == colCible) {
            if (estBlanc() && lig == 6 && ligCible == 4) {
                return true;
            }
            if (!estBlanc() && lig == 1 && ligCible == 3) {
                return true;
            }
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
        return "P" + couleur;
    }
} 
