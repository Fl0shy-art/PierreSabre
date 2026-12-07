package personnages;

public class Yakuza extends Humain {
	private String clan;
	private int reputation;

	public Yakuza(String nom, String boisson, int money, String clan) {
		this(nom, boisson, money, clan, 0);
	}

	public Yakuza(String nom, String boisson, int money, String clan, int reputation) {
		super(nom, boisson, money);
		this.clan = clan;
		this.reputation = reputation;
	}

	public String getClan() {
		return clan;
	}

	public int getReputation() {
		return reputation;
	}

	@Override
	public String direBonjour() {
		return super.direBonjour() + System.lineSeparator() + "Mon clan est celui de " + clan + ".";
	}

	public void extorquer(Commercant victime) {
		afficher("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		afficher(victime.getNom() + ", si tu tiens à la vie donne moi ta bourse !");
		int argentExtorque = victime.seFaireExtorquer();
		gagnerArgent(argentExtorque);
		reputation++;
		afficher("J'ai piqué les " + argentExtorque + " sous de " + victime.getNom()
				+ ", ce qui me fait " + getMoney() + " sous dans ma poche. Hi ! Hi !");
	}

	public int perdre() {
		int argentPerdu = getMoney();
		perdreArgent(argentPerdu);
		reputation--;
		afficher("J’ai perdu mon duel et mes " + argentPerdu
				+ " sous, snif... J'ai déshonoré le clan de " + clan + ".");
		return argentPerdu;
	}

	public void gagner(int gain) {
		gagnerArgent(gain);
		reputation++;
		afficher("Ce ronin pensait vraiment battre " + getNom() + " du clan de " + clan
				+ " ? Je l'ai dépouillé de ses " + gain + " sous.");
	}
}
