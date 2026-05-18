package pi_doo.sgbd.modele;

import java.io.Serializable;

/**
 * Classe Colonne representant une colonne dans le schéma d'une table
 */
public class Colonne implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idColonne;
    private TypeColonne typeColonne;

    /**
     * Constructeur de la classe Colonne
     * 
     * @param idColonne
     * @param typeColonne
     */
    public Colonne(String idColonne, TypeColonne typeColonne) {
        this.idColonne = idColonne;
        this.typeColonne = typeColonne;
    }

    /**
     * Getter de l'identifiant de la colonne
     * 
     * @return l'identifiant de la colonne
     */
    public String getIdColonne() {
        return this.idColonne;
    }

    /**
     * Getter du type de la colonne
     * 
     * @return le type de la colonne
     */
    public TypeColonne getTypeColonne() {
        return this.typeColonne;
    }

    /**
     * Méthode pour afficher les informations de la colonne
     */
    public void afficher() {
        System.out.println(String.format("Colonne: %s Type: %s", this.idColonne, this.typeColonne));
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        } else {
            Colonne c = (Colonne) o;
            return this.idColonne.equals(c.idColonne);
        }
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.idColonne, this.typeColonne);
    }

    @Override
    public String toString() {
        return this.idColonne;
    }
}