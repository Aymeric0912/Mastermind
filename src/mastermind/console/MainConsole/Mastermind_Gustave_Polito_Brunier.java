/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind.console.MainConsole;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.*;

/**
 *
 * @author benja
 */
public class Mastermind_Gustave_Polito_Brunier {

    /**
     */
        
     

    public static void afficherLigne(int numero, Essai essai) {
        if (essai == null) {
            System.out.println(numero + "\t. . . .\t-\t-");
        } else {
            String code = essai.getProposition().getCode().replace("", " ").trim();
            System.out.println(numero + "\t" + code + "\t"
                    + essai.getResultat().getBienPlaces() + "\t"
                    + essai.getResultat().getMalPlaces());
        }
    }

    static void afficherPlateau(Partie partie) {
        System.out.println("Essai\tProposition\tBP\tMP");
        for (int i = 0; i < 10; i++) {
            afficherLigne(i + 1, i < partie.getNombreEssais() ? partie.getEssai(i) : null);
        }
    }

    public static void main(String[] args) {
        boolean demo = args.length > 0 && args[0].replace("–", "-").equals("-demo");
        Partie partie = new Partie(demo ? new Combinaison("RBRV")
                : Combinaison.tirer(new Random()));
        Scanner clavier = new Scanner(System.in);

        while (true) {
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais());
            if (partie.estTerminee()) {
                System.out.println(partie.getEtat().equals("gagnee")
                        ? "Victoire en " + partie.getNombreEssais() + " essai(s) !" : "Perdu !");
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }
            System.out.print("Couleurs : R, B, V, J, O, M. Entrez quatre couleurs : ");
            if (!clavier.hasNextLine()) {
                break;
            }
            if (!partie.proposer(clavier.nextLine())) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
    }
}

