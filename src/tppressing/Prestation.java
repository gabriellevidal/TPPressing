/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Prestation
 * 27/11/26
 */
package tppressing;

/**
 *
 * @author gyvid
 */
public abstract class Prestation {

    private char categorie; // A (léger), B (poids moyen) ou C (lourd)

    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    protected int indiceCategorie() {
        return categorie - 'A';
    }

    public char getCategorie() {
        return categorie;
    }

    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][indiceCategorie()];
    }

    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][indiceCategorie()];
    }

    public abstract double detachage(double[][] tabTarifs);

    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs);
    }

    public String versFichier() {
        return "" + categorie;
    }

    public String toString() {
        return "categorie : " + categorie;
    }

}
