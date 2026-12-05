/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Gestion d'un pressing
 * 27/11/26
 */
package tppressing;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author gyvid
 */
public class TPPressing {

    public static final Scanner CLAVIER = new Scanner(System.in);

    public static void main(String[] args) {

        double[][] tarifs = {
            {8.00, 12.00, 14.00}, // lavage
            {4.00, 4.20, 4.40}, // séchage
            {3.00, 4.50, 5.25}, // détachage
            {5.00, 5.00, 8.00} // repassage
        };

        Etablissement etab = new Etablissement("Pressing", tarifs);

        System.out.println(" Les fichiers des clients : ");
        etab.depuisFichierClients();
        etab.depuisFichierDepots();

        int choix = -1;
        while (choix != 0) {
            System.out.println("");
            System.out.println("PRESSING : ");
            System.out.println("1 - Deposer un ou plusieurs vetements");
            System.out.println("2 - Recuperer des vetements");
            System.out.println("3 - Lister les depots d'une date");
            System.out.println("4 - Lister les depots d'un client entre deux dates");
            System.out.println("5 - Afficher l'etablissement");
            System.out.println("0 - Quitter");
            System.out.print("Votre choix : ");
            choix = lireEntier(0, 5);
            System.out.println("");

            if (choix == 1) {
                etab.deposer();
            } else if (choix == 2) {
                etab.retirer();
            } else if (choix == 3) {
                System.out.print("Date des depots (aaaa-mm-jj) : ");
                LocalDate date = lireDate();
                etab.lister(date);
            } else if (choix == 4) {
                System.out.print("Nom du client : ");
                String nomC = CLAVIER.nextLine();
                System.out.print("Numero de telephone : ");
                String tel = CLAVIER.nextLine();
                System.out.print("Date de debut (aaaa-mm-jj) : ");
                LocalDate dateDeb = lireDate();
                System.out.print("Date de fin (aaaa-mm-jj) : ");
                LocalDate dateFin = lireDate();
                etab.lister(nomC, tel, dateDeb, dateFin);
            } else if (choix == 5) {
                etab.afficher();
            }
        }

        System.out.println("");
        System.out.println("On garde les fichiers ");
        etab.versFichierClients();
        etab.versFichierDepots();
        System.out.println("Au revoir.");
    }

    public static int lireEntier(int min, int max) {
        int valeur = min - 1;
        boolean ok = false;
        while (!ok) {
            String saisie = CLAVIER.nextLine();
            try {
                valeur = Integer.parseInt(saisie.trim());
                ok = (valeur >= min && valeur <= max);
            } catch (NumberFormatException e) {
                ok = false;
            }
            if (!ok) {
                System.out.print("Saisie invalide, entrez un entier entre " + min + " et " + max + " : ");
            }
        }
        return valeur;
    }
 

    public static char lireCategorie() {
        char categorie = ' ';
        while (categorie != 'A' && categorie != 'B' && categorie != 'C') {
            String saisie = CLAVIER.nextLine().trim().toUpperCase();
            if (saisie.length() > 0) {
                categorie = saisie.charAt(0);
            }
            if (categorie != 'A' && categorie != 'B' && categorie != 'C') {
                System.out.print("Saisie invalide, entrez A, B ou C : ");
            }
        }
        return categorie;
    }

    public static boolean lireOuiNon() {
        boolean reponse = false;
        boolean ok = false;
        while (!ok) {
            String saisie = CLAVIER.nextLine().trim().toLowerCase();
            if (saisie.equals("oui") || saisie.equals("oui")) {
                reponse = true;
                ok = true;
            } else if (saisie.equals("non") || saisie.equals("non")) {
                reponse = false;
                ok = true;
            } else {
                System.out.print("Saisie invalide, repondez par oui ou non : ");
            }
        }
        return reponse;
    }

    public static LocalDate lireDate() {
        LocalDate date = null;
        while (date == null) {
            String saisie = CLAVIER.nextLine().trim();
            try {
                date = LocalDate.parse(saisie);
            } catch (Exception e) {
                System.out.print("Date invalide, utilisez le format aaaa-mm-jj : ");
            }
        }
        return date;
    }
}
