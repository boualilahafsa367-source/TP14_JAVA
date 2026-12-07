
package ma.project.dao;

import ma.project.entities.Identifiable;
import java.util.ArrayList;
import java.util.List;

// Classe générique qui implémente les opérations CRUD
public class ListeDao<T extends Identifiable> implements IDao<T> {

    // Liste qui stocke les objets
    private List<T> storage = new ArrayList<T>();

    // ==================================================
    // CREATE : Ajouter un objet
    // ==================================================
    @Override
    public boolean create(T o) {

        // Vérifier que l'objet n'est pas null
        // et que son identifiant n'existe pas déjà
        if (o != null && getById(o.getId()) == null) {
            return storage.add(o);
        }

        return false;
    }

    // ==================================================
    // UPDATE : Modifier un objet
    // ==================================================
    @Override
    public boolean update(T o) {

        if (o != null) {

            // Parcourir la liste pour rechercher l'objet
            for (int i = 0; i < storage.size(); i++) {

                if (storage.get(i).getId() == o.getId()) {

                    // Remplacer l'ancien objet par le nouveau
                    storage.set(i, o);

                    return true;
                }
            }
        }

        return false;
    }

    // ==================================================
    // DELETE : Supprimer un objet
    // ==================================================
    @Override
    public boolean delete(T o) {

        if (o != null) {

            // Rechercher l'objet grâce à son identifiant
            for (int i = 0; i < storage.size(); i++) {

                if (storage.get(i).getId() == o.getId()) {

                    storage.remove(i);

                    return true;
                }
            }
        }

        return false;
    }

    // ==================================================
    // READ : Rechercher un objet par son identifiant
    // ==================================================
    @Override
    public T getById(int id) {

        // Parcourir tous les éléments de la liste
        for (int i = 0; i < storage.size(); i++) {

            T item = storage.get(i);

            if (item.getId() == id) {
                return item;
            }
        }

        // Aucun objet trouvé
        return null;
    }

    // ==================================================
    // READ : Récupérer tous les objets
    // ==================================================
    @Override
    public List<T> getAll() {
        return storage;
    }
}
