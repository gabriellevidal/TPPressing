/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Prestation Intensive
 * 27/11/26
 */
package tppressing;

/**
 *
 * @author gyvid
 */
public class PrestationIntensive extends PrestationStandard {
    private int typeTache;//1:sueur, 2:vin, 3:graisse, 4:encre
    private static final double[] MAJORATIONS={0.10,0.20,0.30,0.40};
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache=typeTache;
    }
    
    public int getTypeTache() {
        return typeTache;
    }
    
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }
    
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }
    
    public String versFichier(){
        return super.versFichier()+" : "+typeTache;
    }
    
    public String toString(){
        String[] taches={"sueur","vin","graisse","encre"};
        return " Intensive"+ super.toString()+", tache de :"+taches[typeTache -1];
    }
}
