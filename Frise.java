class Frise{
	private Carte[] cartes;
	 
	public Frise(){
		this.cartes = new Carte[0];
	}
	
	public boolean verifierCarteApres(Carte c, int place){
		if (this.cartes[place].getDate()<c.getDate()){
			return true;
		}else{
			return false;
		}
	}
		
	public boolean insererCarteApres(Carte c, int place){
		if (verifierCarteApres(c, place)){
			Carte[] tab = new Carte[this.cartes.length+1];
			for (int i=0;i<tab.length;i++){
				if (i==place){
					tab[i]=this.cartes[i];
					tab[i+1]=c;
				}
				if (i>place){
					tab[i+1]=this.cartes[i];
				}else{
					tab[i]=this.cartes[i];
				}
			}
			this.cartes=tab;
			return true;
		}else{
			return false;
		}
	}
	
	public void ajouterCarteTrier(Carte c){
		if(this.cartes.length == 0){
			Carte[] tab = new Carte[1];
			tab[0]=c;
			this.cartes=tab;
		}else{
			Carte[] tab = new Carte[this.cartes.length+1];
			for (int i=0;i<tab.length;i++){
				if((i==0)&&(c.getDate()<this.cartes[i].getDate())){
					tab[0]=c;
					for(int a=1;a<tab.length;a++){
						tab[a]=this.cartes[a-1];
					}
				}else{
					if((i==tab.length-1)&&(verifierCarteApres(c,i))){
						insererCarteApres(c,i);
					}else{
						if ((verifierCarteApres(c,i)&& (verifierCarteApres(c,i+1)==false))){
							insererCarteApres(c,i);
						}	
					}
				}
			}
			this.cartes=tab;
		}
	}
	
	public String toString(){
		String res = "----------------------------- \n";
		for (int i=0;i<this.cartes.length;i++){
			res+=i+". "+"carte("+this.cartes[i].toString()+")\n";
		}
		res +="-----------------------------";
		return res;
	}
	
	public int getNbCartes(){
		return this.cartes.length;
	}
	
	public Carte getCarte(int pos){
		return this.cartes[pos];
	}
}