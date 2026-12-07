package ma.project;

// Importation des entités
import ma.project.entities.Machine;
import ma.project.entities.Salle;

// Importation des services
import ma.project.service.MachineService;
import ma.project.service.SalleService;

// Importation des classes utilitaires
import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Création des services pour gérer les salles et les machines
        SalleService salleService = new SalleService();
        MachineService machineService = new MachineService();

        // ==========================================
        // 1. Création et ajout des salles
        // ==========================================

        // Création de deux salles avec des données personnalisées
        Salle s1 = new Salle(
            1, "S204", "Laboratoire Atlas"
        );

        Salle s2 = new Salle(
            2, "S305", "Salle Réseaux Noria"
        );

        // Ajouter les salles à travers le service
        salleService.ajouter(s1);
        salleService.ajouter(s2);

        // ==========================================
        // 2. Création et ajout des machines
        // ==========================================

        // Création de trois machines associées à leurs salles
        Machine m1 = new Machine(
            101, "PC-ATLAS-07", new Date(), s1
        );

        Machine m2 = new Machine(
            102, "PC-NORIA-12", new Date(), s1
        );

        Machine m3 = new Machine(
            103, "SERV-SIROCCO-03", new Date(), s2
        );

        // Ajouter les machines à travers le service
        machineService.ajouter(m1);
        machineService.ajouter(m2);
        machineService.ajouter(m3);

        // Ajouter les machines dans les listes de leurs salles
        s1.getMachines().add(m1);
        s1.getMachines().add(m2);
        s2.getMachines().add(m3);

        // ==========================================
        // 3. Recherche des machines de la salle S204
        // ==========================================

        System.out.println(
            "===== Machines de la salle S204 ====="
        );

        // Rechercher les machines dont la salle possède l'id 1
        List<Machine> machinesS204 =
            machineService.getMachinesBySalle(1);

        // Afficher les machines trouvées
        for (int i = 0; i < machinesS204.size(); i++) {
            System.out.println(machinesS204.get(i));
        }

        // ==========================================
        // 4. Test de modification d'une machine
        // ==========================================

        // Modifier la référence de la première machine
        m1.setRef("PC-ATLAS-07-PRO");

        // Enregistrer la modification via le service
        machineService.modifier(m1);

        // Afficher la machine après sa modification
        System.out.println(
            "\n===== Après modification de la machine 101 ====="
        );

        System.out.println(machineService.getById(101));

        // ==========================================
        // 5. Test de suppression d'une machine
        // ==========================================

        // Supprimer la troisième machine
        machineService.supprimer(m3);

        // Afficher toutes les machines restantes
        System.out.println(
            "\n===== Machines après suppression ====="
        );

        List<Machine> toutes = machineService.getAll();

        // Parcourir et afficher les machines restantes
        for (int i = 0; i < toutes.size(); i++) {
            System.out.println(toutes.get(i));
        }
    }
}
