
package ma.project.entities;

import java.util.Date;

// Une machine possède également un identifiant
public class Machine implements Identifiable {

    private int id;
    private String ref;
    private Date dateAchat;

    // Salle à laquelle appartient cette machine
    private Salle salle;

    // Constructeur
    public Machine(int id, String ref, Date dateAchat, Salle salle) {
        this.id = id;
        this.ref = ref;
        this.dateAchat = dateAchat;
        this.salle = salle;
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

    // Accesseur et mutateur de la référence
    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    // Accesseur et mutateur de la date d'achat
    public Date getDateAchat() {
        return dateAchat;
    }

    public void setDateAchat(Date dateAchat) {
        this.dateAchat = dateAchat;
    }

    // Accesseur et mutateur de la salle
    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    // Affichage des informations de la machine
    @Override
    public String toString() {
        return "Machine [id=" + id
                + ", ref=" + ref
                + ", dateAchat=" + dateAchat
                + ", salle="
                + (salle != null ? salle.getCode() : "Aucune")
                + "]";
    }
}
