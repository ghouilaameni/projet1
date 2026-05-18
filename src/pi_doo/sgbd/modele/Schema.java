package pi_doo.sgbd.modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

import pi_doo.sgbd.exception.ColonneDejaExistanteException;
import pi_doo.sgbd.exception.ColonneInexistanteException;

/**
 * Représente le schéma d'une table, définissant les colonnes et leurs types
 */
public class Schema implements Serializable {
    private static final long serialVersionUID = 1L;
    //TODO Changer en Collection et faire des Set
    private List<Colonne> colonnes;

    /**
     * Crée un schéma à partir d'une liste de colonnes
     * 
     * @param colonnes la liste des colonnes du schéma
     */
    public Schema(LinkedHashSet<Colonne> colonnes) {
        this.colonnes = new ArrayList<>();
        for (Colonne col : colonnes) {
            if (this.colonnes.contains(col)) {
                throw new ColonneDejaExistanteException(String.format("La colonne %s existe déjà dans le schéma", col.getIdColonne()));
            }
            this.colonnes.add(col);
        }
    }

    /**
     * Retourne l'index d'un colonne dans la liste des colonnes du schéma
     * 
     * @param idColonne l'identifiant de la colonne
     * @return l'index de la colonne
     * @throws ColonneInexistanteException si la colonne n'existe pas dans le schéma
     */
    public int getIndexColonne(String idColonne) {
        for (int i = 0; i < this.colonnes.size(); i++) {
            if (this.colonnes.get(i).getIdColonne().equals(idColonne)) {
                return i;
            }
        }
        throw new ColonneInexistanteException(String.format("La colonne %s n'existe pas dans le schéma", idColonne));
    }

    /**
     * Vérifie si une colonne avec l'identifiant donné existe dans le schéma
     * 
     * @param idColonne l'identifiant de la colonne
     * @return true si la colonne existe, false sinon
     */
    public boolean contientColonne(String idColonne){
        for (Colonne colonne : this.colonnes) {
            if (colonne.getIdColonne().equals(idColonne)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Retourne la colonne correspondant à l'identifiant donné
     * 
     * @param idColonne l'identifiant de la colonne
     * @return la colonne correspondante
     * @throws ColonneInexistanteException si la colonne n'existe pas dans le schéma
     */
    public Colonne getColonne(String idColonne) {
        if (!this.contientColonne(idColonne)) {
            throw new ColonneInexistanteException(String.format("La colonne %s n'existe pas dans le schéma", idColonne));
        }
        return this.colonnes.get(this.getIndexColonne(idColonne));
    }

    /**
     * Retourne une liste non modifiable des colonnes du schéma
     * 
     * @return la liste des colonnes
     */
    public List<Colonne> getColonnes() {
        return Collections.unmodifiableList(this.colonnes);
    }

    /**
     * Vérifie si une valeur est valide pour une colonne donnée en fonction de son type
     * 
     * @param idColonne l'identifiant de la colonne
     * @param valeur la valeur à vérifier
     * @return true si la valeur est valide, false sinon
     * @throws ColonneInexistanteException si la colonne n'existe pas dans le schéma
     */
    public boolean valeurValide(String idColonne, Valeur valeur)  {
        Colonne colonne = this.getColonne(idColonne);
        return colonne.getTypeColonne().equals(valeur.getType());
    }

    /**
     * Affiche les détails du schéma, y compris les colonnes et leurs types
     */
    public void afficher() {
        System.out.println("Schéma:");
        for (Colonne c : this.colonnes) {
            c.afficher();
        }
    }

    /**
     * Vérifie si deux schémas sont égaux en comparant leurs colonnes.
     * 
     * @param o l'objet à comparer
     * @return true si les schémas sont égaux, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Schema schema = (Schema) o;
        return this.colonnes.equals(schema.colonnes);
    }


    /**
     * Génère un code de hachage pour le schéma en fonction de ses colonnes
     * @return le code de hachage du schéma
     */
    @Override
    public int hashCode() {
        return this.colonnes.hashCode();
    }

    /**
     * Retourne une représentation textuelle du schéma, listant les colonnes et leurs types
     * @return une chaîne de caractères représentant le schéma
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Schéma: ");
        for (Colonne c : this.colonnes) {
            sb.append(c.getIdColonne()).append("(").append(c.getTypeColonne()).append(") ");
        }
        return sb.toString();
    }
}