package personnages;

public class Commercant extends Humain {

	public Commercant(String nom, int money) {
		super(nom, "thé", money);
	}

	public int seFaireExtorquer() {
		int argentExtorque = getMoney();
		perdreArgent(argentExtorque);
		afficher("J'ai tout perdu! Le monde est trop injuste...");
		return argentExtorque;
	}

	public void recevoir(int argent) {
		gagnerArgent(argent);
		afficher(argent + " sous ! Je te remercie généreux donateur!");
	}
}
