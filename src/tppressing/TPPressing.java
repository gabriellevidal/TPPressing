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

        // ----- Test de la classe Client -----
        System.out.println("===== CLIENTS =====");
        Client c1,c2;
        c1=new Client("Gary", "06 66 66 66 66");
        System.out.println("1e Client : "+c1);
        c2=new Client("John", "07 77 66 66 66","john@gmail.com");
        System.out.println("2e Client : "+c2);
        System.out.println("c2 place apres c1 ? "+c2.placerApres(c1));
        System.out.println("c1 place apres c2 ? "+c1.placerApres(c2));

        // ----- Test de la hierarchie de prestations -----
        System.out.println("");
        System.out.println("===== PRESTATIONS =====");
        Prestation p1= new PrestationExpress('A',true);
        System.out.println("1e Prestation : "+p1);
        Prestation p2= new PrestationStandard('B');
        System.out.println("2e Prestation : "+p2);
        Prestation p3= new PrestationIntensive('C',1);
        System.out.println("3e Prestation : "+p3);

        double[][] tarifs={
            {8.00, 12.00, 14.00},   // lavage
            {4.00,  4.20,  4.40},   // sechage
            {3.00,  4.50,  5.25},   // detachage
            {5.00,  5.00,  8.00}    // repassage
        };

        // ----- Test du calcul des prix -----
        System.out.println("");
        System.out.println("===== CALCUL DES PRIX =====");
        System.out.println("Express A avec repassage (attendu 17.00) : "
                + new PrestationExpress('A',true).nettoyage(tarifs));
        System.out.println("Express A sans repassage (attendu 12.00) : "
                + new PrestationExpress('A',false).nettoyage(tarifs));
        System.out.println("Standard B (attendu 25.70) : "
                + new PrestationStandard('B').nettoyage(tarifs));
        System.out.println("Intensive A tache de sueur (attendu 21.10) : "
                + new PrestationIntensive('A',1).nettoyage(tarifs));
        System.out.println("Detail Intensive C sueur -> lavage : "+p3.lavage(tarifs)
                + ", sechage : "+p3.sechage(tarifs)+", detachage : "+p3.detachage(tarifs));

        // ----- Test de la classe Depot -----
        System.out.println("");
        System.out.println("===== DEPOTS (creation directe) =====");
        Depot d1 = new Depot(1, c1, p1, p1.nettoyage(tarifs), LocalDateTime.of(2026, 8, 12, 10, 0));
        Depot d2 = new Depot(2, c2, p2, p2.nettoyage(tarifs), LocalDateTime.now());
        System.out.println("1e depot : "+d1);
        System.out.println("2e depot : "+d2);

        // ----- Test de la classe Etablissement -----
        System.out.println("");
        System.out.println("===== ETABLISSEMENT =====");
        Etablissement etab = new Etablissement("Pressing EPF", tarifs);

        // Ajout de clients dans le desordre : le tableau doit rester trie.
        Client cl1 = etab.ajouter("petit", "0677777777", "george.petit@epf.fr");
        Client cl2 = etab.ajouter("dupont", "0699999999");
        Client cl3 = etab.ajouter("martin", "0688888888", "max.martin@epf.fr");
        Client cl4 = etab.ajouter("martin", "0688889999");

        // Ajout d'un client deja present : aucun doublon ne doit etre cree.
        Client doublon = etab.ajouter("dupont", "0699999999");
        System.out.println("Client deja present, meme objet renvoye ? "+(doublon==cl2));

        // Test de la recherche.
        System.out.println("Recherche martin/0688888888 : "+etab.rechercher("martin", "0688888888"));
        System.out.println("Recherche inconnu/0600000000 : "+etab.rechercher("inconnu", "0600000000"));

        // Ajout de depots, un par type de prestation.
        System.out.println("");
        System.out.println("Prix express (A, avec repassage) : "+etab.ajouter(cl2, 'A', true));
        System.out.println("Prix standard (B) : "+etab.ajouter(cl3, 'B'));
        System.out.println("Prix intensive (A, sueur) : "+etab.ajouter(cl3, 'A', 1));
        System.out.println("Prix intensive (C, encre) : "+etab.ajouter(cl1, 'C', 4));
        System.out.println("Prix express (C, sans repassage) : "+etab.ajouter(cl4, 'C', false));

        // Affichage global.
        System.out.println("");
        etab.afficher();
    }
}

