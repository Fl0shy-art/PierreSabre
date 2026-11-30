package personnages;
import java.util.Random;

public class Humain {
	private String nom ;
	private String favorite_drink;
	private int money;
	
	public Humain(String nom, String boisson, int money){
		this.nom = nom;
		this.favorite_drink = boisson;
		this.money = money;
		
	}
	
	public int getMoney() {
		return money;
	}
	public String getNom() {
		return nom;
	}
	
	public String direBonjour() {
		String texte = "Bonjour ! Je m'appelle " + getNom() + " et j'aime boire du " + favorite_drink;
		return parler(texte);
	}
	
	public String boire() {
		String texte = "Mmmm, un bon verre de " + favorite_drink+ " ! GLOUPS !";
		return parler(texte);
	}
	
	public String acheter(String bien, int prix) {
		String texte = "J'ai " + money + " sous" ;
	}
	
	public String gagnerArgent(int gain) {
		//to do
	}
	
	public String perdreArgent(int perte) {
		//to do
	}
	
	private String parler(String texte) {
		return texte;
	}

}
