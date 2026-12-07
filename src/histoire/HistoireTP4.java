package histoire;

import personnages.Commercant;
import personnages.Humain;
import personnages.Ronin;
import personnages.Yakuza;

public class HistoireTP4 {

	public static void main(String[] args) {
		Humain prof = new Humain("Prof", "kombucha", 54);
		afficher(prof, prof.direBonjour());
		afficher(prof, prof.acheter("une boisson", 12));
		afficher(prof, prof.boire());
		afficher(prof, prof.acheter("un jeu", 2));
		afficher(prof, prof.acheter("un kimono", 50));

		Commercant marco = new Commercant("Marco", 20);
		afficher(marco, marco.direBonjour());
		marco.seFaireExtorquer();
		marco.recevoir(15);
		afficher(marco, marco.boire());

		Yakuza yaku = new Yakuza("Yaku Le Noir", "whisky", 30, "Warsong");
		afficher(yaku, yaku.direBonjour());
		yaku.extorquer(marco);

		Ronin roro = new Ronin("Roro", "shochu", 60);
		afficher(roro, roro.direBonjour());
		roro.donner(marco);
		roro.provoquer(yaku);

		Ronin roninVaincu = new Ronin("Roro", "shochu", 54);
		Yakuza yakuzaVainqueur = new Yakuza("Yaku Le Noir", "whisky", 0, "Warsong", 4);
		roninVaincu.provoquer(yakuzaVainqueur);
	}

	private static void afficher(Humain humain, String texte) {
		for (String ligne : texte.split("\\R")) {
			System.out.println("(" + humain.getNom() + ") - " + ligne);
		}
	}
}
