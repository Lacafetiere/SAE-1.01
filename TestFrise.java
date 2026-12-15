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

	public void test01_constructeurVide(){
		Frise f = new Frise();
		Carte[] test = new Carte[0];
		assertEquals("Erreur dans le constructeur vide",test.length,f.getNbCartes());
	}
	
	
	public void test02_verifierCarteApres(){
		Frise f = new Frise();
		f.ajouterCarteTrie(new Carte("Test:1999"));
		boolean verif = f.verifierCarteApres(new Carte("Test2:2000"),0);
		assertEquals("Erreur dans la verification true",true,verif);
		
		Frise f2 = new Frise();
		f2.ajouterCarteTrie(new Carte("Test:1999"));
		boolean verif2 = f2.verifierCarteApres(new Carte("Test3:1"),0);
		assertEquals("Erreur dans la verification false",false,verif2);
	}
	
	public void test03_insererCarteApres(){
		Frise f = new Frise();
		f.ajouterCarteTrie(new Carte("Test:1999"));
		
		f.insererCarteApres(new Carte("Test2:2000"),0);
		assertEquals("Probleme lors de l'ajout correct",2,f.getNbCartes());
		
		Frise f2 = new Frise();
		f2.ajouterCarteTrie(new Carte("Test:1999"));
		f2.insererCarteApres(new Carte("Test3:1"),0);
		assertEquals("Probleme lors de l'ajout raté",1,f2.getNbCartes());
	}
	
	public void test04_ajouterCarteTrie_friseVide(){
		Frise f = new Frise();
		f.ajouterCarteTrie(new Carte("Test:1999"));
		
		assertEquals("Erreur ajout dans frise vide", 1, f.getNbCartes());
	}

	public void test05_ajouterCarteTrie_debut(){
		Frise f = new Frise();
		f.ajouterCarteTrie(new Carte("Test:1999"));
		f.ajouterCarteTrie(new Carte("Test2:1500"));
		
		assertEquals("Erreur nombre de cartes apres ajout au debut",2,f.getNbCartes());
		assertEquals("Erreur la carte la plus ancienne n'est pas en premier",1500,f.getCarte(0).getDate());
	}

	public void test06_ajouterCarteTrie_fin(){
		Frise f = new Frise();
		f.ajouterCarteTrie(new Carte("Test:1999"));
		f.ajouterCarteTrie(new Carte("Test2:2020"));
		
		assertEquals("Erreur nombre de cartes apres ajout a la fin",2,f.getNbCartes());
		assertEquals("Erreur la carte la plus recente n'est pas en dernier",2020,f.getCarte(1).getDate());
	}
	
	
	// #######################################
	// ##  tests a ecrire
	// #######################################

	// .......................................
	// .......................................
	// .......................................

}
