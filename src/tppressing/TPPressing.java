/* TPPressing
 * VIDAL Gabrielle
 * GERBER Apolline
 * Groupe EA
 * Gestion d'un pressing
 * 16/11/26
 */
package tppressing;
import java.time.LocalDateTime;
/**
 *
 * @author gyvid
 */
public class TPPressing {

    public static void main(String[] args) {
       Client c1,c2;
       c1=new Client("Gary", "06 66 66 66 66");
       System.out.println("1e Client : "+c1);
       c2=new Client("John", "07 77 66 66 66","john@gmail.com");
       System.out.println("2e Client : "+c2);
       
       System.out.println("");
       
       Prestation p1= new PrestationExpress('A',true);
       System.out.println("1e Prestation : "+p1);
       Prestation p2= new PrestationStandard('B');
       System.out.println("2e Prestation : "+p2);
       Prestation p3= new PrestationIntensive('C',1);
       System.out.println("3e Prestation : "+p3);
       
       System.out.println("");
       Depot d1 = new Depot(1, c1, p1, 5, LocalDateTime.of(2026, 8, 12, 10, 0));
       Depot d2 = new Depot(2, c2, p2, 10, LocalDateTime.now());
       System.out.println("1e depot : \n"+d1);
       System.out.println("2e depot : \n"+d2);
       
       double[][] tarifs={
            {8.00, 12.00, 14.00},   // lavage
            {4.00,  4.20,  4.40},   // séchage
            {3.00,  4.50,  5.25},   // détachage
            {5.00,  5.00,  8.00}    // repassage
        };
       
       System.out.println("");
       Etablissement etab = new Etablissement("Pressing EPF", tarifs);
       etab.afficher();
    }
    
}
