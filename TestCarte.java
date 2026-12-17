import static libtest.Lanceur.lancer;
import static libtest.OutilTest.assertEquals;
import libtest.*;

/**
 * classe de test qui permet de vérifier que la classe Carte
 * fonctionne correctement
 */
public class TestCarte {

	/**
	 * méthode de lancement des tests
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		lancer(new TestCarte(), args);
	}
	
	/*
	Test du constructeur avec une date<0 et une date>0
	*/
	public static void test01_constructeur(){
		String test = new String("Bombe sur Hiroshima:1945");
		String testN = new String("L’invention du papier:-200");
		
		Carte TC = new Carte(test);
		Carte TCN = new Carte(testN);
		
		assertEquals("Problème avec le nom de la carte positif", "Bombe sur Hiroshima",TC.getNom());
		assertEquals("Problème avec la date de la carte positif", 1945,TC.getDate());
		assertEquals("Problème avec la date de la carte négatif", -200,TCN.getDate());
		assertEquals("Problème avec le nom de la carte négatif", "L’invention du papier",TCN.getNom());
	}
	
	/*
	Test du toString avec une date<0 et une date>0
	*/
	public static void test02_toString(){
		String test = new String("Bombe sur Hiroshima:1945");
		String testN = new String("L’invention du papier:-200");
		
		Carte TC = new Carte(test);
		Carte TCN = new Carte(testN);
		
		assertEquals("Problème de toString avec carte positif", "??? -> Bombe sur Hiroshima", TC.toString());
		assertEquals("Problème de toString avec carte négatif", "??? -> L’invention du papier", TCN.toString());
		
		TC.setVisible();
		TCN.setVisible();
		
		assertEquals("Problème de toString avec carte positif", "1945 -> Bombe sur Hiroshima", TC.toString());
		assertEquals("Problème de toString avec carte négatif", "-200 -> L’invention du papier", TCN.toString());
	}
	// #######################################
	// ##  tests à écrire
	// #######################################

	// .......................................
	// .......................................
	// .......................................

}
