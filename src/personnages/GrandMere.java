package personnages;

import java.util.Random;

public class GrandMere extends Humain {
	private static final int TAILLE_MEMOIRE = 5;

	private final Random random = new Random();

	private enum TypeHumain {
		HABITANT("un habitant"),
		COMMERCANT("un commerçant"),
		RONIN("un ronin"),
		SAMOURAI("un samouraï"),
		TRAITRE("un traître"),
		YAKUZA("un yakuza"),
		GRAND_MERE("une grand-mère");

		private final String description;

		TypeHumain(String description) {
			this.description = description;
		}
	}

	public GrandMere(String nom, int money) {
		super(nom, "tisane", money);
		memoire = new Humain[TAILLE_MEMOIRE];
	}

	@Override
	protected void memoriser(Humain autreHumain) {
		if (nbConnaissance == memoire.length) {
			afficher("Oh ma tête ! Je ne peux plus retenir le nom d'une personne supplémentaire !");
			return;
		}
		super.memoriser(autreHumain);
	}

	private String humainHasard() {
		TypeHumain[] types = TypeHumain.values();
		return types[random.nextInt(types.length)].description;
	}

	public void ragoter() {
		for (int i = 0; i < nbConnaissance; i++) {
			Humain connaissance = memoire[i];
			if (connaissance instanceof Traitre) {
				afficher("Je sais que " + connaissance.getNom() + " est un traître. Petit chenapan !");
			} else {
				afficher("Je crois que " + connaissance.getNom() + " est " + humainHasard());
			}
		}
	}
}
