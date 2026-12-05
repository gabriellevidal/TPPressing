/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Prestation Standard
 * 16/11/26
 */
package tppressing;

/**
 *
 * @author gyvid
 */
public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie){
        super(categorie);
    }

    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][indiceCategorie()];
    }

    // Le repassage est toujours inclus dans une prestation standard.
    public double nettoyage(double[][] tabTarifs){
        return detachage(tabTarifs) + super.nettoyage(tabTarifs) + tabTarifs[3][indiceCategorie()];
    }

    public String toString(){
        return " Standard, "+super.toString();
    }
}