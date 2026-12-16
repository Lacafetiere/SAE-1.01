import java.util.Random;

class Paquet{

	//Attribut du Paquet
	private Carte[] cartes;
	
	//Constructeur Vide
	public Paquet(){
		this.cartes = new Carte[0];
	}

	//Constructer a partir d'un tableau de Carte
	public Paquet(Carte[] c){
		this.cartes=(Carte[])c.clone();
	
	}
	
	//constructeur a partir dui chemin d'un fichier
	public Paquet(String cheminFichier){
		//Récupere les données du fichier 
		LectureFichier f = new LectureFichier(cheminFichier);
		String[] tab = f.lireFichier();
		
		Carte[] temp = new Carte[tab.length];
		for(int i=0;i<tab.length;i++){
			Carte carte = new Carte(tab[i]);
			temp[i]=carte;
		}
		this.cartes=temp;
	}
	
	//Méthode pour obtenir le nombres de carte du paquet
	public int getNbCartes(){
		return this.cartes.length;
	}
	
	//Getter pour obtenir la carte a une certaine place
	public Carte getCarte(int place){
		if ((place<=this.getNbCartes()-1)&&(place>=0)){
			return this.cartes[place];
		}else{
			return null;
		}
	}
	
	/*Fonction d'ajout d'une carte a la fin du paquet
	*Création d'un nouveau tableau de length=length+1
	*Ajout des valeurs de l'ancien tableau dans le nouveau
	*Ajout de la nouvelle valeurs
	*Attribut cartes prend le nouveau tableau
	*/
	
	public void ajouterCarteFin(Carte c){
	Carte[] tab = new Carte[this.cartes.length+1];
	for (int i=0;i<this.cartes.length;i++){
		tab[i]=this.cartes[i];
	}
	tab[tab.length-1]=c;
	this.cartes=tab;
	}
	
	/*Fonction de retrait d'une carte a une place dite
	*vérification que la place est dans le tableau d'origine
	*Création d'un nouveau tableau de length=length-1
	*Ajout des valeurs de l'ancien tableau dans le nouveau
	*vérifiaction que on prend pas la carte de la place
	*Ajout de la nouvelle valeurs
	*Si on est au dessus de la place dite, on ajoute a la place i-1
	*Attribut cartes prend le nouveau tableau
	*Renvoie la carte enlevé
	*/
	
	public Carte retirerCarte(int place){
		if ((place>=this.cartes.length)||(place<0)){
			return null;
		}
		Carte[] tab = new Carte[this.cartes.length-1];
		for (int i=0;i<this.cartes.length;i++){
			if (i!=place){
				if (i>place){
					tab[i-1]=this.cartes[i];
				}else{
					tab[i]=this.cartes[i];
				}
			}
		}
		Carte carte = this.cartes[place];
		this.cartes=tab;
		return carte;
	}
	
	//Méthode toString
	public String toString(){
		String res = "";
		for (int i=0;i<this.cartes.length;i++){
			res+=i+". "+"carte("+this.cartes[i].toString()+")\n";
		}
		return res;
	}
	
	//Méthode pour ajouter une carte au début de paquet
	public void ajouterCarteDebut(Carte c){
	Carte[] tab = new Carte[this.cartes.length+1];
	for (int i=0;i<this.cartes.length;i++){
		tab[i+1] = this.cartes[i];
	}
	tab[0]=c;
	this.cartes=tab;
	}
	
	//méthode pour ajouter une carte après/plus récemment que une carte de la frise
	public Carte ajouterCarte(Carte c, int place){
		Carte[] tab = new Carte[this.cartes.length+1];
		//Vérifie que la place est dans la frise
		if ((place>=this.cartes.length)||(place<0)){
			return null;
		}
		
		//Copie du tableau précedant dans le  nouveau
		for (int i=0;i<this.cartes.length;i++){
			if (i==place){
			tab[i]=this.cartes[i];
			tab[i+1]=c;
			}else{
				if (i>place){
					tab[i+1]=this.cartes[i];
				}else{
					tab[i]=this.cartes[i];
				}	
			
			}
		}
		Carte carte = this.cartes[place];
		this.cartes=tab;
		return carte;
	}
	
	//Fonction pour piocher aléatoirement avec Random
	public Carte piocherHasard(){
		Random R = new Random();
		int pioche = R.nextInt(this.cartes.length);
		Carte cartePioché = this.retirerCarte(pioche);
		return cartePioché;
	}
	
}