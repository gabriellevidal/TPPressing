/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Prestation Express
 * 16/11/26
 */
package tppressing;

/**
 *
 * @author gyvid
 */
public class PrestationExpress extends Prestation {
    private boolean repassage;
    public PrestationExpress(char categorie, boolean repassage){
        super(categorie);
        this.repassage=repassage;
    }
    public String toString(){
        String s= super.toString()+" Express";
        if (repassage){
            s+=" avec repassage";
        }else{
            s+=" sans repassage";
        }
        return s;
    }
}
