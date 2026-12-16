import java.util.Random;

/**
 * Paquet de cartes : sert pour la pioche et pour la main du joueur.
 */
class Paquet {

	/** Cartes du paquet. */
	private Carte[] cartes;
	
	/**
	 * Crée un paquet vide.
	 */
	public Paquet() {
		this.cartes = new Carte[0];
	}

	/**
	 * Crée un paquet à partir d'un tableau de cartes.
	 *
	 * @param c les cartes du paquet
	 */
	public Paquet(Carte[] c) {
		this.cartes = c.clone();
	
	}
	
	/**
	 * Crée un paquet à partir d'un fichier, une carte par ligne.
	 *
	 * @param cheminFichier le chemin du fichier des cartes
	 */
	public Paquet(String cheminFichier) {
		// Récupère les données du fichier
		LectureFichier f = new LectureFichier(cheminFichier);
		String[] tab = f.lireFichier();
		
		Carte[] temp = new Carte[tab.length];
		for(int i = 0; i < tab.length; i++) {
			Carte carte = new Carte(tab[i]);
			temp[i] = carte;
		}
		this.cartes = temp;
	}
	
	/**
	 * Donne le nombre de cartes du paquet.
	 *
	 * @return le nombre de cartes
	 */
	public int getNbCartes() {
		return this.cartes.length;
	}
	
	/**
	 * Donne la carte située à une place du paquet, sans la retirer.
	 *
	 * @param place l'indice de la carte (entre 0 et getNbCartes() - 1)
	 * @return la carte à cette place, ou null si la place n'existe pas
	 */
	public Carte getCarte(int place) {
		if ((place <= this.getNbCartes() - 1) && (place >= 0)) {
			return this.cartes[place];
		} else {
			return null;
		}
	}

	
	/**
	 * Ajoute une carte à la fin du paquet.
	 *
	 * @param c la carte à ajouter
	 */
	public void ajouterCarteFin(Carte c) {
	// nouveau tableau, une case de plus
	Carte[] tab = new Carte[this.cartes.length + 1];
	// recopie des anciennes cartes
	for (int i = 0; i < this.cartes.length; i++) {
		tab[i] = this.cartes[i];
	}
	// la nouvelle carte à la fin
	tab[tab.length - 1] = c;
	// cartes prend le nouveau tableau
	this.cartes = tab;
	}
	
	/**
	 * Retire la carte située à une place demandée du paquet.
	 *
	 * @param place l'indice de la carte à retirer
	 * @return la carte retirée, ou null si la place n'existe pas
	 */
	public Carte retirerCarte(int place) {
		// place invalide : rien à retirer
		if ((place >= this.cartes.length)||(place < 0)){
			return null;
		}
		// nouveau tableau, une case de moins
		Carte[] tab = new Carte[this.cartes.length - 1];
		// cartes avant place, inchangées
		for (int i = 0; i < place; i++) {
			tab[i] = this.cartes[i];
		}
		// cartes après place, reculées d'une case
		for (int i = place + 1; i < this.cartes.length; i++) {
			tab[i - 1] = this.cartes[i];
		}
		// on garde la carte retirée pour la renvoyer
		Carte carte = this.cartes[place];
		this.cartes = tab;
		return carte;
	}
	
	/**
	 * Affiche le paquet : une carte par ligne, avec son numéro.
	 *
	 * @return le paquet sous forme de texte
	 */
	public String toString() {
		String res = "";
		// une ligne par carte : son numéro, puis la carte
		for (int i = 0; i < this.cartes.length; i++) {
			res += i + ". " + "carte(" + this.cartes[i].toString() + ")\n";
		}
		return res;
	}
	
	/**
	 * Ajoute une carte juste après la carte d'indice place.
	 *
	 * @param c     la carte à ajouter
	 * @param place l'indice de la carte derrière laquelle on ajoute c
	 * @return la carte qui était à cette place, ou null si la place n'existe pas
	 */
	public Carte ajouterCarte(Carte c, int place) {
		// place hors du paquet : on ne fait rien
		if ((place >= this.cartes.length) || (place < 0)) {
			return null;
		}
		Carte[] tab = new Carte[this.cartes.length + 1];
        // cartes jusqu'à place incluse, inchangées
		for (int i = 0; i <= place; i++) {
			tab[i] = this.cartes[i];
		}
		// c juste après place
		tab[place + 1] = c;
		// cartes suivantes, décalées d'une case
		for (int i = place + 1; i < this.cartes.length; i++) {
			tab[i + 1] = this.cartes[i];
		}
		Carte carte = this.cartes[place];
		this.cartes = tab;
		return carte;
	}
	
	/**
	 * Retire une carte au hasard du paquet et la donne.
	 *
	 * @return la carte piochée, ou null si le paquet est vide
	 */
	public Carte piocherHasard(){
		if (this.cartes.length == 0){
			return null;
		}
		Random r = new Random();
		int pioche = r.nextInt(this.cartes.length);
        return this.retirerCarte(pioche);
	}
	
}