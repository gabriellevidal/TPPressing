/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Etablissement
 * 16/11/26
 */
package tppressing;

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
        System.out.println("Nombre de Clients : "+nbreClients+ " :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i]);
        }
        System.out.println("Nombre de depots : "+nbreDepots+ " :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i]);
        }
        
        String[] phases = {"Lavage", "Séchage", "Détachage", "Repassage"};
        System.out.println("Tarifs :");
        for (int i = 0; i < tabTarifs.length; i++) {
            System.out.print(phases[i] + " ");
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + " ");
            }
            System.out.println();
        }
    }
}
