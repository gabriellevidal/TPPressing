/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Prestation
 * 16/11/26
 */
package tppressing;

/**
 *
 * @author gyvid
 */
public class Prestation {
    private char categorie; // A (léger), B (poids moyen) ou C (lourd)

    public Prestation(char categorie){
        this.categorie=categorie;
    }

    // Convertit la catégorie (A, B, C) en indice de colonne (0, 1, 2).
    protected int indiceCategorie() {
        return categorie - 'A';
    }

    public double lavage(double[][] tabTarifs){
        return tabTarifs[0][indiceCategorie()];
    }

    public double sechage(double[][] tabTarifs){
        return tabTarifs[1][indiceCategorie()];
    }

    // Pas de détachage dans une prestation de base : renvoie 0.
    // Redéfinie dans PrestationStandard et PrestationIntensive.
    public double detachage(double[][] tabTarifs){
        return 0;
    }

    public double nettoyage(double[][] tabTarifs){
        return lavage(tabTarifs) + sechage(tabTarifs);
    }

    public String toString(){
        return "categorie : "+categorie;
    }
}