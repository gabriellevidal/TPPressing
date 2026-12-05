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
    
    public boolean getRepassage(){
        return repassage;
    }
    
    public double detachage(double[][] tabTarifs) {
        return 0;
    }
    
    public double nettoyage(double[][] tabTarifs){
        double prix = super.nettoyage(tabTarifs);
        if (repassage){
            prix += tabTarifs[3][indiceCategorie()];
        }
        return prix;
    }
    
    public String versFichier(){
        return super.versFichier()+" : "+repassage;
    }
    
    public String toString(){
        String s= " Express, "+super.toString();
        if (repassage){
            s+=" avec repassage";
        }else{
            s+=" sans repassage";
        }
        return s;
    }
}
