import static libtest.Lanceur.lancer;
import static libtest.OutilTest.assertEquals;
import libtest.*;


/**
 * classe de test qui permet de vérifier que la classe Paquet
 * fonctionne correctement
 */
public class TestPaquet {

	/**
	 * méthode de lancement des tests
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		lancer(new TestPaquet(), args);
	}

	public void test01_constructeur() {
		Paquet paquet = new Paquet();
		assertEquals("paquet devrait avoir 0 carte", 0, paquet.getNbCartes());
	}

	/**
	 * test du constructeur avec paramètres
	 */

	public void test02_constructeurFichier(){
		Paquet p = new Paquet("../cartes/timeline.txt");
		Carte c = p.getCarte(8);
		
		//1711 -> L'invention du diapason
		assertEquals("Nom de la carte 9 du paquet non correct","L'invention du diapason",c.getNom());
		assertEquals("Date de la carte 9 du paquet non correct",1711,c.getDate());
	}

        /**
	 * test getCarte
	 */
	 
	
	public void test03_getCarte_ok() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		assertEquals("paquet devrait avoir 60 cartes", 60, p.getNbCartes());

                Carte c = p.getCarte(1);
		assertEquals("la carte 1 a pour date -200", -200, c.getDate());
	}

	/**
	 * test getCarte hors tableau
	 */
	public void test04_getCarte_horsTableau() {
		Paquet p = new Paquet("../cartes/timeline.txt");
					
		assertEquals("paquet devrait avoir 3 cartes", 60, p.getNbCartes());

                Carte c = p.getCarte(60);
		assertEquals("la carte 60 n'existe pas", null, c);
	}

	/**
	 * test ajoutCarteFin ok
	 */
	public void test05_ajoutCarteFin() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		p.ajouterCarteFin(new Carte("Événement test:2999"));

		assertEquals("paquet devrait avoir 61 cartes", 61, p.getNbCartes());
		}

	/**
	 * test retirerCarte ok
	 */
	public void test06_retirerCarte() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		Carte c = p.retirerCarte(1);
		
		// test paquet
		assertEquals("paquet devrait avoir 59 cartes", 59, p.getNbCartes());
		assertEquals("première carte date -9000", -9000, p.getCarte(0).getDate());
		assertEquals("seconde carte date -548", -548, p.getCarte(1).getDate());
			
		// test carte retournée
		assertEquals("carte retirée a pour date -200", -200, c.getDate());
  
		
	}
	
	public void test07_ajouterCarte(){
		Paquet p = new Paquet("../cartes/timeline.txt");
		p.ajouterCarte(new Carte("test:1999"),30);
		
		assertEquals("paquet devrait avoir 61 cartes", 61, p.getNbCartes());
	}

	/**
	 * test ajouterCarte : la carte est juste après la place, et on récupère l'ancienne carte de cette place
	 */
	public void test08_ajouterCarte_place() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		Carte avant = p.getCarte(30);
		Carte c = new Carte("test:1999");

		assertEquals("la carte renvoyée est celle qui était à la place 30", avant, p.ajouterCarte(c, 30));
		assertEquals("la carte ajoutée est juste après la place 30", c, p.getCarte(31));
		assertEquals("la carte de la place 30 n'a pas bougé", avant, p.getCarte(30));
	}

	/**
	 * test ajouterCarte avec des places invalides
	 */
	public void test09_ajouterCarte_placeInvalide() {
		Paquet p = new Paquet("../cartes/timeline.txt");

		assertEquals("place -1 : null", null, p.ajouterCarte(new Carte("test:1999"), -1));
		assertEquals("place 60 : null", null, p.ajouterCarte(new Carte("test:1999"), 60));
		assertEquals("le paquet ne change pas", 60, p.getNbCartes());
	}

	/**
	 * test retirerCarte avec des places invalides
	 */
	public void test10_retirerCarte_placeInvalide() {
		Paquet p = new Paquet("../cartes/timeline.txt");

		assertEquals("place -1 : null", null, p.retirerCarte(-1));
		assertEquals("place 60 : null", null, p.retirerCarte(60));
		assertEquals("le paquet ne change pas", 60, p.getNbCartes());
	}

	/**
	 * test piocherHasard : la carte piochée n'est plus dans le paquet
	 */
	public void test11_piocherHasard() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		Carte c = p.piocherHasard();

		assertEquals("une carte est piochée", true, c != null);
		assertEquals("paquet devrait avoir 59 cartes", 59, p.getNbCartes());
	}

	/**
	 * test piocherHasard sur un paquet vide
	 */
	public void test12_piocherHasard_vide() {
		Paquet p = new Paquet();

		assertEquals("paquet vide : null", null, p.piocherHasard());
		assertEquals("paquet toujours vide", 0, p.getNbCartes());
	}

	/**
	 * test toString : une ligne par carte
	 */
	public void test13_toString() {
		Paquet p = new Paquet();
		p.ajouterCarteFin(new Carte("A:1000"));
		p.ajouterCarteFin(new Carte("B:2000"));

		assertEquals("une ligne par carte", "0. ??? -> A\n1. ??? -> B\n", p.toString());
	}
}