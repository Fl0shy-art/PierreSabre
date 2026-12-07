package personnages;

import java.util.Random;

public class Traitre extends Samourai {
	private static final int NIVEAU_TRAITRISE_MAX = 3;

	private final Random random = new Random();
	private int niveauTraitrise;

	public Traitre(String nomSeigneur, String nom, String boisson, int money) {
		super(nomSeigneur, nom, boisson, money);
	}

	@Override
	public String direBonjour() {
		return super.direBonjour() + System.lineSeparator()
				+ "Mais je suis un traître et mon niveau de traîtrise est : " + niveauTraitrise + ". Chut !";
	}

	public void ranconner(Commercant commercant) {
		if (commercant == null) {
			throw new IllegalArgumentException("Le commerçant ne peut pas être null.");
		}
		if (niveauTraitrise >= NIVEAU_TRAITRISE_MAX) {
			afficher("Mince je ne peux plus rançonner personne sinon un samouraï risque de me démasquer !");
			return;
		}

		int argentRanconne = commercant.getMoney() * 2 / 10;
		commercant.perdreArgent(argentRanconne);
		gagnerArgent(argentRanconne);
		niveauTraitrise++;

		afficher("Si tu veux ma protection contre les Yakuzas, il va falloir payer ! Donne-moi "
				+ argentRanconne + " sous ou gare à toi !");
		commercant.afficher("Tout de suite grand " + getNom() + ".");
	}

	public void faireLeGentil() {
		if (nbConnaissance == 0) {
			afficher("Je ne peux faire ami ami avec personne car je ne connais personne ! Snif.");
			return;
		}

		Humain ami = memoire[random.nextInt(nbConnaissance)];
		int don = getMoney() / 20;
		afficher("Il faut absolument remonter ma cote de confiance. Je vais faire ami ami avec "
				+ ami.getNom() + ".");
		afficher("Bonjour l'ami ! Je voudrais vous aider en vous donnant " + don + " sous.");
		ami.gagnerArgent(don);
		perdreArgent(don);
		ami.afficher("Merci " + getNom() + ". Vous êtes quelqu'un de bien.");

		if (niveauTraitrise > 0) {
			niveauTraitrise--;
		}
	}
}
