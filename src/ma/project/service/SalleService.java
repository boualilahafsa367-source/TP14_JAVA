package ma.project.service;

// Importation des classes nécessaires
import ma.project.dao.IDao;
import ma.project.dao.ListeDao;
import ma.project.entities.Salle;
import java.util.List;

// Service spécialisé dans la gestion des salles
// Il implémente l'interface IService pour le type Salle
public class SalleService implements IService<Salle> {

    // Création d'un DAO qui gère les objets Salle
    private IDao<Salle> dao = new ListeDao<Salle>();

    // Ajouter une salle
    // L'opération est déléguée au DAO
    @Override
    public boolean ajouter(Salle o) {
        return dao.create(o);
    }

    // Modifier une salle existante
    @Override
    public boolean modifier(Salle o) {
        return dao.update(o);
    }

    // Supprimer une salle
    @Override
    public boolean supprimer(Salle o) {
        return dao.delete(o);
    }

    // Rechercher une salle par son identifiant
    @Override
    public Salle getById(int id) {
        return dao.getById(id);
    }

    // Récupérer toutes les salles
    @Override
    public List<Salle> getAll() {
        return dao.getAll();
    }
}
