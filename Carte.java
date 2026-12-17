/**
 * Carte du jeu Timeline : le nom d'un événement et sa date.
 * Une carte est cachée (sans sa date) tant qu'on ne l'a pas rendue visible.
 */
public class Carte {
	
	/** Nom de l'événement. */
	private String nom;
	/** Date de l'événement. */
	private int date;
	/** false : seul le nom est affiché, true : le nom et la date sont affichés. */
	private boolean face;
	
	
	/**
	 * Crée une carte à partir d'un texte de la forme {@code nom:date}.
	 * La carte est créée cachée.
	 *
	 * @param carte le texte {@code nom:date}, par exemple {@code "Révolution française:1789"}
	 */
	public Carte(String carte) {
		// lecture du nom
		this.nom = "";
		int i = 0;
		while ((i < carte.length()) && (carte.charAt(i) != ':')) {
			this.nom += carte.charAt(i);
			i += 1;
		}
		// on retire les espaces autour du nom (ex : "gomme :1770")
		this.nom = this.nom.trim();
		// lecture de la date
		String nb = "";
		// on saute le ':'
		if (carte.charAt(i) == ':') {
			i += 1;
		}
		while(i < carte.length()) {
			nb += carte.charAt(i);
			i += 1;
		}
		// conversion du texte en nombre
		this.date = Integer.parseInt(nb);
		// false est la face avec uniquement le nom de l'événement, true le nom et la date
		this.face = false;
	}
	
	/**
	 * Affiche la carte : {@code ??? -> nom} si elle est cachée,
	 * {@code date -> nom} si elle est visible.
	 *
	 * @return la carte sous forme de texte
	 */
	public String toString() {
		String res = "";
		// cachée : "???" à la place de la date, visible : la date
		if (!this.face) {
			res += "??? -> " + this.nom;
		} else {
			res += this.date + " -> " + this.nom;
		}
		return res;
	}
	
	/**
	 * Donne le nom de l'événement.
	 *
	 * @return le nom de l'événement
	 */
	public String getNom() {
		return this.nom;
	}
	
	/**
	 * Donne la date de l'événement.
	 *
	 * @return la date de l'événement
	 */
	public int getDate() {
		return this.date;
	}
	
	/**
	 * Rend la carte visible : sa date sera affichée avec son nom.
	 */
	public void setVisible() {
		this.face = true;
	}
}
