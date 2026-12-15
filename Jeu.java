class Jeu{
	private Paquet MainJoueur;
	private Paquet Pioche;
	private Frise FriseChrono;
	
	public Jeu(int TaiMain,String Chemin){
		this.Pioche = new Paquet(Chemin);
		this.FriseChrono = new Frise();
		
		//Ajout d'une carte de la pioche a la frise pour éviter des problèmes
		Carte carte = this.Pioche.piocherHasard();
		this.FriseChrono.ajouterCarteTrie(carte);
		this.MainJoueur = new Paquet();
		for(int i=0;i<TaiMain;i++){
			this.MainJoueur.ajouterCarteFin(Pioche.piocherHasard());
		}
	}
	
	public boolean verifVictoire(){
		if (this.MainJoueur.getNbCartes() == 0){
			return true;
		}else{
			return false;
		}
	}
	
	public boolean verifDefaite(){
		if (this.Pioche.getNbCartes() == 0){
			return true;
		}else{
			return false;
		}
	}
	
	public Paquet getMainJoueur(){
		return this.MainJoueur;
	}
	
	public Paquet getPioche(){
		return this.Pioche;
	}
	
	public Frise getFrise(){
		return this.FriseChrono;
	}
}