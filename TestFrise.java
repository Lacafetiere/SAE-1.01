import static libtest.Lanceur.lancer;
import static libtest.OutilTest.assertEquals;
import libtest.*;

/**
 * classe de test qui permet de verifier que la classe Frise
 * fonctionne correctement
 */
public class TestFrise {

	/**
	 * methode de lancement des tests
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		lancer(new TestFrise(), args);
	}

	public void test_constructeurVide(){
		Frise f = new Frise();
		Carte[] test = new Carte[0];
		assertEquals("Erreur dans le constructeur vide",test.length,f.getNbCartes());
	}
	
	
	public void test_veriferCarteApres(){
		Frise f = new Frise();
		f.ajouterCarteTrier(new Carte("Test:1999"));
		boolean verif = f.veriferCarteApres(new Carte("Test2:2000",0));
		assertEquals("Erreur dans la verification true",true,verif);
		
		Frise f2 = new Frise();
		f2.ajouterCarteTrier(new Carte("Test:1999"));
		boolean verif2 = f2.veriferCarteApres(new Carte("Test3:1",0));
		assertEquals("Erreur dans la verification false",false,verif2);
	}
	
	public void test_insererCarteApres(){
		Frise f = new Frise();
		f.ajouterCarteTrier(new Carte("Test:1999"));
		
		f.insererCarteApres(new Carte("Test2:2000",0));
		assertEquals("Probleme lors de l'ajout correct",2,f.getNbCartes());
		
		Frise f2 = new Frise();
		f2.ajouterCarteTrier(new Carte("Test:1999"));
		f.insererCarteApres(new Carte("Test3:1",0));
		assertEquals("Probleme lors de l'ajout raté",1,f.getNbCartes());
	}
	
	public void test_ajouterCarteTrier_friseVide(){
		Frise f = new Frise();
		f.ajouterCarteTrier(new Carte("Test:1999"));
		
		assertEquals("Erreur ajout dans frise vide", 1, f.getNbCartes());
	}

	public void test_ajouterCarteTrier_debut(){
		Frise f = new Frise();
		f.ajouterCarteTrier(new Carte("Test:1999"));
		f.ajouterCarteTrier(new Carte("Test2:1500"));
		
		assertEquals("Erreur nombre de cartes apres ajout au debut",2,f.getNbCartes());
		assertEquals("Erreur la carte la plus ancienne n'est pas en premier",1500,f.getCartes()[0].getDate());
	}

	public void test_ajouterCarteTrier_fin(){
		Frise f = new Frise();
		f.ajouterCarteTrier(new Carte("Test:1999"));
		f.ajouterCarteTrier(new Carte("Test2:2020"));
		
		assertEquals("Erreur nombre de cartes apres ajout a la fin",2,f.getNbCartes());
		assertEquals("Erreur la carte la plus recente n'est pas en dernier",2020,f.getCartes()[1].getDate());
	}
	
	
	// #######################################
	// ##  tests a ecrire
	// #######################################

	// .......................................
	// .......................................
	// .......................................

}
