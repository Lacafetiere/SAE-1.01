import static libtest.Lanceur.lancer;
import static libtest.OutilTest.assertEquals;
import libtest.*;


/**
 * classe de test qui permet de verifier que la classe Paquet
 * fonctionne correctement
 */
public class TestPaquet {

	/**
	 * methode de lancement des tests
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		lancer(new TestPaquet(), args);
	}
	
	// TODO ecrire tests
	public void test1_constructeur() {
		Paquet paquet = new Paquet();
		assertEquals("paquet devrait avoir 0 carte", 0, paquet.getNbCartes());
	}

	/**
	 * test du constructeur parametres
	 */

	public void test_constructeurFichier(){
		Paquet p = new Paquet("../cartes/timeline.txt");
		Carte c = p.getCarte(8);
		
		//1711 -> L'invention du diapason
		assertEquals("Nom de la carte 9 du paquet non correct","L'invention du diapason",c.getNom());
		assertEquals("Date de la carte 9 du paquet non correct",1711,c.getDate());
	}

        /**
	 * test getCarte
	 */
	 
	
	public void test3_getCarte_ok() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		assertEquals("paquet devrait avoir 60 cartes", 60, p.getNbCartes());

                Carte c = p.getCarte(1);
		assertEquals("la carte 1 a pour date -200", -200, c.getDate());
	}

	/**
	 * test getCarte hors tableau
	 */
	public void test4_getCarte_horsTableau() {
		Paquet p = new Paquet("../cartes/timeline.txt");
					
		assertEquals("paquet devrait avoir 3 cartes", 60, p.getNbCartes());

                Carte c = p.getCarte(60);
		assertEquals("la carte 60 n'existe pas", null, c);
	}

	/**
	 * test ajoutCarteFin ok
	 */
	public void test5_ajoutCarteFin() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		p.ajouterCarteFin(new Carte("Evenement test:2999"));

		assertEquals("paquet devrait avoir 61 cartes", 61, p.getNbCartes());
		}

	/**
	 * test retirerCarte ok
	 */
	public void test6_retirerCarte() {
		Paquet p = new Paquet("../cartes/timeline.txt");
		Carte c = p.retirerCarte(1);
		
		// test paquet
		assertEquals("paquet devrait avoir 59 cartes", 59, p.getNbCartes());
		assertEquals("premiere carte date -9000", -9000, p.getCarte(0).getDate());
		assertEquals("seconde carte date -548", -548, p.getCarte(1).getDate());
			
		// test carte retournee
		assertEquals("carte retiree a pour date -200", -200, c.getDate());
  
		
	}
	
	public void test_ajouterCarte(){
		Paquet p = new Paquet("../cartes/timeline.txt");
		p.ajouterCarte(new Carte("test:1999"),30);
		
		assertEquals("paquet devrait avoir 61 cartes", 61, p.getNbCartes());
	}
}