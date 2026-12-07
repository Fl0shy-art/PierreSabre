package personnages;

public class Samourai extends Ronin {
	private final String nomSeigneur;

	public Samourai(String nomSeigneur, String nom, String boisson, int money) {
		super(nom, boisson, money);
		this.nomSeigneur = nomSeigneur;
	}

	@Override
	public String direBonjour() {
		return super.direBonjour() + System.lineSeparator()
				+ "Je suis fier de servir le seigneur " + nomSeigneur + ".";
	}

	public String boire(String boisson) {
		return parler("Qu'est-ce que je vais choisir comme boisson ? Tiens je vais prendre du " + boisson + ".");
	}
}
