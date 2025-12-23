import java.util.Scanner;

public class Partie {
    private Echiquier echiquier;
    private Joueur joueurBlanc;
    private Joueur joueurNoir;
    private boolean tourBlanc;
    private Scanner scanner;

    public Partie(Joueur joueurBlanc, Joueur joueurNoir) {
        this.echiquier = new Echiquier();
        this.joueurBlanc = joueurBlanc;
        this.joueurNoir = joueurNoir;
        this.tourBlanc = true;
        this.scanner = new Scanner(System.in);
    }

    public void demarrer() {
        boolean fin = false;

        while (fin == false) {
            echiquier.afficher();
            Joueur joueurActuel;
            if (tourBlanc == true) {
                joueurActuel = joueurBlanc;
            } else {
                joueurActuel = joueurNoir;
            }

            System.out.println(" " + joueurActuel.getNom() + " c’est à toi de jouer ! Le destin de ton royaume repose entre tes mains.");

            System.out.print(" Inscris ta stratégie royale (ex: e2 e4) : ");
            
            String from = scanner.next();
            String to = scanner.next();

            Case depart = convertir(from);
            Case arrivee = convertir(to);
            Piece piece = echiquier.getPiece(depart.getLigne(), depart.getColonne());
            if (arrivee.getLigne() < 0 || arrivee.getLigne() > 7 || arrivee.getColonne() < 0 || arrivee.getColonne() > 7 ||
    depart.getLigne() < 0 || depart.getLigne() > 7 || depart.getColonne() < 0 || depart.getColonne() > 7) {
    System.out.println("Ce coup est invalide : il sort du champ de bataille !");
    continue;
}



            if (piece == null) {
                System.out.println(" Aucune présence sur cette case... Le champ est vide, aucun soldat ne répond à l’appel.");
            } else {
                if (piece.estBlanc() != tourBlanc) {
                    System.out.println(" Ce n’est pas votre pièce, seul le destin vous autorise à déplacer vos propres forces.");
                } else {
                    Piece cible = echiquier.getPiece(arrivee.getLigne(), arrivee.getColonne());
                    if (cible != null && cible.estBlanc() == piece.estBlanc()) {
                        System.out.println(" Manger une pièce alliée est interdit par les lois sacrées");
                    } else {
                        boolean possible = piece.deplacement(arrivee);
                        if (possible == true) {
                            echiquier.setPiece(arrivee.getLigne(), arrivee.getColonne(), piece);
                            echiquier.setPiece(depart.getLigne(), depart.getColonne(), null);
                            piece.setPosition(arrivee);



                            boolean echec = estEchec(!tourBlanc);
                            if (echec == true) {
                                System.out.println(" Échec !!!! Alerte suprême, le roi est en danger — il faut le sauver à tout prix !");
                            }

                            boolean mat = estEchecEtMat(!tourBlanc);
                            if (mat == true) {
                                System.out.println(" Échec et mat !");
                                System.out.println(" Le roi s'est incliné devant la volonté du monarque le plus puissant du royaume.");
                                System.out.println(" Le monarque " + joueurActuel.getNom() + " remporte la victoire et fait trembler les fondations du royaume par sa suprématie.");
                                System.out.println(" Voici ton prix : cet artéfact tant convoitée repose désormais entre tes mains, ô maître " + joueurActuel.getNom() + " du royaume");
                                System.out.println("");
                                System.out.println("");
                                System.out.println("                  |\\__");
                                System.out.println("                 /   o\\__");
                                System.out.println("                |    ___='");
                                System.out.println("                |    \\");
                                System.out.println("                 \\    \\");
                                System.out.println("                  >    \\");
                                System.out.println("                 /      \\");
                                System.out.println("                |________|");
                                System.out.println("             __/          \\__");
                                System.out.println("            /  //  |++|  \\\\  \\");
                                System.out.println("           |  ||   |/\\|  ||   |");
                                System.out.println("           |  ||   |\\/|  ||   |");
                                System.out.println("           \\  \\  |** |  //  /");
                                System.out.println("          ___|==============|___");
                                System.out.println("         |                      |");
                                System.out.println("         |                      |");
                                System.out.println("         |______________________|");
                                System.out.println("             |   |*|\\/|*|   |");
                                System.out.println("             |   |*|/\\|*|   |");
                                System.out.println("             |   |*|\\/|*| P |");
                                System.out.println("             | 1 |*|/\\|*| l |");
                                System.out.println("             | s |*|\\/|*| a |");
                                System.out.println("             | t |*|/\\|*| c |");
                                System.out.println("             |   |*|\\/|*| e |");
                                System.out.println("             |   |*|/\\|*|   |");
                                System.out.println("             |   |*|\\/|*|   |");
                                System.out.println("             |   |*|/\\|*|   |");
                                System.out.println("             |   |*|\\/|*|   |");
                                System.out.println("             |   |*|/\\|*|   |");
                                System.out.println(" ____________|___|*____*|____|___________");
                                System.out.println("|                                        |");
                                System.out.println("|                                        |");
                                System.out.println("|________________________________________|");
                                System.out.println("");
                                System.out.println("");
                                System.out.println("");
                                System.out.println("");
                                System.out.println("");
                                fin = true;
                            } else {
                                if (tourBlanc == true) {
                                    tourBlanc = false;
                                } else {
                                    tourBlanc = true;
                                }
                            }
                        } else {
                            System.out.println(" Ce coup n'est pas possible : il va à l'encontre des lois sacrées du jeu.");
                        }
                    }
                }
            }
        }
    }

    private boolean estEchec(boolean roiBlanc) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece piece = echiquier.getPiece(i, j);
                if (piece instanceof Roi && piece.estBlanc() == roiBlanc) {
                    for (int x = 0; x < 8; x++) {
                        for (int y = 0; y < 8; y++) {
                            Piece menace = echiquier.getPiece(x, y);
                            if (menace != null && menace.estBlanc() != roiBlanc) {
                                Case caseRoi = new Case(i, j);
                                if (menace.deplacement(caseRoi)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private boolean estEchecEtMat(boolean roiBlanc) {
        boolean roiExiste = false;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece p = echiquier.getPiece(i, j);
                if (p instanceof Roi && p.estBlanc() == roiBlanc) {
                    roiExiste = true;
                }
            }
        }
        if (roiExiste == false) {
            return true;
        } else {
            return false;
        }
    }

    private Case convertir(String texte) {
        char lettre = texte.charAt(0);
        int chiffre = Character.getNumericValue(texte.charAt(1));
        return new Case(8 - chiffre, lettre - 'a');
    }
}
