import static libtest.Lanceur.lancer;
import static libtest.OutilTest.assertEquals;
import libtest.*;

/**
 * classe de test qui permet de vérifier que la classe Frise
 * fonctionne correctement
 */
public class TestFrise {

	// Crée une carte de test à partir de sa date uniquement pour aller plus vite
	private Carte carte(int date) {
		return new Carte("Test:" + date);
	}

	/**
	 * méthode de lancement des tests
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		lancer(new TestFrise(), args);
	}

	public void test01_constructeurVide(){
		Frise f = new Frise();

		assertEquals("La frise doit entre vide", 0,f.getNbCartes());
	}

	public void test02_verifierCarteApres_accepte() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));

		assertEquals("2000 doit pouvoir aller après 1999", true, f.verifierCarteApres(carte(2000), 0));
	}
	public void test03_verifierCarteApres_refuse() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));

		assertEquals("1 ne peut pas aller après 1999",false,f.verifierCarteApres(carte(1),0));
	}

	public void test04_verifierCarteApres_debutAccepte() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));
		f.ajouterCarteTrie(carte(3000));

		assertEquals("500 doit pouvoir aller en première position", true, f.verifierCarteApres(carte(500), -1));
	}

	public void test05_verifierCarteApres_debutRefuse() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));
		f.ajouterCarteTrie(carte(3000));

		assertEquals("1500 ne peut pas aller au début, car il est supérieur à 1000", false, f.verifierCarteApres(carte(1500), -1));
	}

	public void test06_verifierCarteApres_tropLoinADroite() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));
		f.ajouterCarteTrie(carte(3000));

		assertEquals("2500 ne peut pas aller après 1000", false, f.verifierCarteApres(carte(2500), 0));
	}

	public void test07_verifierCarteApres_fin() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));
		f.ajouterCarteTrie(carte(3000));

		assertEquals("4000 doit pouvoir aller après 3000", true, f.verifierCarteApres(carte(4000), 2));
	}

	public void test08_verifierCarteApres_placeHorsPlage() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));
		f.ajouterCarteTrie(carte(3000));

		assertEquals("La place -2 n'existe pas", false, f.verifierCarteApres(carte(1500), -2));
		assertEquals("La place 3 n'existe pas", false, f.verifierCarteApres(carte(1500), 3));
	}

	public void test09_verifierCarteApres_friseVide() {
		Frise f = new Frise();

		assertEquals("500 doit pouvoir aller en première position", true, f.verifierCarteApres(carte(500), -1));
		assertEquals("500 ne peut pas aller après la premier carte car elle n'existe pas", false, f.verifierCarteApres(carte(500), 0));
	}

	public void test10_verifierCarteApres_memeDate() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));

		assertEquals("1000 doit pouvoir aller après une autre carte de date 1000", true, f.verifierCarteApres(carte(1000), 0));
	}

	public void test11_insererCarteApres_accepte(){
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		
		assertEquals("2000 doit pouvoir aller après 1999", true, f.insererCarteApres(carte(2000),0));
		assertEquals("Le nombre de carte doit être de 2",2,f.getNbCartes());
	}

	public void test12_insererCarteApres_refuse() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));

		assertEquals("1 ne peut pas aller après 1999", false, f.insererCarteApres(carte(1),0));
		assertEquals("Le nombre de carte doit être de 1",1,f.getNbCartes());
	}

	public void test13_insererCarteApres_debutAccepte() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));

		assertEquals("500 doit pouvoir aller en première position", true, f.insererCarteApres(carte(500), -1));
		assertEquals("La date de la premier carte doit être 500", 500, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 1000", 1000, f.getCarte(1).getDate());
		assertEquals("La date de la troisième carte doit être 2000", 2000, f.getCarte(2).getDate());
	}
	public void test14_insererCarteApres_debutRefuse() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));

		assertEquals("1500 ne peut pas aller au début, car il est supérieur à 1000", false, f.insererCarteApres(carte(1500), -1));
		assertEquals("La date de la premier carte doit être 1000", 1000, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 2000", 2000, f.getCarte(1).getDate());
	}

	public void test15_insererCarteApres_milieu() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));

		assertEquals("1500 doit pouvoir aller après 1000", true, f.insererCarteApres(carte(1500), 0));
		assertEquals("La date de la premier carte doit être 1000", 1000, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 1500", 1500, f.getCarte(1).getDate());
		assertEquals("La date de la troisième carte doit être 2000", 2000, f.getCarte(2).getDate());
	}

	public void test16_insererCarteApres_fin() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));

		assertEquals("3000 doit pouvoir aller à la fin", true, f.insererCarteApres(carte(3000), 1));
		assertEquals("La troisième carte doit être 3000", 3000, f.getCarte(2).getDate());
	}

	public void test17_insererCarteApres_refusSansEffet() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));

		assertEquals("2500 ne peut pas aller après 1000", false, f.insererCarteApres(carte(2500), 0));
		assertEquals("La date de la premier carte doit être 1000", 1000, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 2000", 2000, f.getCarte(1).getDate());
	}
	
	public void test18_ajouterCarteTrie_friseVide() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		
		assertEquals("Le nombre de carte doit être de 1", 1, f.getNbCartes());
	}

	public void test19_ajouterCarteTrie_debut() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		f.ajouterCarteTrie(carte(1500));
		
		assertEquals("Le nombre de carte doit être de 2",2,f.getNbCartes());
		assertEquals("La date de la premier carte doit être 1500", 1500, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 1999", 1999, f.getCarte(1).getDate());
	}

	public void test20_ajouterCarteTrie_fin() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1999));
		f.ajouterCarteTrie(carte(2020));

		assertEquals("Le nombre de carte doit être de 2",2,f.getNbCartes());
		assertEquals("La date de la premier carte doit être 1999", 1999, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 2020", 2020, f.getCarte(1).getDate());
	}

	public void test21_ajouterCarteTrie_milieu() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(3000));

		f.ajouterCarteTrie(carte(2000));

		assertEquals("Le nombre de carte doit être de 3",3,f.getNbCartes());
		assertEquals("La date de la premier carte doit être 1000", 1000, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 2000", 2000, f.getCarte(1).getDate());
		assertEquals("La date de la troisième carte doit être 3000", 3000, f.getCarte(2).getDate());
	}

	public void test22_ajouterCarteTrie_memeDate() {
		Frise f = new Frise();
		f.ajouterCarteTrie(carte(1000));
		f.ajouterCarteTrie(carte(2000));

		f.ajouterCarteTrie(carte(2000));

		assertEquals("Le nombre de carte doit être de 3",3,f.getNbCartes());
		assertEquals("La date de la premier carte doit être 1000", 1000, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être 2000", 2000, f.getCarte(1).getDate());
		assertEquals("La date de la troisième carte doit être 2000", 2000, f.getCarte(2).getDate());
	}

	public void test23_ajouterCarteTrie_desordreComplet() {
		Frise f = new Frise();

		f.ajouterCarteTrie(carte(1838));
		f.ajouterCarteTrie(carte(-9000));
		f.ajouterCarteTrie(carte(-200));
		f.ajouterCarteTrie(carte(548));

		assertEquals("Le nombre de carte doit être de 4",4,f.getNbCartes());
		assertEquals("La date de la premier carte doit être -9000", -9000, f.getCarte(0).getDate());
		assertEquals("La date de la deuxième carte doit être -200", -200, f.getCarte(1).getDate());
		assertEquals("La date de la troisième carte doit être 548", 548, f.getCarte(2).getDate());
		assertEquals("La date de la quatrième carte doit être 1838", 1838, f.getCarte(3).getDate());
	}
}
