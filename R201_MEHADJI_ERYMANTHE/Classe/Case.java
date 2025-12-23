public class Case {
    private int ligne;
    private int colonne;

    public Case(int lig, int col) {
        ligne = lig;
        colonne = col;
    }

    public int getLigne() {
        return ligne;
    }

    public int getColonne() {
        return colonne;
    }

    public void setLigne(int l) {
        ligne = l;
    }

    public void setColonne(int c) {
        colonne = c;
    }
}
