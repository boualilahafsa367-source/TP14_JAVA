package ma.project.entities;

// Contrat commun pour toutes les entités qui possèdent un identifiant
public interface Identifiable {

    // Retourne l'identifiant de l'objet
    int getId();

    // Modifie l'identifiant de l'objet
    void setId(int id);
}

