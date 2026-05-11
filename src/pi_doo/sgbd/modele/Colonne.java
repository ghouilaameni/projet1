package pi_doo.sgbd.modele;

/**
 * Classe Colonne representant une colonne dans le schéma d'une table
 */
public class Colonne{
    private String idColonne;
    private TypeColonne typeColonne;

    /**
     * Constructeur de Colonne
     * @param idColonne l'identifiant de la colonne
     * @param typeColonne le type de la colonne
     */
    public Colonne(String idColonne, TypeColonne typeColonne) {
        this.idColonne = idColonne;
        this.typeColonne = typeColonne;
    }
    /**
     * Getter de l'identifiant de la colonne
     * @return
     */
    public String getIdColonne() {
        return this.idColonne;
    }
    /**
     * Getter du type de la colonne
     * @return
     */
    public TypeColonne getTypeColonne() {
        return this.typeColonne;
    }
    /**
     * Méthode pour afficher les informations de la colonne
     */
    public void afficher() {
        System.out.println("Colonne: " + this.idColonne + " Type: " + this.typeColonne);
    }
}