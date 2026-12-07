package personnages;

public class Humain {
	private static final int TAILLE_MEMOIRE = 30;

	private String nom;
	private String boissonPrefere;
	private int money;
	protected int nbConnaissance;
	protected Humain[] memoire = new Humain[TAILLE_MEMOIRE];

	public Humain(String nom, String boisson, int money) {
		this.nom = nom;
		this.boissonPrefere = boisson;
		this.money = money;
	}

	public int getMoney() {
		return money;
	}

	public String getNom() {
		return nom;
	}

	public String direBonjour() {
		String texte = "Bonjour ! Je m'appelle " + getNom() + " et j'aime boire du " + boissonPrefere + ".";
		return parler(texte);
	}

	public String boire() {
		String texte = "Mmmm, un bon verre de " + boissonPrefere + " ! GLOUPS !";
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

	public void faireConnaissanceAvec(Humain autreHumain) {
		if (autreHumain == null) {
			throw new IllegalArgumentException("La personne rencontrée ne peut pas être null.");
		}
		afficher(direBonjour());
		autreHumain.repondre(this);
		memoriser(autreHumain);
	}

	public void listerConnaissance() {
		StringBuilder texte = new StringBuilder("Je connais beaucoup de monde dont : ");
		for (int i = 0; i < nbConnaissance; i++) {
			if (i > 0) {
				texte.append(", ");
			}
			texte.append(memoire[i].getNom());
		}
		afficher(texte.toString());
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
		for (String ligne : texte.split("\\R")) {
			System.out.println("(" + nom + ") - " + parler(ligne));
		}
	}

	protected void memoriser(Humain autreHumain) {
		if (nbConnaissance < memoire.length) {
			memoire[nbConnaissance] = autreHumain;
			nbConnaissance++;
			return;
		}
		for (int i = 0; i < memoire.length - 1; i++) {
			memoire[i] = memoire[i + 1];
		}
		memoire[memoire.length - 1] = autreHumain;
	}

	private void repondre(Humain autreHumain) {
		afficher(direBonjour());
		memoriser(autreHumain);
	}
}
