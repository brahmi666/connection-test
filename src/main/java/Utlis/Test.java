package Utlis;

import Entite.Personne;
import Services.ServicePersonne;

import java.sql.SQLException;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        ServicePersonne service = new ServicePersonne();

        try {
            Personne p = new Personne("hamma", "riahi", 22);
            boolean ajout = service.ajouter(p);
            System.out.println("ajoutee: " + ajout + ", id=" + p.getId());

            List<Personne> all = service.afficher();
            System.out.println("tous:");
            all.forEach(System.out::println);

            if (p.getId() != 0) {
                p.setNom("hamma-mise-a-jour");
                p.setAge(25);
                boolean updated = service.modifier(p);
                System.out.println("update: " + updated);

                // 4) Find by id
                Personne found = service.findById(p.getId());
                System.out.println("trouvee: " + found);
                // 5) Delete
                boolean deleted = service.supprimer(p);
                System.out.println("supprimee: " + deleted);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
