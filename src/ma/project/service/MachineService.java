package ma.project.service;

// Importation des classes nécessaires
import ma.project.dao.IDao;
import ma.project.dao.ListeDao;
import ma.project.entities.Machine;

import java.util.List;
import java.util.ArrayList;

// Service spécialisé dans la gestion des machines
public class MachineService implements IService<Machine> {

    // DAO spécialisé dans les objets Machine
    private IDao<Machine> dao = new ListeDao<Machine>();

    // Ajouter une machine
    @Override
    public boolean ajouter(Machine o) {
        return dao.create(o);
    }

    // Modifier une machine
    @Override
    public boolean modifier(Machine o) {
        return dao.update(o);
    }

    // Supprimer une machine
    @Override
    public boolean supprimer(Machine o) {
        return dao.delete(o);
    }

    // Rechercher une machine par son identifiant
    @Override
    public Machine getById(int id) {
        return dao.getById(id);
    }

    // Récupérer toutes les machines
    @Override
    public List<Machine> getAll() {
        return dao.getAll();
    }

    // Méthode métier : récupérer les machines d'une salle précise
    public List<Machine> getMachinesBySalle(int salleId) {

        // Liste qui contiendra uniquement les machines recherchées
        List<Machine> resultat = new ArrayList<Machine>();

        // Récupérer toutes les machines enregistrées
        List<Machine> toutes = dao.getAll();

        // Parcourir toutes les machines avec une boucle classique
        for (int i = 0; i < toutes.size(); i++) {

            // Récupérer la machine actuelle
            Machine m = toutes.get(i);

            // Vérifier que la machine possède une salle
            // et que l'identifiant de cette salle correspond
            if (m.getSalle() != null &&
                m.getSalle().getId() == salleId) {

                // Ajouter la machine à la liste des résultats
                resultat.add(m);
            }
        }

        // Retourner uniquement les machines correspondantes
        return resultat;
    }
}
