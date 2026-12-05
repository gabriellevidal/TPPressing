/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Client
 * 27/11/26
 */
package tppressing;

/**
 *
 * @author gyvid
 */
public class Client {
    private String nom,tel,email;
    public Client (String nom, String tel){
        this.nom=nom;
        this.tel=tel;
        this.email=null;
    }
    
    public Client(String nom, String tel, String email){
        this(nom,tel);
        this.email=email;
    }
    
    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email=email;
    }
    
    public boolean placerApres(Client autre){
        int compare = nom.compareTo(autre.nom);
        if (compare != 0) {
            return compare>0;
        }
        return tel.compareTo(autre.tel)>0;
    }
    
    public String versFichier(){
        String s=nom+" : "+tel;
        if(email!=null){
            s +=" : "+email;
        }
        return s;
    }
        
    public String toString(){
        String s= "nom : "+ nom+",tel : "+tel;
        if (email!= null){
            s+=", email : "+email;
        }
        return s;
    }
}
