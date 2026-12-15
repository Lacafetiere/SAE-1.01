public class MainCarte {
	
	public static void main(String []args){
		LectureFichier f = new LectureFichier("../cartes/timeline.txt");
		String[] tab = f.lireFichier();
		
		for(int i=0;i<tab.length;i++){
			Carte carte = new Carte(tab[i]);
			System.out.println(carte.toString());
			carte.setVisible();
			System.out.println(carte.toString());
		}
	}
}
			