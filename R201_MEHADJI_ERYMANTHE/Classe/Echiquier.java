public class Echiquier {
    private Piece[][] plateau;

    public Echiquier() {
        plateau = new Piece[8][8];
        placerPieces();
    }

    private void placerPieces() {

        for (int i = 0; i < 8; i++) {
            plateau[1][i] = new Pion(false, new Case(1, i));
            plateau[6][i] = new Pion(true, new Case(6, i));
        }

        plateau[0][1] = new Cavalier(false, new Case(0, 1));
        plateau[0][6] = new Cavalier(false, new Case(0, 6));
        plateau[7][1] = new Cavalier(true, new Case(7, 1));
        plateau[7][6] = new Cavalier(true, new Case(7, 6));
        plateau[0][2] = new Fou(false, new Case(0, 2));
        plateau[0][5] = new Fou(false, new Case(0, 5));
        plateau[7][2] = new Fou(true, new Case(7, 2));
        plateau[7][5] = new Fou(true, new Case(7, 5));
        plateau[0][0] = new Tour(false, new Case(0, 0));
        plateau[0][7] = new Tour(false, new Case(0, 7));
        plateau[7][0] = new Tour(true, new Case(7, 0));
        plateau[7][7] = new Tour(true, new Case(7, 7));
        plateau[0][3] = new Dame(false, new Case(0, 3));
        plateau[7][3] = new Dame(true, new Case(7, 3));
        plateau[0][4] = new Roi(false, new Case(0, 4));
        plateau[7][4] = new Roi(true, new Case(7, 4));
    }    

    public Piece getPiece(int ligne, int colonne) {
        return plateau[ligne][colonne];
    }

    public void setPiece(int ligne, int colonne, Piece piece) {
        plateau[ligne][colonne] = piece;
    }



    public void afficher() {
        System.out.println("    A   B   C   D   E   F   G   H");
        System.out.println("  ---------------------------------");
        for (int i = 0; i < 8; i++) {
            System.out.print((8 - i) + " |");
            for (int j = 0; j < 8; j++) {
                Piece piece = plateau[i][j];
                String affichage;
                if (piece != null) {
                    affichage = String.format("%-2s", piece.toString());
                } else {
                    affichage = "  ";
                }
                System.out.print(String.format(" %-2s|", affichage));
            }
            System.out.println((8 - i) + "");
            System.out.println("  ---------------------------------");
        }
        System.out.println("    A   B   C   D   E   F   G   H");
    }
}