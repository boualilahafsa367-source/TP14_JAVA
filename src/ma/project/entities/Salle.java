package ma.project.entities;

import java.util.List;
import java.util.ArrayList;

// Une salle est une entité identifiable
public class Salle implements Identifiable {

    private int id;
    private String code;
    private String libelle;

    // Une salle peut contenir plusieurs machines
    private List<Machine> machines;

    // Constructeur
    public Salle(int id, String code, String libelle) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;

        // Initialisation de la liste pour éviter null
        this.machines = new ArrayList<Machine>();
    }

    // Retourne l'identifiant
    @Override
    public int getId() {
        return id;
    }

    // Modifie l'identifiant
    @Override
    public void setId(int id) {
        this.id = id;
    }

    // Accesseur et mutateur du code
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    // Accesseur et mutateur du libellé
    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    // Retourne la liste des machines
    public List<Machine> getMachines() {
        return machines;
    }

    // Modifie la liste des machines
    public void setMachines(List<Machine> machines) {
        this.machines = machines;
    }

    // Affichage des informations de la salle
    @Override
    public String toString() {
        return "Salle [id=" + id
                + ", code=" + code
                + ", libelle=" + libelle + "]";
    }
}
