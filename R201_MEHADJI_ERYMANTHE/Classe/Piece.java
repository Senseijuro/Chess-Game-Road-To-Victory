public abstract class Piece {
    private boolean estBlanc;
    private Case position;

    public Piece(boolean estBlanc, Case position) {
        this.estBlanc = estBlanc;
        this.position = position;
    }

    public boolean estBlanc() {
        return estBlanc;
    }

    public Case getPosition() {
        return position;
    }

    public void setPosition(Case position) {
        this.position = position;
    }

    public abstract boolean deplacement(Case destination);

    public String toString() {
        char lettre = 'P';
        String couleur;
        if (estBlanc) {
            couleur = "B";
        } else {
            couleur = "N";
        }
        return lettre + couleur;
    }
}




