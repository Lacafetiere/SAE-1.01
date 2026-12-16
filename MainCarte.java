/**
 * Programme de test : affiche chaque carte du fichier, d'abord cachée puis visible.
 */
public class MainCarte {
	
	/**
	 * Lit le fichier des cartes et affiche chaque carte avant et après {@code setVisible()}.
	 *
	 */
	public static void main() {
		// charge les cartes du fichier
		LectureFichier f = new LectureFichier("../cartes/timeline.txt");
		String[] tab = f.lireFichier();

		// affiche chaque carte cachée, puis visible
		for(int i = 0; i < tab.length; i++) {
			Carte carte = new Carte(tab[i]);
			System.out.println(carte);
			carte.setVisible();
			System.out.println(carte);
		}
	}
}
			
