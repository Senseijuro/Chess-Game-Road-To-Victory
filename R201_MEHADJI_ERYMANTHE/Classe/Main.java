import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("");
        System.out.println("  ██████╗██╗  ██╗███████╗███████╗███████╗         ██████╗  █████╗ ███╗   ███╗███████╗");
        System.out.println(" ██╔════╝██║  ██║██╔════╝██╔════╝██╔════╝        ██╔════╝ ██╔══██╗████╗ ████║██╔════╝");
        System.out.println(" ██║     ███████║█████╗  ███████╗███████╗        ██║  ███╗███████║██╔████╔██║█████╗  ");
        System.out.println(" ██║     ██╔══██║██╔══╝  ╚════██║╚════██║        ██║   ██║██╔══██║██║╚██╔╝██║██╔══╝  ");
        System.out.println(" ╚██████╗██║  ██║███████╗███████║███████╗        ╚██████╔╝██║  ██║██║ ╚═╝ ██║███████╗");
        System.out.println("  ╚═════╝╚═╝  ╚═╝╚══════╝╚══════╝╚══════╝         ╚═════╝ ╚═╝  ╚═╝╚═╝     ╚═╝╚══════╝");
        System.out.println("");
        System.out.println("");
        System.out.println("  ██▀███  ▒█████  ▄▄▄     ▓█████▄    ▄▄▄█████▓▒█████      ██▒   █▓██▓▄████▄ ▄▄▄█████▓▒█████  ██▀███▓██   ██▓");
        System.out.println(" ▓██ ▒ ██▒██▒  ██▒████▄   ▒██▀ ██▌   ▓  ██▒ ▓▒██▒  ██▒   ▓██░   █▓██▒██▀ ▀█ ▓  ██▒ ▓▒██▒  ██▓██ ▒ ██▒██  ██▒");
        System.out.println(" ▓██ ░▄█ ▒██░  ██▒██  ▀█▄ ░██   █▌   ▒ ▓██░ ▒▒██░  ██▒    ▓██  █▒▒██▒▓█    ▄▒ ▓██░ ▒▒██░  ██▓██ ░▄█ ▒▒██ ██░");
        System.out.println(" ▒██▀▀█▄ ▒██   ██░██▄▄▄▄██░▓█▄   ▌   ░ ▓██▓ ░▒██   ██░     ▒██ █░░██▒▓▓▄ ▄██░ ▓██▓ ░▒██   ██▒██▀▀█▄  ░ ▐██▓░");
        System.out.println(" ░██▓ ▒██░ ████▓▒░▓█   ▓██░▒████▓      ▒██▒ ░░ ████▓▒░      ▒▀█░ ░██▒ ▓███▀ ░ ▒██▒ ░░ ████▓▒░██▓ ▒██▒░ ██▒▓░");
        System.out.println(" ░ ▒▓ ░▒▓░ ▒░▒░▒░ ▒▒   ▓▒█░▒▒▓  ▒      ▒ ░░  ░ ▒░▒░▒░       ░ ▐░ ░▓ ░ ░▒ ▒  ░ ▒ ░░  ░ ▒░▒░▒░░ ▒▓ ░▒▓░ ██▒▒▒ ");
        System.out.println("   ░▒ ░ ▒░ ░ ▒ ▒░  ▒   ▒▒ ░░ ▒  ▒        ░     ░ ▒ ▒░       ░ ░░  ▒ ░ ░  ▒      ░     ░ ▒ ▒░  ░▒ ░ ▒▓██ ░▒░ ");
        System.out.println("   ░░   ░░ ░ ░ ▒   ░   ▒   ░ ░  ░      ░     ░ ░ ░ ▒          ░░  ▒ ░         ░     ░ ░ ░ ▒   ░░   ░▒ ▒ ░░  ");
        System.out.println("    ░        ░ ░       ░  ░  ░                   ░ ░           ░  ░ ░ ░                 ░ ░    ░    ░ ░     ");
        System.out.println("                          ░                                  ░     ░                               ░ ░     ");
        System.out.println("");
        System.out.println("");
        System.out.println("▄▄▄▄· ▄· ▄▌    • ▌ ▄ ·.▄▄▄ .▄ .▄▄▄▄··▄▄▄▄  ▐▄▄▪      • ▌ ▄ ·. ▄· ▄▌");
        System.out.println("▐█ ▀█▐█▪██▌    ·██ ▐███▀▄.▀██▪▐▐█ ▀███▪ ██  ·███     ·██ ▐███▐█▪██▌");
        System.out.println("▐█▀▀█▐█▌▐█▪    ▐█ ▌▐▌▐█▐▀▀▪██▀▐▄█▀▀█▐█· ▐█▪▄ █▐█·    ▐█ ▌▐▌▐█▐█▌▐█▪");
        System.out.println("██▄▪▐█▐█▀·.    ██ ██▌▐█▐█▄▄██▌▐▐█ ▪▐██. ██▐▌▐█▐█▌    ██ ██▌▐█▌▐█▀·.");
        System.out.println("·▀▀▀▀  ▀ •     ▀▀  █▪▀▀▀▀▀▀▀▀▀ ·▀  ▀▀▀▀▀▀• ▀▀▀▀▀▀    ▀▀  █▪▀▀▀ ▀ • ");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("    Bienvenue dans l'Arène des Rois de l'ombre...");
        System.out.println("    Deux armées ancestrales s'affrontent pour le trône éternel.");
        System.out.println("    Les règles sont simples, mais le destin du royaume repose entre vos mains :");
        System.out.println("      - Chaque joueur contrôle une armée, blanche ou noire.");
        System.out.println("      - À chaque tour, entrez un coup sous la forme : e2 e4");
        System.out.println("      - Vous ne pouvez déplacer que vos propres pièces.");
        System.out.println("      - Manger une pièce alliée est interdit par les lois sacrées.");
        System.out.println("      - Si votre roi est en danger, vous devez le sauver à tout prix.");
        System.out.println("      - Si aucune pièce ne peut sauver le roi, c’est l'Échec et Mat.");
        System.out.println("      - Si vous ne pouvez jouer aucun coup légal, c'est un Match Nul.");
        System.out.println("    Que le plus valeureux l'emporte !");
        System.out.println("");
        System.out.println("");
        System.out.println("");





        Scanner scanner = new Scanner(System.in);

        System.out.print(" Entrez le nom du monarque lumineux (joueur blanc) : ");
        String nomBlanc = scanner.nextLine();
        Joueur joueurBlanc = new Joueur(nomBlanc, true);

        System.out.print(" Entrez le nom du monarque des ombres (joueur noir) : ");
        String nomNoir = scanner.nextLine();
        Joueur joueurNoir = new Joueur(nomNoir, false);

        Partie partie = new Partie(joueurBlanc, joueurNoir);
        partie.demarrer();
    }
}
