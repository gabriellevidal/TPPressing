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
    public  PrestationStandard(char categorie){
        super(categorie);
    }
    public String toString(){
        return super.toString()+" Strandard";
    }
}
