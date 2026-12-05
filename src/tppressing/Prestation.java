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
    private char categorie;
    public Prestation(char categorie){
        this.categorie=categorie;
    }
    
    public String toString(){
        return "Categorie : "+categorie;
    }
}
