/**
 * Frise chronologique du jeu Timeline.
 * Les cartes de la frise sont visibles et toujours triées par date croissante
 * (de la plus ancienne à la plus récente).
 */
class Frise{
	/** Cartes de la frise, triées par date croissante. */
	private Carte[] cartes;

	/**
	 * Construit une frise vide (tableau de 0 carte).
	 */
	public Frise(){
		this.cartes = new Carte[0];
	}

	/**
	 * Vérifie, sans rien modifier, si c peut être placée juste après la carte d'indice place,
	 * sans casser l'ordre chronologique
	 * La carte doit être au moins aussi récente que la carte située à la place indiquée
	 * et au moins aussi ancienne que la carte suivante (s'il y en a une).
	 * Deux cartes de même date sont donc acceptées l'une à côté de l'autre.
	 *
	 * @param c     la carte à insérer
	 * @param place l'indice de la carte derrière laquelle on veut insérer c.
	 *              (-1 signifie "en première position")
	 * @return true si c peut être insérée derrière place, false sinon
	 *         (y compris si place est en dehors de la frise)
	 */
	public boolean verifierCarteApres(Carte c, int place){
		// place hors de la frise : insertion impossible
		if (place < -1 || place >= this.cartes.length) {
			return false;
		}
		// Est-ce que c est plus récente que la carte à gauche ?
		boolean apresGauche = (place == -1) || this.cartes[place].getDate() <= c.getDate();
		// Est-ce que c est plus ancienne que la carte à droite ?
		boolean avantDroite = (place == this.cartes.length - 1) || c.getDate() <= this.cartes[place + 1].getDate();
		return apresGauche && avantDroite;
	}
		
	/**
	 * Insère une carte juste derrière la place donnée, si l'ordre chronologique
	 * est respecté (voir {@link #verifierCarteApres(Carte, int)}).
	 * Si l'insertion est impossible, la frise n'est pas modifiée.
	 *
	 * @param c     la carte à insérer
	 * @param place l'indice de la carte derrière laquelle on insère c.
	 *              (-1 signifie "en première position")
	 * @return true si la carte a été insérée, false sinon
	 */
	public boolean insererCarteApres(Carte c, int place){
		if (verifierCarteApres(c, place)){
			Carte[] tab = new Carte[this.cartes.length+1];
			// place -1 : c devient la première carte, permet de mettre une carte avant la première de la frise
			if (place == -1) {
				c.setVisible();
				tab[0] = c;
			}
			for (int i = 0; i < this.cartes.length; i++){
				// à place : on garde la carte puis on met c juste derrière
				if (i == place){
					c.setVisible();
					tab[i] = this.cartes[i];
					tab[i + 1] = c;
				// après place : on décale d'une case
				} else if (i > place){
					tab[i + 1] = this.cartes[i];
				// avant place : on garde la même case
				} else {
					tab[i] = this.cartes[i];
				}
			}
			this.cartes = tab;
			return true;
		} else{
			return false;
		}
	}
	
	/**
	 * Ajoute une carte à la bonne place dans la frise, supposée déjà triée.
	 * La carte est placée avant la première carte dont la date est supérieure
	 * ou égale à la sienne, ou à la fin si aucune ne l'est.
	 *
	 * @param c la carte à ajouter
	 */
	public void ajouterCarteTrie(Carte c) {
		// pos = nombre de cartes plus anciennes que c
		c.setVisible();
		int pos = 0;
		while (pos < this.cartes.length && this.cartes[pos].getDate() < c.getDate()) {
			pos++;
		}
		// nouveau tableau, une case de plus
		Carte[] tab = new Carte[this.cartes.length + 1];
		// cartes avant pos
		for (int i = 0; i < pos; i++) {
			tab[i] = this.cartes[i];
		}
		// c à sa place
		tab[pos] = c;
		// cartes après pos, décalées d'une case
		for (int i = pos; i < this.cartes.length; i++) {
			tab[i + 1] = this.cartes[i];
		}
		this.cartes = tab;
	}
	
	/**
	 * Affiche la frise : une carte par ligne, avec son numéro.
	 *
	 * @return la frise sous forme de texte
	 */
	public String toString() {
		String res = "";
		for (int i=0;i<this.cartes.length;i++){
			res+=i+". "+this.cartes[i].toString()+"\n";
		}
		return res;
	}
	
	/**
	 * Donne le nombre de cartes de la frise.
	 *
	 * @return le nombre de cartes
	 */
	public int getNbCartes() {
		return this.cartes.length;
	}
	
	/**
	 * Donne la carte située à une position pos demandée de la frise.
	 *
	 * @param pos l'indice de la carte (entre 0 et getNbCartes() - 1)
	 * @return la carte à la position pos
	 */
	public Carte getCarte(int pos) {
		return this.cartes[pos];
	}
}