class Jeu{
	private Paquet MainJoueur;
	private Paquet Pioche;
	private Frise FriseChrono;
	
	/**
	 * Constructeur du Jeu a l'aide de la taille de la main 
	 * et du chemin d'un fichier
	 * @param TaiMain la taille de la main du joueur
	 * @param Chemin Chemin du ficher des données des cartes
	 */
	public Jeu(int TaiMain,String Chemin){
		this.Pioche = new Paquet(Chemin);
		this.FriseChrono = new Frise();
		
		//Ajout d'une carte de la pioche dummy à la frise pour éviter des problèmes
		Carte carte = new Carte("Cette carte n'est pas dans le jeu:-9999");
		this.FriseChrono.ajouterCarteTrie(carte);
		this.MainJoueur = new Paquet();
		for(int i=0;i<TaiMain;i++){
			this.MainJoueur.ajouterCarteFin(Pioche.piocherHasard());
		}
	}
	
	//Fonction de vérification de victoire en regardant si la main est vide
	public boolean verifVictoire(){
		if (this.MainJoueur.getNbCartes() == 0){
			return true;
		}else{
			return false;
		}
	}
	
	//Fonction de vérification de défaite en regardant si la pioche est vide
	public boolean verifDefaite(){
		if (this.Pioche.getNbCartes() == 0){
			return true;
		}else{
			return false;
		}
	}
	
	//getter de la main du joueur
	public Paquet getMainJoueur(){
		return this.MainJoueur;
	}
	
	//getter de la pioche
	public Paquet getPioche(){
		return this.Pioche;
	}
	
	public Frise getFrise(){
		return this.FriseChrono;
	}
}