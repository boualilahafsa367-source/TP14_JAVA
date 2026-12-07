package ma.project.dao;

import ma.project.entities.Identifiable;
import java.util.List;

// Interface DAO générique
public interface IDao<T extends Identifiable> {

    // Ajouter un objet
    boolean create(T o);

    // Modifier un objet existant
    boolean update(T o);

    // Supprimer un objet
    boolean delete(T o);

    // Rechercher un objet par son identifiant
    T getById(int id);

    // Retourner tous les objets
    List<T> getAll();
}
