/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Etablissement
 * 27/11/26
 */
package tppressing;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;

/**
 *
 * @author gyvid
 */
public class Etablissement {

    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 400;
    private static final String FICH_CLIENTS = "FichierClients.txt";
    private static final String FICH_DEPOTS = "FichierDepots.txt";

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
        this.tabTarifs = tabTarifs;
    }

    public void afficher() {
        System.out.println("Etablissement :" + nom);
        System.out.println("Nombre de Clients : " + nbreClients);
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i]);
        }
        System.out.println("Nombre de depots : " + nbreDepots);
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }

        System.out.println("");
        String[] phases = {"Lavage", "Sechage", "Detachage", "Repassage"};
        System.out.println("Tarifs :");
        for (int i = 0; i < tabTarifs.length; i++) {
            System.out.print(phases[i] + " ");
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + " ");
            }
            System.out.println();
        }
    }

    public Client ajouter(String nom, String tel) {
        return ajouter(nom, tel, null);
    }

    public Client ajouter(String nom, String tel, String email) {
        Client c = rechercher(nom, tel);
        if (c != null) {
            if (email != null && c.getEmail() == null) {
                c.setEmail(email);
            }
            return c;
        }
        if (nbreClients >= MAX_CLIENTS) {
            return null;
        }
        c = new Client(nom, tel, email);
        int i = nbreClients;
        while (i > 0 && tabClients[i - 1].placerApres(c)) {
            tabClients[i] = tabClients[i - 1];
            i--;
        }
        tabClients[i] = c;
        nbreClients++;
        return c;
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    private int numeroSuivant() {
        int max = 0;
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getNum() > max) {
                max = tabDepots[i].getNum();
            }
        }
        return max + 1;
    }

    private void insererDepot(Depot d) {
        int i = nbreDepots;
        while (i > 0 && tabDepots[i - 1].getDateD().isAfter(d.getDateD())) {
            tabDepots[i] = tabDepots[i - 1];
            i--;
        }
        tabDepots[i] = d;
        nbreDepots++;
    }

    private double ajouterDepot(Client client, Prestation prest) {
        if (client == null || nbreDepots >= MAX_DEPOTS) {
            return -1;
        }
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime dateD = LocalDateTime.now().withSecond(0).withNano(0);
        insererDepot(new Depot(numeroSuivant(), client, prest, prix, dateD));
        return prix;
    }

    public double ajouter(Client client, char categorie, boolean repassage) {
        return ajouterDepot(client, new PrestationExpress(categorie, repassage));
    }

    public double ajouter(Client client, char categorie) {
        return ajouterDepot(client, new PrestationStandard(categorie));
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        return ajouterDepot(client, new PrestationIntensive(categorie, typeTache));
    }

    public void deposer() {
        System.out.print("Nom du client : ");
        String nomC = TPPressing.CLAVIER.nextLine();
        System.out.print("Numero de telephone : ");
        String tel = TPPressing.CLAVIER.nextLine();

        Client c = rechercher(nomC, tel);
        if (c == null) {
            System.out.println("Nouveau client enregistre");
            System.out.print("Adresse electronique (laisser vide si aucune) : ");
            String email = TPPressing.CLAVIER.nextLine();
            if (email.equals("")) {
                c = ajouter(nomC, tel);
            } else {
                c = ajouter(nomC, tel, email);
            }
            if (c == null) {
                System.out.println("Impossible d'ajouter ce client, l'etablissement est complet.");
                return;
            }
        } else {
            System.out.println("Client deja connu : " + c);
        }

        int choix = -1;
        double total = 0;
        while (choix != 0) {
            System.out.println("");
            System.out.println("Type de prestation : 1 express, 2 standard, 3 intensive, 0 fin du depot");
            System.out.print("Votre choix : ");
            choix = TPPressing.lireEntier(0, 3);
            if (choix != 0) {
                System.out.println("Les categories de vetements sont distingues :");
                System.out.println("A (leger), B (poids moyen) et C (vetement lourds ou structures)" );
                System.out.print("Categorie du vetement (A, B ou C) : ");
                char categorie = TPPressing.lireCategorie();
                double prix;
                if (choix == 1) {
                    System.out.print("Faut-il repasser le vetement (oui/non) ? ");
                    boolean repassage = TPPressing.lireOuiNon();
                    prix = ajouter(c, categorie, repassage);
                } else if (choix == 2) {
                    prix = ajouter(c, categorie);
                } else {
                    System.out.println("Type de tache : 1 sueur, 2 vin, 3 graisse, 4 encre");
                    System.out.print("Votre choix : ");
                    int typeTache = TPPressing.lireEntier(1, 4);
                    prix = ajouter(c, categorie, typeTache);
                }
                if (prix < 0) {
                    System.out.println("Depot impossible, le nombre maximal de depots est atteint.");
                    choix = 0;
                } else {
                    total += prix;
                    System.out.println("Prix de cette prestation : " + prix + " euros");
                }
            }
        }
        System.out.println("Montant total du depot : " + total + " euros");
    }

    public void retirer() {
        System.out.print("Nom du client : ");
        String nomC = TPPressing.CLAVIER.nextLine();
        System.out.print("Numero de telephone : ");
        String tel = TPPressing.CLAVIER.nextLine();

        Client c = rechercher(nomC, tel);
        if (c == null) {
            System.out.println("Aucun client ne correspond a ce nom et a ce numero.");
            return;
        }

        int nbre = 0;
        double total = 0;
        System.out.println("Vetements a recuperer :");
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == c && !tabDepots[i].estRetire()) {
                System.out.println(tabDepots[i]);
                total += tabDepots[i].getPrix();
                nbre++;
            }
        }
        if (nbre == 0) {
            System.out.println("Aucun vetement en attente pour ce client.");
            return;
        }
        System.out.println("Montant total a regler : " + total + " euros");

        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == c && !tabDepots[i].estRetire()) {
                tabDepots[i].retirer();
            }
        }
        System.out.println(nbre + " vetement(s) enregistre(s) comme recupere(s).");
    }

    public void lister(LocalDate dateD) {
        System.out.println("Depots effectues le " + dateD + " :");
        int nbre = 0;
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) {
                System.out.println(tabDepots[i]);
                nbre++;
            }
        }
        if (nbre == 0) {
            System.out.println("Aucun depot a cette date.");
        }
    }

    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client c = rechercher(nom, tel);
        if (c == null) {
            System.out.println("Aucun client ne correspond a ce nom et a ce numero.");
            return;
        }
        System.out.println("Depots de " + c + " entre le " + dateDeb + " et le " + dateFin + " :");
        int nbre = 0;
        for (int i = 0; i < nbreDepots; i++) {
            LocalDate d = tabDepots[i].getDateD().toLocalDate();
            if (tabDepots[i].getClient() == c && !d.isBefore(dateDeb) && !d.isAfter(dateFin)) {
                System.out.println(tabDepots[i]);
                nbre++;
            }
        }
        if (nbre == 0) {
            System.out.println("Aucun depot sur cette periode.");
        }
    }

    public void versFichierClients() {
        try {
            FileWriter fich = new FileWriter(FICH_CLIENTS);
            for (int i = 0; i < nbreClients; i++) {
                fich.write(tabClients[i].versFichier() + "\n");
            }
            fich.close();
            System.out.println(nbreClients + " client(s) sauvegarde(s) dans " + FICH_CLIENTS);
        } catch (IOException e) {
            System.out.println("Erreur lors de l'ecriture du fichier des clients : " + e.getMessage());
        }
    }

    public void depuisFichierClients() {
        try {
            FileReader fich = new FileReader(FICH_CLIENTS);
            BufferedReader lecteur = new BufferedReader(fich);
            String ligne = lecteur.readLine();
            while (ligne != null) {
                String[] champs = ligne.split(" : ");
                if (champs.length == 2) {
                    ajouter(champs[0], champs[1]);
                } else if (champs.length == 3) {
                    ajouter(champs[0], champs[1], champs[2]);
                }
                ligne = lecteur.readLine();
            }
            lecteur.close();
            fich.close();
            System.out.println(nbreClients + " client(s) charge(s) depuis " + FICH_CLIENTS);
        } catch (IOException e) {
            System.out.println("Aucun fichier de clients existant, demarrage avec un etablissement vide.");
        }
    }

    public void versFichierDepots() {
        try {
            FileWriter fich = new FileWriter(FICH_DEPOTS);
            for (int i = 0; i < nbreDepots; i++) {
                fich.write(tabDepots[i].versFichier() + "\n");
            }
            fich.close();
            System.out.println(nbreDepots + " depot(s) sauvegarde(s) dans " + FICH_DEPOTS);
        } catch (IOException e) {
            System.out.println("Erreur lors de l'ecriture du fichier des depots : " + e.getMessage());
        }
    }

    public void depuisFichierDepots() {
        try {
            FileReader fich = new FileReader(FICH_DEPOTS);
            BufferedReader lecteur = new BufferedReader(fich);
            String ligne = lecteur.readLine();
            while (ligne != null) {
                String[] l1 = ligne.split(" : ");
                int num = Integer.parseInt(l1[0]);
                LocalDateTime dateD = LocalDateTime.parse(l1[1]);
                LocalDateTime dateR = null;
                if (l1.length > 2) {
                    dateR = LocalDateTime.parse(l1[2]);
                }

                String[] l2 = lecteur.readLine().split(" : ");
                Client c = rechercher(l2[0], l2[1]);
                if (c == null) {
                    c = ajouter(l2[0], l2[1]);
                }

                String[] l3 = lecteur.readLine().split(" : ");
                char categorie = l3[0].charAt(0);
                Prestation p;
                double prix;
                if (l3.length == 2) {
                    p = new PrestationStandard(categorie);
                    prix = Double.parseDouble(l3[1]);
                } else if (l3[1].equals("true") || l3[1].equals("false")) {
                    p = new PrestationExpress(categorie, Boolean.parseBoolean(l3[1]));
                    prix = Double.parseDouble(l3[2]);
                } else {
                    p = new PrestationIntensive(categorie, Integer.parseInt(l3[1]));
                    prix = Double.parseDouble(l3[2]);
                }

                if (nbreDepots < MAX_DEPOTS) {
                    insererDepot(new Depot(num, c, p, prix, dateD));
                }
                ligne = lecteur.readLine();
            }
            lecteur.close();
            fich.close();
            System.out.println(nbreDepots + " depot(s) charge(s) depuis " + FICH_DEPOTS);
        } catch (IOException e) {
            System.out.println("Aucun fichier de depots existant, demarrage sans depot enregistre.");
        }
    }
}
