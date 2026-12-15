import static libtest.Lanceur.lancer;
import static libtest.OutilTest.assertEquals;
import libtest.*;

/**
 * classe de test qui permet de verifier que la classe Frise
 * fonctionne correctement
 */
public class TestFrise {

	private Carte carte(int date) {
		return new Carte("Test:" + date);
	}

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

		assertEquals("La frise doit entre vide", 0,f.getNbCartes());
	}

	public void test02_verifierCarteApres_accepte() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));

		boolean verif = f.verifierCarteApres(carte(2000), 0);
		assertEquals("2000 doit pouvoir aller après 1999", true, verif);
	}
	public void test03_verifierCarteApres_refuse() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));

		boolean verif = f.verifierCarteApres(carte(1),0);
		assertEquals("1 ne peut pas aller après 1999",false,verif);
	}

	public void test04_verifierCarteApres_debutAccepte() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));
		f.ajouterCarteTrie(carte(3000));

		boolean verif = f.verifierCarteApres(carte(500), -1);
		assertEquals("500 doit pouvoir aller en première position", true, verif);
	}

	public void test05_verifierCarteApres_debutRefuse() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));
		f.ajouterCarteTrie(carte(3000));

		boolean verif = f.verifierCarteApres(carte(1500), -1);
		assertEquals("1500 ne peut pas aller au début, car il est supérieur à 1000", false, verif);
	}

	public void test06_verifierCarteApres_tropLoinADroite() {}
	public void test07_verifierCarteApres_fin() {}
	public void test08_verifierCarteApres_placeHorsPlage() {}
	public void test09_verifierCarteApres_friseVide() {}
	public void test10_verifierCarteApres_memeDate() {}

	public void test11_insererCarteApres_accepte(){
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		
		f.insererCarteApres(carte(2000),0);
		assertEquals("Problème lors de l'ajout correct",2,f.getNbCartes());
	}

	public void test12_insererCarteApres_refuse() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		f.insererCarteApres(carte(1),0);
		assertEquals("Problème lors de l'ajout raté",1,f.getNbCartes());
	}

	public void test13_insererCarteApres_debutAccepte() {

	}
	public void test14_insererCarteApres_debutRefuse() {

	}
	public void test15_insererCarteApres_milieu() {}
	public void test16_insererCarteApres_fin() {}
	public void test17_insererCarteApres_refusSansEffet() {}
	
	public void test18_ajouterCarteTrie_friseVide() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		
		assertEquals("Erreur ajout dans frise vide", 1, f.getNbCartes());
	}

	public void test19_ajouterCarteTrie_debut() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		f.ajouterCarteTrie(carte(1500));
		
		assertEquals("Erreur nombre de cartes apres ajout au debut",2,f.getNbCartes());
		assertEquals("Erreur la carte la plus ancienne n'est pas en premier",1500,f.getCarte(0).getDate());
		assertEquals("Test", 1999, f.getCarte(1).getDate());
	}

	public void test20_ajouterCarteTrie_fin() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		f.ajouterCarteTrie(carte(2020));
		
		assertEquals("Erreur nombre de cartes apres ajout a la fin",2,f.getNbCartes());
		assertEquals("Erreur la carte la plus récente n'est pas en dernier",2020,f.getCarte(1).getDate());
	}

	public void test21_ajouterCarteTrie_milieu() {}
	public void test22_ajouterCarteTrie_memeDate() {}
	public void test23_ajouterCarteTrie_desordreComplet() {}

	// #######################################
	// ##  tests a ecrire
	// #######################################

	// .......................................
	// .......................................
	// .......................................

}
