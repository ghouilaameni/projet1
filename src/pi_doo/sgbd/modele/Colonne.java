package pi_doo.sgbd.modele;

/**
 * Représente une colonne d'un schéma de base de données.
 * Une colonne possède un identifiant et un type de données.
 */
public class Colonne{
    private String idColonne;
    private TypeColonne typeColonne;

    /**
     * Crée une colonne avec un identifiant et un type.
     * @param idColonne l'identifiant de la colonne
     * @param typeColonne le type associé à la colonne
     */
    public Colonne(String idColonne, TypeColonne typeColonne) {
        this.idColonne = idColonne;
        this.typeColonne = typeColonne;
    }

    /**
     * Retourne l'identifiant de la colonne.
     * @return l'identifiant de la colonne
     */
    public String getIdColonne() {
        return this.idColonne;
    }
    
    /**
     * Retourne le type de la colonne.
     * @return le type de la colonne
     */
    public TypeColonne getTypeColonne() {
        return this.typeColonne;
    }

    /**
     * Affiche les informations de la colonne dans la console.
     */
    public void afficher() {
        System.out.println("Colonne: " + this.idColonne + " Type: " + this.typeColonne);
    }
}