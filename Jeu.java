/**
 * Une partie de Timeline : la pioche, la main du joueur et la frise.
 */
class Jeu{
	/** Cartes que le joueur a en main. */
	private Paquet MainJoueur;
	/** Cartes qu'il reste à piocher. */
	private Paquet Pioche;
	/** Frise chronologique où le joueur pose ses cartes. */
	private Frise FriseChrono;
	
	/**
	 * Crée une partie : charge la pioche depuis un fichier, met une carte factice
	 * dans la frise, puis pioche les cartes de la main du joueur.
	 *
	 * @param taiMain la taille de la main du joueur
	 * @param chemin  le chemin du fichier des cartes
	 */
	public Jeu(int taiMain,String chemin) {
		this.Pioche = new Paquet(chemin);
		this.FriseChrono = new Frise();
		
		// Ajout d'une carte de la pioche dummy à la frise pour éviter des problèmes
		Carte carte = new Carte("Cette carte n'est pas dans le jeu:-9999");
		this.FriseChrono.ajouterCarteTrie(carte);
		this.MainJoueur = new Paquet();
		for(int i=0; i < taiMain; i++){
			this.MainJoueur.ajouterCarteFin(Pioche.piocherHasard());
		}
	}
	
	/**
	 * Vérifie si le joueur a gagné, c'est-à-dire si sa main est vide.
	 *
	 * @return true si la main du joueur est vide, false sinon
	 */
	public boolean verifVictoire() {
        return this.MainJoueur.getNbCartes() == 0;
	}
	
	/**
	 * Vérifie si le joueur a perdu, c'est-à-dire si la pioche est vide.
	 *
	 * @return true si la pioche est vide, false sinon
	 */
	public boolean verifDefaite() {
        return this.Pioche.getNbCartes() == 0;
	}
	
	/**
	 * Donne la main du joueur.
	 *
	 * @return la main du joueur
	 */
	public Paquet getMainJoueur() {
		return this.MainJoueur;
	}
	
	/**
	 * Donne la pioche.
	 *
	 * @return la pioche
	 */
	public Paquet getPioche() {
		return this.Pioche;
	}
	
	/**
	 * Donne la frise.
	 *
	 * @return la frise
	 */
	public Frise getFrise() {
		return this.FriseChrono;
	}
}