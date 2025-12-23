public class Dame extends Piece {

    public Dame(boolean estBlanc, Case position) {
        super(estBlanc, position);
    }

    public boolean deplacement(Case destination) {
    return mouvementTour(destination) || mouvementFou(destination);
    }   


   public boolean mouvementTour(Case destination) {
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
  

    public boolean mouvementFou (Case destination) {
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
        return "D" + couleur;
    }
}
