/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Depot
 * 16/11/26
 */
package tppressing;
import java.time.LocalDateTime;
import java.util.Locale;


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
    
     public int getNum() {
        return num;
    }

    public Client getClient() {
        return client;
    }

    public Prestation getPrest() {
        return prest;
    }

    public double getPrix() {
        return prix;
    }
    
    public LocalDateTime getDateR() {
        return dateR;
    }
    
    public LocalDateTime getDateD() {
        return dateD;
    }
    
    public boolean estRetire() {
        return dateR!=null;
    }
    
    public void retirer(){
        dateR = LocalDateTime.now().withSecond(0).withNano(0);
    }
    
    public String versFichier(){
        String s = num+" : "+dateD;
        if (dateR!=null){
            s += " : "+dateR;
        }
        s += "\n"+client.getNom()+" : "+client.getTel();
        s += "\n"+prest.versFichier()+" : "+String.format(Locale.US,"%.2f",prix);
        return s;
    }
    
    public String toString(){
        String s="Num : "+num+", "+client+", "+prest+", Prix : "+prix+"euros, date de depot :"+dateD;
        if (dateR!=null){
            s+= ", Recupere le : "+dateR;
        }else{
            s+= ", Pas encore recupere"; 
        }
        return s;
    }
}
