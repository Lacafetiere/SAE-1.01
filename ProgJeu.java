import java.util.Scanner;

/**
 * Programme principal : une partie de Timeline en mode texte.
 */
public class ProgJeu {

    /**
     * Lance une partie. Le joueur choisit la taille de sa main,
     * puis la carte à jouer et sa place dans la frise, jusqu'à la victoire ou la défaite.
     *
     * @param args args[0] : le chemin du fichier contenant les cartes
     */
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Veuillez donner le chemin du fichier contenant les cartes apres le nom du programme (java ProgJeu [chemin]).");
            return;
        }

        String cheminFichier = args[0];
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Quelle est la taille de la main du joueur ? ");
		int taille = sc.nextInt();
		
		Jeu jeu = new Jeu(taille,cheminFichier);
		
		boolean VerifVictoire = jeu.verifVictoire();
		boolean VerifDefaite = jeu.verifDefaite();
		
		
		// Variable contenant l'affichage des encadrés pour les frise et main du joueur
		String afficheFrise = "--------------\nfrise\n--------------";
		String afficheMain = "--------------\nmain du joueur\n--------------";
		
		while((!VerifDefaite) && (!VerifVictoire)) {
			//Affichage de la frise et de la main
			System.out.println(afficheFrise);
			System.out.println(jeu.getFrise().toString());
			System.out.println(afficheMain);
			System.out.println(jeu.getMainJoueur().toString());
			
			
			// Demande quelle mouvement le joueur veut faire
			System.out.println("quelle carte de votre main ?");
			int posM = sc.nextInt();
			
			if ((posM < 0) || (posM >= jeu.getMainJoueur().getNbCartes())) {
					System.out.println("Position invalide.");
					continue;
				}
			
			Carte carteM = jeu.getMainJoueur().getCarte(posM);
			System.out.println(carteM.toString());
			
			System.out.println("derriere quelle carte de la frise ? (-1 pour la poser en première position)");
			int posF = sc.nextInt();
			if ((posF < -1) || (posF >= jeu.getFrise().getNbCartes())) {
                System.out.println("Position invalide.");
                continue;
            }
			String avant;
			if (posF == -1) {
				avant = "(début de la frise)";
			} else {
				avant = jeu.getFrise().getCarte(posF).toString();
			}
			String apres;
			if (posF + 1 >= jeu.getFrise().getNbCartes()) {
				apres = "(fin de la frise)";
			} else {
				apres = jeu.getFrise().getCarte(posF + 1).toString();
			}

			System.out.println("entre ....\n   - " + avant + "\n   - " + apres);
			// la carte jouée est dévoilée, qu'elle soit bien placée ou non
			carteM.setVisible();
			System.out.println("- carte jouée : " + carteM.toString());
			
			// Vérifie le mouvement
			if (jeu.getFrise().insererCarteApres(carteM,posF)) {
				System.out.println(" !!! Une carte de placée !!!\n");
				jeu.getMainJoueur().retirerCarte(posM);
			} else {
				System.out.println("Raté ! On repioche une carte et on défausse celle-là !\n");
				jeu.getMainJoueur().retirerCarte(posM);
				if (jeu.getPioche().getNbCartes() > 0) {
					jeu.getMainJoueur().ajouterCarteFin(jeu.getPioche().piocherHasard());
				}
			}
			
			// Vérification si le jeu est terminé ou non
			VerifVictoire = jeu.verifVictoire();
			VerifDefaite = jeu.verifDefaite();
		}
		
		if (VerifVictoire) {
			System.out.println("Victoire !!!!!");
		} else {
			if (VerifDefaite) {
				System.out.println("Défaite, la pioche est vide...");
			}
		}
	}
}
