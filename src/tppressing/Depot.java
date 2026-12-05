/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Depot
 * 16/11/26
 */
package tppressing;
import java.time.LocalDateTime;

/**
 *
 * @author gyvid
 */
public class Depot {
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;
    
    public Depot(int num, Client client, Prestation prest, double prix,LocalDateTime dateD){
        this.num=num;
        this.client=client;
        this.prest=prest;
        this.prix=prix;
        this.dateD=dateD;
        this.dateR=null;
    }
    
    public LocalDateTime getDateD() {
        return dateD;
    }
    
    public String toString(){
        String s="Num : "+num+", "+client+", "+prest+", Prix : "+prix+"€, date de depot :"+dateD;
        if (dateR!=null){
            s+= ", Recupere le : "+dateR;
        }else{
            s+= ", Pas encore recupere"; 
        }
        return s;
    }
}
