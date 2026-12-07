package personnages;

public class Ronin extends Humain {
	private int honneur;

	public Ronin(String nom, String boisson, int money) {
		super(nom, boisson, money);
		this.honneur = 1;
	}

	public int getHonneur() {
		return honneur;
	}

	public void donner(Commercant beneficiaire) {
		int don = getMoney() / 10;
		perdreArgent(don);
		afficher(beneficiaire.getNom() + " prend ces " + don + " sous.");
		beneficiaire.recevoir(don);
	}

	public void provoquer(Yakuza adversaire) {
		afficher("Je t'ai retrouvé vermine, tu vas payer pour ce que tu as fait à ce pauvre marchand!");
		if (2 * getHonneur() >= adversaire.getReputation()) {
			afficher("Je t’ai eu petit yakusa!");
			gagnerArgent(adversaire.perdre());
			honneur++;
		} else {
			int argentPerdu = getMoney();
			perdreArgent(argentPerdu);
			honneur--;
			afficher("J'ai perdu contre ce yakuza, mon honneur et ma bourse en ont pris un coup.");
			adversaire.gagner(argentPerdu);
		}
	}
}
