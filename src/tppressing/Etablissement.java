/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Etablissement
 * 16/11/26
 */
package tppressing;
import java.time.LocalDateTime;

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
    private static final int MAX_CLIENTS=100;
    private static final int MAX_DEPOTS=400;

    public Etablissement(String nom,double[][] tabTarifs){
        this.nom=nom;
        this.nbreClients=0;
        this.nbreDepots=0;
        this.tabClients=new Client[MAX_CLIENTS];
        this.tabDepots=new Depot[MAX_DEPOTS];
        this.tabTarifs=tabTarifs;
    }

    public void afficher(){
        System.out.println("Etablissement :"+nom);
        System.out.println("Nombre de Clients : "+nbreClients);
        for (int i=0; i<nbreClients; i++) {
            System.out.println(tabClients[i]);
        }
        System.out.println("Nombre de depots : "+nbreDepots);
        for (int i=0; i<nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }

        System.out.println("");
        String[] phases = {"Lavage", "Sechage", "Detachage", "Repassage"};
        System.out.println("Tarifs :");
        for (int i=0; i<tabTarifs.length; i++) {
            System.out.print(phases[i] + " ");
            for (int j=0; j<tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + " ");
            }
            System.out.println();
        }
    }

    // ----- Gestion des clients -----

    public Client ajouter(String nom, String tel){
        return ajouter(nom,tel,null);
    }

    // Tableau maintenu trie par nom puis par telephone (insertion a la bonne place).
    public Client ajouter(String nom, String tel, String email){
        Client c = rechercher(nom, tel);
        if (c!=null){
            // Client deja present : on complete seulement l'email si besoin.
            if (email!=null && c.getEmail()==null){
                c.setEmail(email);
            }
            return c;
        }
        if (nbreClients>=MAX_CLIENTS){
            return null;
        }
        c = new Client(nom, tel, email);
        int i = nbreClients;
        while (i > 0 && tabClients[i-1].placerApres(c)) {
            tabClients[i] = tabClients[i-1];
            i--;
        }
        tabClients[i]=c;
        nbreClients++;
        return c;
    }

    public Client rechercher(String nom, String tel){
        for(int i=0; i<nbreClients; i++){
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    // ----- Gestion des depots -----

    // Methode commune aux trois ajouter : numerote et date le depot automatiquement,
    // l'insere en respectant l'ordre chronologique et retourne le prix.
    private double ajouterDepot(Client client, Prestation prest){
        if (client==null || nbreDepots>=MAX_DEPOTS){
            return -1;
        }
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime dateD = LocalDateTime.now();
        Depot d = new Depot(nbreDepots+1, client, prest, prix, dateD);
        int i = nbreDepots;
        while (i > 0 && tabDepots[i-1].getDateD().isAfter(dateD)) {
            tabDepots[i] = tabDepots[i-1];
            i--;
        }
        tabDepots[i] = d;
        nbreDepots++;
        return prix;
    }

    // Depot pour une prestation express.
    public double ajouter(Client client, char categorie, boolean repassage){
        return ajouterDepot(client, new PrestationExpress(categorie, repassage));
    }

    // Depot pour une prestation standard.
    public double ajouter(Client client, char categorie){
        return ajouterDepot(client, new PrestationStandard(categorie));
    }

    // Depot pour une prestation intensive.
    public double ajouter(Client client, char categorie, int typeTache){
        return ajouterDepot(client, new PrestationIntensive(categorie, typeTache));
    }
}