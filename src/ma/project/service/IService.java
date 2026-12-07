package ma.project.service;

// Importation de l'interface Identifiable
import ma.project.entities.Identifiable;

// Importation de List pour retourner plusieurs objets
import java.util.List;

// Interface générique pour les services
// T doit respecter le contrat de l'interface Identifiable
public interface IService<T extends Identifiable> {

    // Ajouter un nouvel objet
    boolean ajouter(T o);

    // Modifier un objet existant
    boolean modifier(T o);

    // Supprimer un objet
    boolean supprimer(T o);

    // Rechercher un objet grâce à son identifiant
    T getById(int id);

    // Récupérer la liste de tous les objets
    List<T> getAll();
}
