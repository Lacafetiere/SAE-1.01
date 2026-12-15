public class Carte{
	
	//Inialisation des attribut d'un objet de type Carte
	private String nom;
	private int date;
	private boolean face;
	
	
	//Constructeur de Carte a l'aide d'un String "<nom>:<date>"
	public Carte(String carte){
		this.nom = new String("");
		int i = 0;
		while ((i<carte.length())&&(carte.charAt(i)!=':')){
			this.nom+=carte.charAt(i);
			i+=1;
		}
		String nb = new String("");
		if (carte.charAt(i)==':'){
			i+=1;
		}
		while(i<carte.length()){
			nb+=carte.charAt(i);
			i+=1;
		}
		this.date = Integer.parseInt(nb);
		this.face = false;		//False est la face avec uniquement le nom de l'événement, true le nom et la date
	}
	
	//Méthode toString
	public String toString(){
		String res = new String("");
		if (this.face==false){
			res+="???? -> "+this.nom;
		}else{
			res+=this.date+" -> "+this.nom;
		}
		return res;
	}
	
	//méthode getNom
	public String getNom(){
		return this.nom;
	}
	
	//methode getDate
	public int getDate(){
		return this.date;
	}
	
	//Méthode pour mettre la corte du coté date+nom
	public void setVisible(){
		this.face=true;
	}
}
			