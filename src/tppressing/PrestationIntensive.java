/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Prestation Intensive
 * 16/11/26
 */
package tppressing;

/**
 *
 * @author gyvid
 */
public class PrestationIntensive extends PrestationStandard {
    private int typeTache;
    private static final double[] MAJORATIONS={0.10,0.20,0.30,0.40};
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache=typeTache;
    }
    public String toString(){
        String[] taches={"sueur","vin","graisse","encre"};
        return super.toString()+" Intensive : tache de "+taches[typeTache -1];
    }
}
