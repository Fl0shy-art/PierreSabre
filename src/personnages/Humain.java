package personnages;

public class Humain {
	private String nom;
	private String favorite_drink;
	private int money;

	public Humain(String nom, String boisson, int money) {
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
		String texte = "Bonjour ! Je m'appelle " + getNom() + " et j'aime boire du " + favorite_drink + ".";
		return parler(texte);
	}

	public String boire() {
		String texte = "Mmmm, un bon verre de " + favorite_drink + " ! GLOUPS !";
		return parler(texte);
	}

	public String acheter(String bien, int prix) {
		String texte;
		if (money >= prix) {
			texte = "J'ai " + money + " sous en poche. Je vais pouvoir m'offrir " + bien + " à " + prix + " sous";
			perdreArgent(prix);
		} else {
			texte = "Je n'ai plus que " + money + " sous en poche. Je ne peux même pas m'offrir " + bien + " à "
					+ prix + " sous.";
		}
		return parler(texte);
	}

	protected void gagnerArgent(int gain) {
		money += gain;
	}

	protected void perdreArgent(int perte) {
		money -= perte;
	}

	protected String parler(String texte) {
		return texte;
	}

	protected void afficher(String texte) {
		System.out.println("(" + nom + ") - " + parler(texte));
	}
}
