package mastermind.modele;

import java.util.Random;
import static mastermind.modele.Combinaison.COULEURS;
import static mastermind.modele.Combinaison.normaliser;
import static mastermind.modele.Evaluateur.evaluer;

public class Verification {

    public static void main(String[] args) {

        // Test 1 : repérer les couleurs autorisées
        // Attendu : R, M, 1, 5, -1
        System.out.println("--- Couleurs autorisées ---");
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        // Test 2 : accepter ou refuser
        // Attendu : true, true, false, false, false, false
        System.out.println("--- estValide ---");
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R ?RV"));
        System.out.println(Combinaison.estValide(""));

        // Test 3 : lire les positions
        // Attendu : R B R V
        System.out.println("--- Positions ---");
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " "
                + c.couleurA(2) + " " + c.couleurA(3));

        // Test 4 : reproduire un tirage
        // Attendu : true / true
        System.out.println("--- Tirage reproductible ---");
        Random g1 = new Random(12);
        Random g2 = new Random(12);
        Combinaison t1 = Combinaison.tirer(g1);
        Combinaison t2 = Combinaison.tirer(g2);
        System.out.println(t1.getCode().equals(t2.getCode())
                + " / " + Combinaison.estValide(t1.getCode()));
        
        
        Combinaison secret = new Combinaison("RBRV");
        Combinaison proposition = new Combinaison("BRRR");
        Evaluateur.evaluer(secret, proposition);

java.util.ArrayList<Essai> liste = new java.util.ArrayList<>();
for (String p : new String[]{"JJOO", "RRRR", "BRRR"}) {
    Combinaison prop = new Combinaison(p);
    liste.add(new Essai(prop, Evaluateur.evaluer(secret, prop)));
}
Essai e = liste.get(1);
System.out.println(e.getProposition().getCode() + " / "
        + e.getResultat().getBienPlaces() + " / " + e.getResultat().getMalPlaces());
// est attendu : RRRR / 2 / 0  


Partie p = new Partie(new Combinaison("RBRV"));
System.out.println(p.getSecretRevele());                       // ????
System.out.println(p.proposer("XYZ") + " / " + p.getNombreEssais());     // false / 0
System.out.println(p.proposer("b r r r") + " / " + p.getNombreEssais()); // true / 1

Partie g = new Partie(new Combinaison("RBRV"));
for (int i = 0; i < 9; i++) g.proposer("JJOO");
g.proposer("RBRV");
System.out.println(g.getEtat() + " / " + g.getNombreEssais() + " / " + g.getSecretRevele());
System.out.println(g.proposer("JJOO") + " / " + g.getNombreEssais()); // false / 10
    }
    }

