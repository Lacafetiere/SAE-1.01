import static libtest.Lanceur.lancer;
import static libtest.OutilTest.assertEquals;
import libtest.*;

/**
 * classe de test qui permet de verifier que la classe Carte
 * fonctionne correctement
 */
public class TestCarte {

	/**
	 * methode de lancement des tests
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		lancer(new TestCarte(), args);
	}
	
	/*
	Test du constructeur avec une date<0 et une date>0
	*/
	public static void testConstructeur(){
		String test = new String("Bombe sur Horishima:1945");
		String testN = new String("L’invention du papier:-200");
		
		Carte TC = new Carte(test);
		Carte TCN = new Carte(testN);
		
		assertEquals("Probleme avec le nom de la carte positif", "Bombe sur Horishima",TC.getNom());
		assertEquals("Probleme avec la date de la carte positif", 1945,TC.getDate());
		assertEquals("Probleme avec la date de la carte negatif", -200,TCN.getDate());
		assertEquals("Probleme avec le nom de la carte négatif", "L’invention du papier",TCN.getNom());
	}
	
	/*
	Test du toStrign avec une dateune date<0 et une date>0
	*/
	public static void testToString(){
		String test = new String("Bombe sur Horishima:1945");
		String testN = new String("L’invention du papier:-200");
		
		Carte TC = new Carte(test);
		Carte TCN = new Carte(testN);
		
		assertEquals("Probleme de toString avec carte positif", "???? -> Bombe sur Horishima", TC.toString());
		assertEquals("Probleme de toString avec carte négatif", "???? -> L’invention du papier", TCN.toString());
		
		TC.setVisible();
		TCN.setVisible();
		
		assertEquals("Probleme de toString avec carte positif", "1945 -> Bombe sur Horishima", TC.toString());
		assertEquals("Probleme de toString avec carte négatif", "-200 -> L’invention du papier", TCN.toString());
	}
	// #######################################
	// ##  tests a ecrire
	// #######################################

	// .......................................
	// .......................................
	// .......................................

}
