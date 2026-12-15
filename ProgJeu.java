import java.util.Scanner;

public class ProgJeu {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Veuillez donner le chemin du fichier contenant les cartes apres le nom du programme (java JeuProg [chemin]).");
            return;
        }

        String cheminFichier = args[0];
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Quel est la taille de la main du joueur?");
		int taille = sc.nextInt();
		
		Jeu jeu = new Jeu(taille,cheminFichier);
		
		boolean VerifVictoire=jeu.verifVictoire();
		boolean VerifDefaite=jeu.verifDefaite();
		
		
		//Variable contenant l'affichage des encadré pour les frise et main du joueur
		String afficheFrise = new String("------------\n		Frise		\n ------------\n");
		String afficheMain = new String("------------\n		Main du joueur		\n ------------\n");
		
		while((VerifDefaite!=true)&&(VerifVictoire!=true)){
			//Affichage de la frise et de la main
			System.out.println(afficheFrise);
			System.out.println(jeu.getFrise().toString());
			System.out.println(afficheMain);
			System.out.println(jeu.getMainJoueur().toString());
			
			
			//Demande quelle mpovement le joueur veut faire
			System.out.println("Vous jouer quelle carte de votre main ?");
			int posM = sc.nextInt();
			
			Carte carteM = jeu.getMainJoueur().getCarte(posM);
			System.out.println(carteM.toString());
			
			System.out.println("Derriere (Aprés/plus récemment) que quelle carte ?");
			int posF = sc.nextInt();
			if (posF < -1 || posF >= jeu.getFrise().getNbCartes()) {
                System.out.println("Position invalide.");
                continue;
            }
			Carte carteF1 = jeu.getFrise().getCarte(posF);
			Carte carteF2 = jeu.getFrise().getCarte(posF+1);
			System.out.println("Entre... \n"+carteF1.toString()+"\n"+carteF2.toString()+"\n");
			
			//Vérifie le mouvement 
			if (jeu.getFrise().insererCarteApres(carteM,posF)){
				System.out.println("!!! Une carte de placé !!!");
			}else{
				System.out.println("Raté ! On repioche une carte et on défausse celle la !");
				jeu.getMainJoueur().retirerCarte(posM);
				jeu.getMainJoueur().ajouterCarteFin(jeu.getPioche().piocherHasard());
			}
			
			//Vérification si le jeu est terminé ou non
			VerifVictoire=jeu.verifVictoire();
			VerifDefaite=jeu.verifDefaite();
		}
		
		if (VerifVictoire){
			System.out.println("Victoire !!!!!");
		}else{
			if (VerifDefaite){
				System.out.println("Défaite, la pioche est vide...");
			}
		}
	}
}
			